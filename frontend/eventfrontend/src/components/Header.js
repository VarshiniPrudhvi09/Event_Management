function Header({ onAddEvent }) {
  return (
    <header style={{ padding: "15px", background: "#282c34", color: "white" }}>
      <h1>Event Management System</h1>
      <button onClick={onAddEvent}>Add Event</button>
    </header>
  );
}

export default Header;
