import React from 'react';
import { Link } from 'react-router-dom';

const CandidateDashboard = () => (
  <div className="container mt-4">
    <h3>Candidate Dashboard</h3>
    <Link className="btn btn-primary" to="/candidate/jobs">Browse Jobs</Link>
  </div>
);

export default CandidateDashboard;
