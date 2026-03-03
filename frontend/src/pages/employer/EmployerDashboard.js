import React, { useState } from 'react';
import api from '../../services/api';

const EmployerDashboard = () => {
  const [form, setForm] = useState({ title:'', description:'', location:'', skills:'', employerId:'' });
  const [msg, setMsg] = useState('');

  const submit = async (e) => {
    e.preventDefault();
    await api.post('/api/jobs', { ...form, employerId: Number(form.employerId) });
    setMsg('Job posted and awaiting admin approval.');
  };

  return <div className="container mt-4"><h3>Employer Dashboard</h3><form onSubmit={submit} className="card p-3">
    <input className="form-control mb-2" placeholder="Employer ID" onChange={(e)=>setForm({...form,employerId:e.target.value})} />
    <input className="form-control mb-2" placeholder="Job Title" onChange={(e)=>setForm({...form,title:e.target.value})} />
    <textarea className="form-control mb-2" placeholder="Description" onChange={(e)=>setForm({...form,description:e.target.value})} />
    <input className="form-control mb-2" placeholder="Location" onChange={(e)=>setForm({...form,location:e.target.value})} />
    <input className="form-control mb-2" placeholder="Skills" onChange={(e)=>setForm({...form,skills:e.target.value})} />
    <button className="btn btn-success">Post Job</button>
    {msg && <p className="text-success mt-2">{msg}</p>}
  </form></div>;
};

export default EmployerDashboard;
