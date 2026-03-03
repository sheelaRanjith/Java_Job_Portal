import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import api from '../../services/api';

const JobListPage = () => {
  const [jobs, setJobs] = useState([]);
  const [filters, setFilters] = useState({ location: '', skill: '' });

  const load = async () => {
    const { data } = await api.get('/api/jobs/search', { params: { ...filters } });
    setJobs(data.content || []);
  };

  useEffect(() => { load(); }, []);

  return <div className="container mt-4"><h3>Approved Jobs</h3>
    <div className="row g-2 mb-3">
      <div className="col"><input className="form-control" placeholder="Location" onChange={(e)=>setFilters({...filters,location:e.target.value})} /></div>
      <div className="col"><input className="form-control" placeholder="Skill" onChange={(e)=>setFilters({...filters,skill:e.target.value})} /></div>
      <div className="col"><button className="btn btn-secondary" onClick={load}>Search</button></div>
    </div>
    {jobs.map((job)=> <div key={job.id} className="card p-3 mb-2"><h5>{job.title}</h5><p>{job.location} | {job.skills}</p><Link to={`/candidate/apply/${job.id}`} className="btn btn-outline-primary">Apply</Link></div>)}
  </div>;
};

export default JobListPage;
