import React, { useEffect, useState } from 'react';
import { adminService } from '../services/adminService';
import 'bootstrap/dist/css/bootstrap.min.css';

const AdminDashboard = () => {
    const [pendingNgos, setPendingNgos] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [successMessage, setSuccessMessage] = useState('');

    const fetchNgos = async () => {
        try {
            const data = await adminService.getAllNGOs();
            // Filter only PENDING NGOs
            const pending = data.filter(ngo => ngo.status === 'PENDING');
            setPendingNgos(pending);
            setLoading(false);
        } catch (err) {
            console.error("Error fetching NGOs:", err);
            setError("Failed to load NGOs.");
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchNgos();
    }, []);

    const handleApprove = async (ngoId) => {
        try {
            await adminService.approveNGO(ngoId);
            setSuccessMessage("NGO approved successfully. Email notification sent.");
            // Refresh list
            fetchNgos();

            // Clear success message after 3 seconds
            setTimeout(() => setSuccessMessage(''), 3000);
        } catch (err) {
            console.error("Error approving NGO:", err);
            alert("Failed to approve NGO.");
        }
    };

    if (loading) return <div className="text-center mt-5">Loading...</div>;

    return (
        <div className="container mt-5">
            <h2 className="mb-4">Admin Dashboard - Pending Approvals</h2>

            {error && <div className="alert alert-danger">{error}</div>}
            {successMessage && <div className="alert alert-success">{successMessage}</div>}

            {pendingNgos.length === 0 ? (
                <div className="alert alert-info">No pending NGO registrations.</div>
            ) : (
                <div className="table-responsive">
                    <table className="table table-striped table-hover shadow-sm">
                        <thead className="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Darpan ID</th>
                                <th>Contact</th>
                                <th>City</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            {pendingNgos.map((ngo) => (
                                <tr key={ngo.ngoId}>
                                    <td>{ngo.ngoId}</td>
                                    <td>{ngo.name}</td>
                                    <td>{ngo.email}</td>
                                    <td>{ngo.darpanId}</td>
                                    <td>{ngo.contactPhone}</td>
                                    <td>{ngo.city}</td>
                                    <td>
                                        <button
                                            className="btn btn-success btn-sm"
                                            onClick={() => handleApprove(ngo.ngoId)}
                                        >
                                            Approve
                                        </button>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
};

export default AdminDashboard;
