import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';
import { useAuth } from '../context/AuthContext';

const LoginPage = () => {
  const [form, setForm] = useState({ email: '', password: '' });
  const [error, setError] = useState('');
  const navigate = useNavigate();
  const { login } = useAuth();

  const submit = async (e) => {
    e.preventDefault();
    try {
      const { data } = await api.post('/api/auth/login', form);
      login(data);
      navigate(`/${data.role.toLowerCase()}`);
    } catch (err) {
      setError(err.response?.data?.error || 'Login failed');
    }
  };

  return <div className="container mt-5"><h2>Login</h2><form onSubmit={submit} className="card p-4">
    {error && <p className="text-danger">{error}</p>}
    <input className="form-control mb-2" placeholder="Email" onChange={(e)=>setForm({...form,email:e.target.value})} />
    <input type="password" className="form-control mb-3" placeholder="Password" onChange={(e)=>setForm({...form,password:e.target.value})} />
    <button className="btn btn-primary">Login</button>
  </form></div>;
};

export default LoginPage;
