import React, { useState } from "react";
import "./StudentManager.css";

function StudentManager1() {

  const [students, setStudents] = useState([
    { id: 1, name: "Ravi", course: "CSE" },
    { id: 2, name: "Anita", course: "ECE" },
    { id: 3, name: "Kiran", course: "IT" },
    { id: 4, name: "Meena", course: "EEE" },
    { id: 5, name: "Rahul", course: "Mechanical" }
  ]);

  const [newStudent, setNewStudent] = useState({ id: "", name: "", course: "" });
  const [editingId, setEditingId] = useState(null);
  const [error, setError] = useState("");

  const handleChange = (e) => {
    setNewStudent({ ...newStudent, [e.target.name]: e.target.value });
    setError("");
  };

  const addStudent = () => {
    if (!newStudent.id || !newStudent.name || !newStudent.course) {
      setError("Please fill all fields");
      return;
    }

    const idNum = Number(newStudent.id);
    const duplicate = students.find((s) => s.id === idNum);
    if (duplicate) {
      setError(`ID ${idNum} already exists. Please use a unique ID.`);
      return;
    }

    setStudents([...students, { ...newStudent, id: idNum }]);
    setNewStudent({ id: "", name: "", course: "" });
    setError("");
  };

  const startEdit = (student) => {
    setEditingId(student.id);
    setNewStudent({ id: student.id, name: student.name, course: student.course });
    setError("");
  };

  const saveEdit = () => {
    if (!newStudent.name || !newStudent.course) {
      setError("Please fill all fields");
      return;
    }
    setStudents(students.map((s) =>
      s.id === editingId ? { ...s, name: newStudent.name, course: newStudent.course } : s
    ));
    setEditingId(null);
    setNewStudent({ id: "", name: "", course: "" });
    setError("");
  };

  const cancelEdit = () => {
    setEditingId(null);
    setNewStudent({ id: "", name: "", course: "" });
    setError("");
  };

  const deleteStudent = (id) => {
    setStudents(students.filter((s) => s.id !== id));
  };

  return (
    <div className="container">

      <h2>Student Manager</h2>

      <div className="form">
        <input
          type="number"
          name="id"
          placeholder="Enter ID"
          value={newStudent.id}
          onChange={handleChange}
          disabled={editingId !== null}
        />
        <input
          type="text"
          name="name"
          placeholder="Enter Name"
          value={newStudent.name}
          onChange={handleChange}
        />
        <input
          type="text"
          name="course"
          placeholder="Enter Course"
          value={newStudent.course}
          onChange={handleChange}
        />

        {editingId !== null ? (
          <>
            <button onClick={saveEdit}>Save</button>
            <button className="cancelBtn" onClick={cancelEdit}>Cancel</button>
          </>
        ) : (
          <button onClick={addStudent}>Add Student</button>
        )}
      </div>

      {error && <p className="errorMsg">{error}</p>}

      {students.length === 0 ? (
        <p className="empty">No students available</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Course</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {students.map((student) => (
              <tr key={student.id}>
                <td>{student.id}</td>
                <td>{student.name}</td>
                <td>{student.course}</td>
                <td>
                  <button className="editBtn" onClick={() => startEdit(student)}>Edit</button>
                  <button className="deleteBtn" onClick={() => deleteStudent(student.id)}>Delete</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

    </div>
  );
}

export default StudentManager1;
