import RegisterForm from "./RegisterForm";

function EventList({ events, refreshEvents }) {
  return (
    <div>
      {events.map(event => (
        <div key={event.id} style={{ border: "1px solid gray", margin: "10px", padding: "10px" }}>
          <h3>{event.eventName}</h3>
          <p>{event.date} | {event.location}</p>

          <strong>Registered People:</strong>
          <ul>
            {event.registrations?.map(r => (
              <li key={r.id}>{r.name}</li>
            ))}
          </ul>

          <RegisterForm eventId={event.id} refreshEvents={refreshEvents} />
        </div>
      ))}
    </div>
  );
}

export default EventList;
