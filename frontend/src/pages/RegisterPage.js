import React, { useState } from 'react';
import api from '../services/api';

const RegisterPage = () => {
  const [form, setForm] = useState({ fullName:'', email:'', password:'', role:'CANDIDATE' });
  const [msg, setMsg] = useState('');

  const submit = async (e) => {
    e.preventDefault();
    await api.post('/api/auth/register', form);
    setMsg('Registration completed. Employers require admin approval.');
  };

  return <div className="container mt-5"><h2>Register</h2><form onSubmit={submit} className="card p-4">
    <input className="form-control mb-2" placeholder="Full Name" onChange={(e)=>setForm({...form,fullName:e.target.value})} />
    <input className="form-control mb-2" placeholder="Email" onChange={(e)=>setForm({...form,email:e.target.value})} />
    <input type="password" className="form-control mb-2" placeholder="Password" onChange={(e)=>setForm({...form,password:e.target.value})} />
    <select className="form-select mb-2" onChange={(e)=>setForm({...form,role:e.target.value})}>
      <option value="CANDIDATE">Candidate</option><option value="EMPLOYER">Employer</option>
    </select>
    <button className="btn btn-success">Register</button>
    {msg && <p className="text-success mt-2">{msg}</p>}
  </form></div>;
};

export default RegisterPage;
