import { useEffect, useState } from "react";
import Header from "./components/Header";
import AddEvent from "./components/AddEvent";
import EventList from "./components/EventList";

function App() {
  const [events, setEvents] = useState([]);
  const [showAdd, setShowAdd] = useState(false);

  const fetchEvents = async () => {
    const res = await fetch("http://localhost:8080/apievents/events");
    const data = await res.json();
    setEvents(data);
  };

  useEffect(() => {
    fetchEvents();
  }, []);

  return (
    <div>
      <Header onAddEvent={() => setShowAdd(!showAdd)} />
      {showAdd && <AddEvent refreshEvents={fetchEvents} />}
      <EventList events={events} refreshEvents={fetchEvents} />
    </div>
  );
}

export default App;
