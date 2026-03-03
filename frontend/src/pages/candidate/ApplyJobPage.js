import React, { useState } from 'react';
import { useParams } from 'react-router-dom';
import api from '../../services/api';

const ApplyJobPage = () => {
  const { jobId } = useParams();
  const [candidateId, setCandidateId] = useState('');
  const [resume, setResume] = useState(null);
  const [message, setMessage] = useState('');

  const submit = async (e) => {
    e.preventDefault();
    const formData = new FormData();
    formData.append('payload', new Blob([JSON.stringify({ jobId: Number(jobId), candidateId: Number(candidateId) })], { type: 'application/json' }));
    formData.append('resume', resume);
    await api.post('/api/applications/apply', formData);
    setMessage('Application submitted successfully');
  };

  return <div className="container mt-4"><h3>Apply Job</h3><form onSubmit={submit} className="card p-3">
    <input className="form-control mb-2" placeholder="Candidate ID" onChange={(e)=>setCandidateId(e.target.value)} />
    <input type="file" className="form-control mb-2" accept="application/pdf" onChange={(e)=>setResume(e.target.files[0])} />
    <button className="btn btn-primary">Submit</button>
    {message && <p className="text-success mt-2">{message}</p>}
  </form></div>;
};

export default ApplyJobPage;
