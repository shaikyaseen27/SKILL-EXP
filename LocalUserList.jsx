import { useState, useEffect } from "react";

function LocalUserList() {

  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchUsers = () => {
    setLoading(true);
    setError("");
    fetch("/users.json")
      .then((res) => {
        if (!res.ok) throw new Error(`Could not load users.json (${res.status})`);
        return res.json();
      })
      .then((data) => {
        setUsers(data);
        setLoading(false);
      })
      .catch((err) => {
        setError("Failed to load local users. " + err.message);
        setLoading(false);
      });
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  if (loading) return <p className="container">Loading users...</p>;

  if (error) return (
    <div className="container">
      <p style={{ color: "red", fontWeight: "bold" }}>{error}</p>
      <button onClick={fetchUsers}>Retry</button>
    </div>
  );

  return (
    <div className="container">
      <h2>Local Users</h2>
      <p style={{ color: "#555" }}>{users.length} users loaded</p>

      <table>
        <thead>
          <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
          </tr>
        </thead>
        <tbody>
          {users.map((user) => (
            <tr key={user.id}>
              <td>{user.name}</td>
              <td>{user.email}</td>
              <td>{user.phone}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default LocalUserList;
