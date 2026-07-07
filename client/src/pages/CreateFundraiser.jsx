import { useState } from "react";
import api from "../services/api.js";

const CreateFundraiser = () => {
  const [form, setForm] = useState({
    title: "",
    description: "",
    targetAmount: "",
    deadline: "",
  });

  const [loading, setLoading] = useState(false);
  const ngoId = 1; // TODO: replace with logged-in NGO ID

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const submitHandler = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await api.post(`/ngo/requests/fundraiser?ngoId=${ngoId}`, form);
      alert("🎉 Fundraiser created successfully");
      setForm({ title: "", description: "", targetAmount: "", deadline: "" });
    } catch (err) {
      alert(err.response?.data || "❌ Error creating fundraiser");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mt-5 pt-4">
      <div className="row justify-content-center">
        <div className="col-md-8 col-lg-6">
          <div className="card shadow-sm border-0 rounded-4">
            
            {/* HEADER */}
            <div className="card-header bg-success text-white rounded-top-4">
              <h4 className="mb-0 text-center">Create Fundraiser</h4>
              <p className="mb-0 text-center small">
                Raise funds to support your cause
              </p>
            </div>

            {/* BODY */}
            <div className="card-body p-4">
              <form onSubmit={submitHandler}>
                
                {/* TITLE */}
                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    Fundraiser Title <span className="text-danger">*</span>
                  </label>
                  <input
                    type="text"
                    className="form-control"
                    name="title"
                    placeholder="Eg. Help Flood Victims in Assam"
                    value={form.title}
                    onChange={handleChange}
                    required
                  />
                </div>

                {/* DESCRIPTION */}
                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    Description <span className="text-danger">*</span>
                  </label>
                  <textarea
                    className="form-control"
                    name="description"
                    rows="4"
                    placeholder="Explain why this fundraiser is important..."
                    value={form.description}
                    onChange={handleChange}
                    required
                  ></textarea>
                </div>

                {/* TARGET AMOUNT */}
                <div className="mb-3">
                  <label className="form-label fw-semibold">
                    Target Amount (₹) <span className="text-danger">*</span>
                  </label>
                  <input
                    type="number"
                    className="form-control"
                    name="targetAmount"
                    placeholder="Eg. 50000"
                    value={form.targetAmount}
                    onChange={handleChange}
                    required
                    min="1"
                  />
                </div>

                {/* DEADLINE */}
                <div className="mb-4">
                  <label className="form-label fw-semibold">
                    Deadline <span className="text-danger">*</span>
                  </label>
                  <input
                    type="date"
                    className="form-control"
                    name="deadline"
                    value={form.deadline}
                    onChange={handleChange}
                    required
                  />
                </div>

                {/* SUBMIT */}
                <div className="d-grid">
                  <button
                    type="submit"
                    className="btn btn-success btn-lg rounded-pill"
                    disabled={loading}
                  >
                    {loading ? "Creating..." : "Create Fundraiser"}
                  </button>
                </div>
              </form>
            </div>

            {/* FOOTER */}
            <div className="card-footer text-center bg-light small text-muted">
              Please ensure all details are accurate before submitting
            </div>

          </div>
        </div>
      </div>
    </div>
  );
};

export default CreateFundraiser;
