import { useState } from "react";

function AddEvent({ refreshEvents }) {
  const [eventName, setEventName] = useState("");
  const [date, setDate] = useState("");
  const [location, setLocation] = useState("");

  const addEvent = async () => {
    await fetch("http://localhost:8081/apievents/events", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ eventName, date, location })
    });

    refreshEvents();
    setEventName("");
    setDate("");
    setLocation("");
  };

  return (
    <div>
      <h3>Add Event</h3>
      <input placeholder="Event Name" value={eventName} onChange={e => setEventName(e.target.value)} />
      <input type="date" value={date} onChange={e => setDate(e.target.value)} />
      <input placeholder="Location" value={location} onChange={e => setLocation(e.target.value)} />
      <button onClick={addEvent}>Save</button>
    </div>
  );
}

export default AddEvent;
