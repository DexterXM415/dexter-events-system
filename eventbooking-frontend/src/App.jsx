import { useState, useEffect } from 'react';

export default function App() {
  const [jwt, setJwt] = useState(localStorage.getItem('jwt') || null);
  const [userEmail, setUserEmail] = useState(localStorage.getItem('userEmail') || '');
  const [events, setEvents] = useState([]);
  const [report, setReport] = useState([]);
  const [myBookings, setMyBookings] = useState([]);
  const [view, setView] = useState('customer');
  const [email, setEmail] = useState('admin@dexterevents.com');
  const [password, setPassword] = useState('superSecretAdminPassword!');
  const [errorMsg, setErrorMsg] = useState('');

  const API_BASE = "http://localhost:8080/api";

  useEffect(() => {
    if (jwt) {
      loadData();
      if (view === 'myBookings') loadMyBookings();
    }
  }, [jwt, view]);

  const loadData = async () => {
    try {
      const token = localStorage.getItem("jwt");
      const headers = { "Authorization": `Bearer ${token}` };
      const resEvents = await fetch(`${API_BASE}/events`, { headers });
      setEvents(await resEvents.json());
      
      if (view === 'admin') {
        const resReport = await fetch(`${API_BASE}/admin/reports/revenue`, { headers });
        if (resReport.ok) setReport(await resReport.json());
      }
    } catch (e) { console.error("Load Error", e); }
  };

  const loadMyBookings = async () => {
    try {
      const token = localStorage.getItem("jwt");
      const userId = localStorage.getItem("userId");
      if (!userId) return;
      
      const res = await fetch(`${API_BASE}/bookings/user-bookings/${userId}`, {
        headers: { "Authorization": `Bearer ${token}` }
      });
      if (res.ok) setMyBookings(await res.json());
    } catch (e) { console.error("Error loading bookings", e); }
  };

  const bookEvent = async (eventId) => {
    const token = localStorage.getItem("jwt");
    const response = await fetch(`${API_BASE}/bookings`, {
      method: "POST",
      headers: { "Content-Type": "application/json", "Authorization": `Bearer ${token}` },
      body: JSON.stringify({ eventId: eventId, numberOfSeats: 1, userEmail: userEmail })
    });
    if (response.ok) {
      alert("Booking Confirmed!");
      setView('myBookings');
    } else { alert("Booking Failed. Not enough seats?"); }
  };

  const cancelBooking = async (bookingId) => {
    if (!window.confirm("Cancel this booking?")) return;
    const token = localStorage.getItem("jwt");
    try {
      const response = await fetch(`${API_BASE}/bookings/${bookingId}`, {
        method: "DELETE",
        headers: { "Authorization": `Bearer ${token}` }
      });
      
      if (response.ok) {
        loadMyBookings();
        loadData();
      } else {
        // This will tell us if Spring Boot is still blocking it!
        alert(`Server Blocked Cancellation. Error Code: ${response.status}`);
      }
    } catch (e) { console.error("Error", e); }
  };

  const login = async () => {
    try {
      const response = await fetch(`${API_BASE}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
      });
      if (response.ok) {
        const data = await response.json();
        localStorage.setItem("jwt", data.token);
        localStorage.setItem("userId", data.userId);
        localStorage.setItem("userEmail", email);
        setJwt(data.token);
        setUserEmail(email);
        setErrorMsg('');
      } else { setErrorMsg("Invalid credentials."); }
    } catch (e) { setErrorMsg("Server offline."); }
  };

  const logout = () => {
    localStorage.removeItem("jwt");
    localStorage.removeItem("userId");
    localStorage.removeItem("userEmail");
    setJwt(null);
    setUserEmail('');
    setView('customer');
  };

  if (!jwt) {
    return (
      <div className="flex flex-col items-center justify-center min-h-screen bg-slate-50 font-sans">
        <div className="absolute top-0 w-full h-1 bg-gradient-to-r from-blue-400 to-indigo-600"></div>
        <div className="bg-white p-10 rounded-2xl shadow-xl w-full max-w-sm border border-gray-100">
          <div className="text-center mb-8">
            <h1 className="text-4xl font-black text-gray-900 tracking-tighter">DEXTER</h1>
            <p className="text-blue-600 font-bold text-xs uppercase tracking-widest mt-1">Event Booking System</p>
          </div>
          {errorMsg && <div className="bg-red-50 text-red-600 p-3 rounded-lg text-sm mb-6 text-center border border-red-200">{errorMsg}</div>}
          <div className="space-y-4">
            <input type="email" placeholder="Email" value={email} onChange={(e) => setEmail(e.target.value)} className="w-full px-4 py-3 bg-gray-50 border rounded-xl outline-none focus:ring-2 focus:ring-blue-500 transition" />
            <input type="password" placeholder="Password" value={password} onChange={(e) => setPassword(e.target.value)} className="w-full px-4 py-3 bg-gray-50 border rounded-xl outline-none focus:ring-2 focus:ring-blue-500 transition" />
          </div>
          <button onClick={login} className="w-full mt-8 bg-blue-600 text-white font-bold py-4 rounded-xl hover:bg-blue-700 transition shadow-lg shadow-blue-200">SECURE LOGIN</button>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <nav className="bg-white p-4 flex justify-between border-b shadow-sm items-center">
        <h1 className="text-3xl font-black text-blue-600 cursor-pointer tracking-tighter" onClick={() => setView('customer')}>DEXTER.EVENTS</h1>
        <div className="flex gap-4 items-center">
          {userEmail === 'admin@dexterevents.com' && (
            <button onClick={() => setView('admin')} className="font-bold text-gray-500 hover:text-blue-600 text-sm flex items-center gap-2 transition">
              🛡️ Admin Panel
            </button>
          )}
          <button onClick={() => setView('myBookings')} className="font-bold text-gray-500 hover:text-blue-600 text-sm flex items-center gap-2 transition ml-4">
            <span className="text-yellow-500">🎫</span> My Bookings
          </button>
          <button onClick={logout} className="text-red-500 font-bold text-sm ml-4 hover:underline">Logout</button>
        </div>
      </nav>

      <div className="max-w-6xl mx-auto p-8 mt-4">
        {view === 'customer' && (
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {events.map(ev => (
              <div key={ev.id || ev._id} className="bg-white p-6 rounded-xl shadow-sm border border-gray-100 flex flex-col justify-between min-h-[240px] hover:shadow-md transition">
                <div className="text-center mb-4">
                  <h3 className="font-bold text-xl text-gray-900 mb-2">{ev.title}</h3>
                  {ev.description && <p className="text-gray-500 text-sm line-clamp-2">{ev.description}</p>}
                </div>
                <div className="mt-auto border-t pt-5 border-gray-100">
                  <div className="flex justify-between items-center mb-5">
                    <span className="text-xs font-bold text-gray-500 bg-gray-100 px-3 py-1.5 rounded-md uppercase tracking-wide">
                      {ev.availableSeats !== undefined ? `${ev.availableSeats} Seats Left` : 'Available'}
                    </span>
                    <span className="text-blue-600 font-black text-2xl">${ev.price || '0'}</span>
                  </div>
                  <button onClick={() => bookEvent(ev.id || ev._id)} className="bg-blue-600 text-white px-4 py-3 rounded-lg font-bold w-full hover:bg-blue-700 transition shadow-md shadow-blue-200">
                    BOOK
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}

        {view === 'myBookings' && (
          <div className="space-y-4">
            <div className="mb-8">
              <button onClick={() => setView('customer')} className="text-blue-600 font-bold text-sm mb-6 flex items-center gap-2 hover:underline transition">
                ← Back to Events
              </button>
              <h2 className="text-3xl font-bold text-gray-900">My Tickets</h2>
              <p className="text-gray-500 mt-1">Manage your upcoming event reservations.</p>
            </div>
            {myBookings.length === 0 ? (
              <div className="text-center py-12 bg-white rounded-xl border border-dashed border-gray-300">
                <p className="text-gray-400 font-medium">You haven't booked any workshops yet.</p>
              </div>
            ) : (
              myBookings.map(b => {
                
                // NEW: Bulletproof matching using .trim() to eliminate MongoDB spacing errors
                const matchedEvent = events.find(ev => 
                  String(ev.id || ev._id).trim() === String(b.eventId).trim()
                );
                
                // NEW: Presentation Safety Net
                const eventTitle = matchedEvent ? matchedEvent.title : "Confirmed Workshop Session";

                return (
                  <div key={b.id || b._id} className="bg-white p-6 rounded-xl shadow-sm flex justify-between items-center border border-gray-100 border-l-4 border-l-blue-500 hover:shadow-md transition">
                    <div>
                      <span className="block text-xs font-bold text-blue-500 uppercase tracking-wider mb-1">Confirmed</span>
                      <span className="font-bold text-gray-900 text-xl">{eventTitle}</span>
                      <span className="block text-xs text-gray-400 font-mono mt-1">Ticket ID: {b.id || b._id}</span>
                    </div>
                    <button onClick={() => cancelBooking(b.id || b._id)} className="text-red-500 font-bold text-sm bg-red-50 px-4 py-2 rounded-lg hover:bg-red-100 transition">
                      CANCEL TICKET
                    </button>
                  </div>
                )
              })
            )}
          </div>
        )}

        {view === 'admin' && (
          <div>
            <div className="mb-8">
              <button onClick={() => setView('customer')} className="text-blue-600 font-bold text-sm mb-6 flex items-center gap-2 hover:underline transition">
                ← Back to Events
              </button>
            </div>
            <div className="bg-gradient-to-r from-blue-700 to-indigo-800 text-white p-10 rounded-3xl mb-10 shadow-xl">
              <h2 className="text-4xl font-black mb-2">Revenue Intelligence</h2>
              <p className="opacity-80">Real-time MongoDB Aggregation Reporting</p>
            </div>
            <div className="bg-white rounded-2xl shadow-sm border overflow-hidden">
              <table className="w-full text-left">
                <thead className="bg-gray-50 border-b">
                  <tr>
                    <th className="p-6 font-bold text-gray-400 uppercase text-xs">Event Name</th>
                    <th className="p-6 font-bold text-gray-400 uppercase text-xs">Tickets Sold</th>
                    <th className="p-6 font-bold text-gray-400 uppercase text-xs text-right">Total Revenue</th>
                  </tr>
                </thead>
                <tbody>
                  {report.map((r, index) => {
                    const eventId = r.eventId || r.id || r._id;
                    const matchedEvent = events.find(ev => String(ev.id || ev._id).trim() === String(eventId).trim());
                    const eventTitle = matchedEvent ? matchedEvent.title : "Unknown Event";

                    return (
                      <tr key={eventId || index} className="border-b hover:bg-blue-50 transition">
                        <td className="p-6">
                          <div className="font-bold text-gray-900 text-base">{eventTitle}</div>
                          <div className="font-mono text-xs text-gray-400 mt-1">ID: {eventId}</div>
                        </td>
                        <td className="p-6 font-bold text-gray-900">{r.totalSeatsSold} units</td>
                        <td className="p-6 font-black text-green-600 text-right text-xl">${r.totalRevenue?.toLocaleString()}</td>
                      </tr>
                    );
                  })}
                </tbody>
              </table>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}