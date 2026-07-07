import React from "react";
import { Routes, Route } from "react-router-dom";
import { AuthProvider } from "./contexts/AuthContext";
import Navbar from "./components/Navbar.jsx";
import Footer from "./components/Footer.jsx";
import ProtectedRoute from "./components/ProtectedRoute.jsx";

import Home from "./pages/Home.jsx";
import AboutUs from "./pages/AboutUs.jsx";

import DonorDashboard from "./pages/DonorDashboard.jsx";
import NGODashboard from "./components/NGODashboard.jsx";
import AdminDashboard from "./components/AdminDashboard.jsx";

import LoginSelection from "./pages/LoginSelection.jsx";
import RegisterSelection from "./pages/RegisterSelection.jsx";
import DonorLogin from "./pages/DonorLogin.jsx";
import NGOLogin from "./pages/NGOLogin.jsx";
import DonorRegistration from "./pages/DonorRegistration.jsx";
import NGORegistration from "./pages/NGORegistration.jsx";
import DonateFundraiser from "./pages/DonateFundraiser";

// 🔥 FUNDRAISER COMPONENTS
import CreateFundraiser from "./pages/CreateFundraiser.jsx";
import FundraiserList from "./pages/FundraiserList.jsx";

function App() {
  return (
    <AuthProvider>
      <div className="bg-white min-h-screen flex flex-col">
        <Navbar />

        <Routes>
          {/* PUBLIC ROUTES */}
          <Route path="/" element={<Home />} />
          <Route path="/about" element={<AboutUs />} />

          {/* LOGIN ROUTES */}
          <Route path="/login" element={<LoginSelection />} />
          <Route path="/login/donor" element={<DonorLogin />} />
          <Route path="/login/ngo" element={<NGOLogin />} />

          {/* REGISTER ROUTES */}
          <Route path="/register" element={<RegisterSelection />} />
          <Route path="/register/donor" element={<DonorRegistration />} />
          <Route path="/register/ngo" element={<NGORegistration />} />

          {/* ================= DONOR ROUTES ================= */}
          <Route
            path="/donor-dashboard"
            element={
              <ProtectedRoute requireDonor={true}>
                <DonorDashboard />
              </ProtectedRoute>
            }
          />

          {/* 🔥 DONOR – VIEW & DONATE FUNDRAISERS */}
          <Route
            path="/donor/fundraisers"
            element={
              <ProtectedRoute requireDonor={true}>
                <FundraiserList />
              </ProtectedRoute>
            }
          />

          {/* ================= NGO ROUTES ================= */}
          <Route
            path="/ngo-dashboard"
            element={
              <ProtectedRoute requireNGO={true}>
                <NGODashboard />
              </ProtectedRoute>
            }
          />

          {/* 🔥 NGO – CREATE FUNDRAISER */}
          <Route
            path="/ngo/fundraiser/create"
            element={
              <ProtectedRoute requireNGO={true}>
                <CreateFundraiser />
              </ProtectedRoute>
            }
          />

          <Route
            path="/donor/fundraisers/:requestId"
            element={
              <ProtectedRoute requireDonor={true}>
                <DonateFundraiser />
              </ProtectedRoute>
            }
          />

          {/* ================= ADMIN ROUTES ================= */}
          <Route
            path="/admin-dashboard"
            element={
              <ProtectedRoute requireAdmin={true}>
                <AdminDashboard />
              </ProtectedRoute>
            }
          />
        </Routes>

        <Footer />
      </div>
    </AuthProvider>
  );
}

export default App;
