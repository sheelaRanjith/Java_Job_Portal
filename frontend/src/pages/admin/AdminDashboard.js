import React, { useEffect, useState } from 'react';
import api from '../../services/api';

const AdminDashboard = () => {
  const [users, setUsers] = useState([]);
  const [stats, setStats] = useState({ users: 0, jobs: 0, applications: 0 });

  const load = async () => {
    const usersRes = await api.get('/api/admin/users');
    const jobsRes = await api.get('/api/jobs/approved');
    setUsers(usersRes.data);
    setStats({ users: usersRes.data.length, jobs: jobsRes.data.totalElements || 0, applications: 0 });
  };

  useEffect(() => { load(); }, []);

  return <div className="container mt-4"><h3>Admin Dashboard</h3>
    <div className="row mb-3">
      <div className="col"><div className="card p-3">Users: {stats.users}</div></div>
      <div className="col"><div className="card p-3">Jobs: {stats.jobs}</div></div>
      <div className="col"><div className="card p-3">Applications: {stats.applications}</div></div>
    </div>
    <h5>Users</h5>
    <ul className="list-group">{users.map(u => <li key={u.id} className="list-group-item">{u.fullName} - {u.role} - {String(u.approved)}</li>)}</ul>
  </div>;
};

export default AdminDashboard;
