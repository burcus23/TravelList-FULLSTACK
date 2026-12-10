import { useState, useEffect } from "react";
import axios from "axios";
import "./App.css";

const API_BASE = "http://localhost:8080";

function App() {
  const [activeTab, setActiveTab] = useState("travelers");
  const [message, setMessage] = useState("");

  const [countries, setCountries] = useState([]);
  const [destinations, setDestinations] = useState([]);
  const [tickets, setTickets] = useState([]);
  const [travelers, setTravelers] = useState([]);
  const [activities, setActivities] = useState([]);
  const [tags, setTags] = useState([]);

  const [countryName, setCountryName] = useState("");
  const [continent, setContinent] = useState("");

  const [cityName, setCityName] = useState("");
  const [category, setCategory] = useState("");
  const [selectedCountryId, setSelectedCountryId] = useState("");

  const [transportType, setTransportType] = useState("");
  const [ticketCode, setTicketCode] = useState("");

  const [travelerName, setTravelerName] = useState("");
  const [travelerSurname, setTravelerSurname] = useState("");
  const [selectedDestId, setSelectedDestId] = useState("");
  const [selectedTicketId, setSelectedTicketId] = useState("");

  const [activityTitle, setActivityTitle] = useState("");
  const [bookTravelerId, setBookTravelerId] = useState("");
  const [bookActivityId, setBookActivityId] = useState("");
  const [dayNumber, setDayNumber] = useState(1);

  const [tagName, setTagName] = useState("");
  const [tagTravelerId, setTagTravelerId] = useState("");
  const [assignTagId, setAssignTagId] = useState("");

  const showMsg = (text) => {
    setMessage(text);
    setTimeout(() => setMessage(""), 3000);
  };

  const fetchAllData = async () => {
    try {
      const [cRes, dRes, tRes, trRes, aRes, tagRes] = await Promise.all([
        axios.get(`${API_BASE}/countries`),
        axios.get(`${API_BASE}/destinations`),
        axios.get(`${API_BASE}/tickets`),
        axios.get(`${API_BASE}/travelers`),
        axios.get(`${API_BASE}/activities`),
        axios.get(`${API_BASE}/tags`),
      ]);
      setCountries(cRes.data);
      setDestinations(dRes.data);
      setTickets(tRes.data);
      setTravelers(trRes.data);
      setActivities(aRes.data);
      setTags(tagRes.data);
    } catch (err) {
      console.error("Error fetching data:", err);
    }
  };

  useEffect(() => {
    fetchAllData();
  }, []);

  const addCountry = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/countries`, { name: countryName, continent });
    setCountryName("");
    setContinent("");
    showMsg("Country added!");
    fetchAllData();
  };

  const deleteCountry = async (id) => {
    await axios.delete(`${API_BASE}/countries/${id}`);
    showMsg("Country deleted!");
    fetchAllData();
  };

  const addDestination = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/destinations`, {
      cityName,
      category,
      country: selectedCountryId ? { id: Number(selectedCountryId) } : null,
    });
    setCityName("");
    setCategory("");
    showMsg("Destination added!");
    fetchAllData();
  };

  const deleteDestination = async (id) => {
    await axios.delete(`${API_BASE}/destinations/${id}`);
    showMsg("Destination deleted!");
    fetchAllData();
  };

  const addTicket = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/tickets`, { transportType, ticketCode });
    setTransportType("");
    setTicketCode("");
    showMsg("Ticket added!");
    fetchAllData();
  };

  const deleteTicket = async (id) => {
    await axios.delete(`${API_BASE}/tickets/${id}`);
    showMsg("Ticket deleted!");
    fetchAllData();
  };

  const addTraveler = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/travelers`, {
      name: travelerName,
      surname: travelerSurname,
      destination: selectedDestId ? { id: Number(selectedDestId) } : null,
      ticket: selectedTicketId ? { id: Number(selectedTicketId) } : null,
    });
    setTravelerName("");
    setTravelerSurname("");
    showMsg("Traveler added!");
    fetchAllData();
  };

  const deleteTraveler = async (id) => {
    await axios.delete(`${API_BASE}/travelers/${id}`);
    showMsg("Traveler deleted!");
    fetchAllData();
  };

  const addActivity = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/activities`, { title: activityTitle });
    setActivityTitle("");
    showMsg("Activity added!");
    fetchAllData();
  };

  const deleteActivity = async (id) => {
    await axios.delete(`${API_BASE}/activities/${id}`);
    showMsg("Activity deleted!");
    fetchAllData();
  };

  const assignBooking = async (e) => {
    e.preventDefault();
    if (!bookActivityId || !bookTravelerId) return;
    const res = await axios.get(
      `${API_BASE}/bookings/assign/${bookActivityId}/${bookTravelerId}/${dayNumber}`
    );
    showMsg(res.data);
    fetchAllData();
  };

  const removeBooking = async (activityId, travelerId) => {
    const res = await axios.get(
      `${API_BASE}/bookings/remove/${activityId}/${travelerId}`
    );
    showMsg(res.data);
    fetchAllData();
  };

  const addTag = async (e) => {
    e.preventDefault();
    await axios.post(`${API_BASE}/tags`, { name: tagName });
    setTagName("");
    showMsg("Tag added!");
    fetchAllData();
  };

  const deleteTag = async (id) => {
    await axios.delete(`${API_BASE}/tags/${id}`);
    showMsg("Tag deleted!");
    fetchAllData();
  };

  const assignTag = async (e) => {
    e.preventDefault();
    if (!assignTagId || !tagTravelerId) return;
    const res = await axios.get(
      `${API_BASE}/tags/assign/${assignTagId}/${tagTravelerId}`
    );
    showMsg(res.data);
    fetchAllData();
  };

  const removeTag = async (tagId, travelerId) => {
    const res = await axios.get(
      `${API_BASE}/tags/remove/${tagId}/${travelerId}`
    );
    showMsg(res.data);
    fetchAllData();
  };

  return (
    <div>
      <header className="navbar">
        <div className="brand">
          <div className="brand-icon">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.2" strokeLinecap="round" strokeLinejoin="round">
              <path d="M22 2L11 13" />
              <path d="M22 2L15 22L11 13L2 9L22 2Z" />
            </svg>
          </div>
          <div className="brand-text">
            <h1>TravelList</h1>
            <span>Travel Manager</span>
          </div>
        </div>
      </header>

      <div className="container">
        {message && <div className="toast">{message}</div>}

        <div className="tabs-wrapper">
          <nav className="tabs">
            <button
              className={`tab-btn ${activeTab === "travelers" ? "active" : ""}`}
              onClick={() => setActiveTab("travelers")}
            >
              Travelers
            </button>
            <button
              className={`tab-btn ${activeTab === "activities" ? "active" : ""}`}
              onClick={() => setActiveTab("activities")}
            >
              Activities
            </button>
            <button
              className={`tab-btn ${activeTab === "tags" ? "active" : ""}`}
              onClick={() => setActiveTab("tags")}
            >
              Tags
            </button>
            <button
              className={`tab-btn ${activeTab === "countries" ? "active" : ""}`}
              onClick={() => setActiveTab("countries")}
            >
              Countries
            </button>
            <button
              className={`tab-btn ${activeTab === "destinations" ? "active" : ""}`}
              onClick={() => setActiveTab("destinations")}
            >
              Destinations
            </button>
            <button
              className={`tab-btn ${activeTab === "tickets" ? "active" : ""}`}
              onClick={() => setActiveTab("tickets")}
            >
              Tickets
            </button>
          </nav>
        </div>

        {activeTab === "travelers" && (
          <div className="card">
            <h2>Add Traveler</h2>
            <form className="form-row" onSubmit={addTraveler}>
              <input
                placeholder="Name"
                value={travelerName}
                onChange={(e) => setTravelerName(e.target.value)}
                required
              />
              <input
                placeholder="Surname"
                value={travelerSurname}
                onChange={(e) => setTravelerSurname(e.target.value)}
                required
              />
              <select
                value={selectedDestId}
                onChange={(e) => setSelectedDestId(e.target.value)}
              >
                <option value="">Select Destination</option>
                {destinations.map((d) => (
                  <option key={d.id} value={d.id}>
                    {d.cityName}
                  </option>
                ))}
              </select>
              <select
                value={selectedTicketId}
                onChange={(e) => setSelectedTicketId(e.target.value)}
              >
                <option value="">Select Ticket</option>
                {tickets.map((t) => (
                  <option key={t.id} value={t.id}>
                    {t.ticketCode} ({t.transportType})
                  </option>
                ))}
              </select>
              <button className="btn-primary" type="submit">
                Save Traveler
              </button>
            </form>

            <h2>Traveler List</h2>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Full Name</th>
                  <th>Destination</th>
                  <th>Ticket</th>
                  <th>Bookings</th>
                  <th>Tags</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {travelers.map((tr) => (
                  <tr key={tr.id}>
                    <td>{tr.id}</td>
                    <td>
                      {tr.name} {tr.surname}
                    </td>
                    <td>{tr.destination ? tr.destination.cityName : "-"}</td>
                    <td>{tr.ticket ? tr.ticket.ticketCode : "-"}</td>
                    <td>
                      {tr.bookings && tr.bookings.length > 0
                        ? tr.bookings.map((b, i) => (
                            <span key={i} className="badge">
                              {b.activity ? b.activity.title : "Activity"} (Day{" "}
                              {b.dayNumber})
                              {b.activity && (
                                <button
                                  className="btn-badge-x"
                                  onClick={() =>
                                    removeBooking(b.activity.id, tr.id)
                                  }
                                >
                                  x
                                </button>
                              )}
                            </span>
                          ))
                        : "-"}
                    </td>
                    <td>
                      {tr.tags && tr.tags.length > 0
                        ? tr.tags.map((tag) => (
                            <span key={tag.id} className="badge">
                              {tag.name}
                              <button
                                className="btn-badge-x"
                                onClick={() => removeTag(tag.id, tr.id)}
                              >
                                x
                              </button>
                            </span>
                          ))
                        : "-"}
                    </td>
                    <td>
                      <button
                        className="btn-danger"
                        onClick={() => deleteTraveler(tr.id)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}

        {activeTab === "activities" && (
          <div>
            <div className="card">
              <h2>Add Activity</h2>
              <form className="form-row" onSubmit={addActivity}>
                <input
                  placeholder="Activity Title"
                  value={activityTitle}
                  onChange={(e) => setActivityTitle(e.target.value)}
                  required
                />
                <button className="btn-primary" type="submit">
                  Save Activity
                </button>
              </form>
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Action</th>
                  </tr>
                </thead>
                <tbody>
                  {activities.map((a) => (
                    <tr key={a.id}>
                      <td>{a.id}</td>
                      <td>{a.title}</td>
                      <td>
                        <button
                          className="btn-danger"
                          onClick={() => deleteActivity(a.id)}
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>

            <div className="card">
              <h2>Assign Activity Booking to Traveler</h2>
              <form className="form-row" onSubmit={assignBooking}>
                <select
                  value={bookTravelerId}
                  onChange={(e) => setBookTravelerId(e.target.value)}
                  required
                >
                  <option value="">Select Traveler</option>
                  {travelers.map((tr) => (
                    <option key={tr.id} value={tr.id}>
                      {tr.name} {tr.surname}
                    </option>
                  ))}
                </select>
                <select
                  value={bookActivityId}
                  onChange={(e) => setBookActivityId(e.target.value)}
                  required
                >
                  <option value="">Select Activity</option>
                  {activities.map((a) => (
                    <option key={a.id} value={a.id}>
                      {a.title}
                    </option>
                  ))}
                </select>
                <input
                  type="number"
                  min="1"
                  placeholder="Day Number"
                  value={dayNumber}
                  onChange={(e) => setDayNumber(e.target.value)}
                  required
                />
                <button className="btn-primary" type="submit">
                  Assign Booking
                </button>
              </form>
            </div>
          </div>
        )}

        {activeTab === "tags" && (
          <div>
            <div className="card">
              <h2>Add Tag</h2>
              <form className="form-row" onSubmit={addTag}>
                <input
                  placeholder="Tag Name"
                  value={tagName}
                  onChange={(e) => setTagName(e.target.value)}
                  required
                />
                <button className="btn-primary" type="submit">
                  Save Tag
                </button>
              </form>
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Tag Name</th>
                    <th>Action</th>
                  </tr>
                </thead>
                <tbody>
                  {tags.map((t) => (
                    <tr key={t.id}>
                      <td>{t.id}</td>
                      <td>{t.name}</td>
                      <td>
                        <button
                          className="btn-danger"
                          onClick={() => deleteTag(t.id)}
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>

            <div className="card">
              <h2>Assign Tag to Traveler</h2>
              <form className="form-row" onSubmit={assignTag}>
                <select
                  value={tagTravelerId}
                  onChange={(e) => setTagTravelerId(e.target.value)}
                  required
                >
                  <option value="">Select Traveler</option>
                  {travelers.map((tr) => (
                    <option key={tr.id} value={tr.id}>
                      {tr.name} {tr.surname}
                    </option>
                  ))}
                </select>
                <select
                  value={assignTagId}
                  onChange={(e) => setAssignTagId(e.target.value)}
                  required
                >
                  <option value="">Select Tag</option>
                  {tags.map((t) => (
                    <option key={t.id} value={t.id}>
                      {t.name}
                    </option>
                  ))}
                </select>
                <button className="btn-primary" type="submit">
                  Assign Tag
                </button>
              </form>
            </div>
          </div>
        )}

        {activeTab === "countries" && (
          <div className="card">
            <h2>Countries</h2>
            <form className="form-row" onSubmit={addCountry}>
              <input
                placeholder="Country Name"
                value={countryName}
                onChange={(e) => setCountryName(e.target.value)}
                required
              />
              <input
                placeholder="Continent"
                value={continent}
                onChange={(e) => setContinent(e.target.value)}
                required
              />
              <button className="btn-primary" type="submit">
                Save Country
              </button>
            </form>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Name</th>
                  <th>Continent</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {countries.map((c) => (
                  <tr key={c.id}>
                    <td>{c.id}</td>
                    <td>{c.name}</td>
                    <td>{c.continent}</td>
                    <td>
                      <button
                        className="btn-danger"
                        onClick={() => deleteCountry(c.id)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}

        {activeTab === "destinations" && (
          <div className="card">
            <h2>Destinations</h2>
            <form className="form-row" onSubmit={addDestination}>
              <input
                placeholder="City Name"
                value={cityName}
                onChange={(e) => setCityName(e.target.value)}
                required
              />
              <input
                placeholder="Category"
                value={category}
                onChange={(e) => setCategory(e.target.value)}
                required
              />
              <select
                value={selectedCountryId}
                onChange={(e) => setSelectedCountryId(e.target.value)}
              >
                <option value="">Select Country</option>
                {countries.map((c) => (
                  <option key={c.id} value={c.id}>
                    {c.name}
                  </option>
                ))}
              </select>
              <button className="btn-primary" type="submit">
                Save Destination
              </button>
            </form>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>City</th>
                  <th>Category</th>
                  <th>Country</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {destinations.map((d) => (
                  <tr key={d.id}>
                    <td>{d.id}</td>
                    <td>{d.cityName}</td>
                    <td>{d.category}</td>
                    <td>{d.country ? d.country.name : "-"}</td>
                    <td>
                      <button
                        className="btn-danger"
                        onClick={() => deleteDestination(d.id)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}

        {activeTab === "tickets" && (
          <div className="card">
            <h2>Tickets</h2>
            <form className="form-row" onSubmit={addTicket}>
              <input
                placeholder="Transport Type"
                value={transportType}
                onChange={(e) => setTransportType(e.target.value)}
                required
              />
              <input
                placeholder="Ticket Code"
                value={ticketCode}
                onChange={(e) => setTicketCode(e.target.value)}
                required
              />
              <button className="btn-primary" type="submit">
                Save Ticket
              </button>
            </form>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Transport</th>
                  <th>Ticket Code</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {tickets.map((t) => (
                  <tr key={t.id}>
                    <td>{t.id}</td>
                    <td>{t.transportType}</td>
                    <td>{t.ticketCode}</td>
                    <td>
                      <button
                        className="btn-danger"
                        onClick={() => deleteTicket(t.id)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

export default App;