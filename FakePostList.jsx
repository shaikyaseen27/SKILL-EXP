import axios from "axios";
import { useEffect, useState } from "react";

function FakePostList() {

  const [posts, setPosts] = useState([]);
  const [userFilter, setUserFilter] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchPosts = async () => {
    setLoading(true);
    setError("");
    try {
      const res = await axios.get("https://dummyjson.com/posts");
      setPosts(res.data.posts);
    } catch (err) {
      setError("Failed to load posts. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchPosts();
  }, []);

  // Build unique user ID options from actual data
  const userIds = [...new Set(posts.map((p) => p.userId))].sort((a, b) => a - b);

  const filteredPosts =
    userFilter === ""
      ? posts
      : posts.filter((post) => post.userId === Number(userFilter));

  return (
    <div className="container">

      <h2>Fake API Posts</h2>

      <button onClick={fetchPosts} disabled={loading}>
        {loading ? "Loading..." : "Refresh"}
      </button>

      <br /><br />

      {error && <p style={{ color: "red", fontWeight: "bold" }}>{error}</p>}

      {!loading && !error && (
        <>
          <label>Filter by User ID: </label>
          <select onChange={(e) => setUserFilter(e.target.value)} value={userFilter}>
            <option value="">All ({posts.length})</option>
            {userIds.map((uid) => (
              <option key={uid} value={uid}>User {uid}</option>
            ))}
          </select>

          <p style={{ color: "#555" }}>
            Showing {filteredPosts.length} post{filteredPosts.length !== 1 ? "s" : ""}
          </p>

          <ul>
            {filteredPosts.map((post) => (
              <li key={post.id}>
                <b>{post.title}</b>
                <p>{post.body}</p>
              </li>
            ))}
          </ul>
        </>
      )}

      {loading && <p>Loading posts...</p>}

    </div>
  );
}

export default FakePostList;
