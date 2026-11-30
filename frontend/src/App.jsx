
import { useEffect, useState } from 'react'
import './App.css'

function App() {
  const [jobs, setJobs] = useState([])
  const [candidates, setCandidates] = useState([])
  const [selectedJobId, setSelectedJobId] = useState('')
  const [loading, setLoading] = useState(true)
  const [uploading, setUploading] = useState(false)
  const [error, setError] = useState('')
  const [uploadMessage, setUploadMessage] = useState('')

  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [file, setFile] = useState(null)

  // Search and filter states
  const [searchTerm, setSearchTerm] = useState('')
  const [minScore, setMinScore] = useState('0')

  // Fetch all jobs
  useEffect(() => {
    fetch('http://localhost:8080/api/jobs')
        .then((response) => {
          if (!response.ok) {
            throw new Error('Failed to fetch jobs')
          }
          return response.json()
        })
        .then((data) => {
          setJobs(data)

          if (data.length > 0) {
            setSelectedJobId(String(data[0].id))
          }

          setLoading(false)
        })
        .catch((err) => {
          setError(err.message)
          setLoading(false)
        })
  }, [])

  // Fetch candidates for selected job
  useEffect(() => {
    if (!selectedJobId) {
      setCandidates([])
      return
    }

    fetch(`http://localhost:8080/api/candidates/job/${selectedJobId}`)
        .then((response) => {
          if (!response.ok) {
            throw new Error('Failed to fetch candidates')
          }
          return response.json()
        })
        .then((data) => {
          setCandidates(data)
          setError('')
        })
        .catch((err) => setError(err.message))
  }, [selectedJobId])

  // Upload resume with validation
  const handleUpload = async (event) => {
    event.preventDefault()

    if (!name.trim()) {
      setUploadMessage('Please enter a valid candidate name.')
      return
    }

    if (!email.trim()) {
      setUploadMessage('Please enter candidate email.')
      return
    }

    if (!selectedJobId) {
      setUploadMessage('Please select a job.')
      return
    }

    if (!file) {
      setUploadMessage('Please select a PDF resume.')
      return
    }

    if (
        file.type !== 'application/pdf' &&
        !file.name.toLowerCase().endsWith('.pdf')
    ) {
      setUploadMessage('Only PDF files are allowed.')
      return
    }

    if (file.size > 5 * 1024 * 1024) {
      setUploadMessage('File size must be less than 5 MB.')
      return
    }

    setUploading(true)
    setUploadMessage('')

    const formData = new FormData()
    formData.append('name', name.trim())
    formData.append('email', email.trim())
    formData.append('jobId', selectedJobId)
    formData.append('file', file)

    try {
      const response = await fetch(
          'http://localhost:8080/api/candidates/upload',
          {
            method: 'POST',
            body: formData
          }
      )

      if (!response.ok) {
        throw new Error('Resume upload failed.')
      }

      await response.json()

      setName('')
      setEmail('')
      setFile(null)
      setSearchTerm('')
      setMinScore('0')

      event.target.reset()

      const candidateResponse = await fetch(
          `http://localhost:8080/api/candidates/job/${selectedJobId}`
      )

      if (!candidateResponse.ok) {
        throw new Error('Could not refresh candidates.')
      }

      const candidateData = await candidateResponse.json()
      setCandidates(candidateData)

      setUploadMessage('Resume uploaded successfully!')

    } catch (err) {
      setUploadMessage(err.message)
    } finally {
      setUploading(false)
    }
  }

  // Search and filter candidates
  const filteredCandidates = candidates.filter((candidate) => {
    const search = searchTerm.toLowerCase()

    const candidateName = (candidate.name || '').toLowerCase()
    const candidateEmail = (candidate.email || '').toLowerCase()

    const matchesSearch =
        candidateName.includes(search) ||
        candidateEmail.includes(search)

    const matchesScore =
        Number(candidate.score) >= Number(minScore)

    return matchesSearch && matchesScore
  })

  // Find highest matching score
  const topScore = candidates.length > 0
      ? candidates[0].score
      : 0

  return (
      <div className="app">

        {/* Navbar */}
        <header className="navbar">
          <h2>Resume Matcher</h2>

          <nav>
            <span>Dashboard</span>
            <span>Jobs</span>
            <span>Candidates</span>
          </nav>
        </header>

        <main className="dashboard">

          <h1>Resume Matcher Dashboard</h1>

          <p className="subtitle">
            Manage job requirements and find the best matching candidates.
          </p>

          {/* Dashboard Cards */}
          <div className="cards">

            <div className="card">
              <h3>Total Jobs</h3>
              <h2>{jobs.length}</h2>
            </div>

            <div className="card">
              <h3>Total Candidates</h3>
              <h2>{candidates.length}</h2>
            </div>

            <div className="card">
              <h3>Top Match</h3>
              <h2>{topScore}%</h2>
            </div>

          </div>

          {/* Available Jobs */}
          <section className="welcome">
            <h2>Available Jobs</h2>

            {loading && <p>Loading jobs...</p>}

            {error && <p>{error}</p>}

            {!loading && jobs.length === 0 && (
                <p>No jobs available.</p>
            )}

            {jobs.map((job) => (
                <div className="card" key={job.id}>
                  <h3>{job.title}</h3>

                  <p>{job.description}</p>

                  <p>
                    <strong>Required Skills:</strong> {job.requiredSkills}
                  </p>

                  <p>
                    <strong>Job ID:</strong> {job.id}
                  </p>
                </div>
            ))}
          </section>

          {/* Resume Upload Form */}
          <section className="welcome">
            <h2>Upload Candidate Resume</h2>

            <form onSubmit={handleUpload}>

              <p>
                <label>Candidate Name</label>
                <br />

                <input
                    type="text"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    placeholder="Enter candidate name"
                    required
                />
              </p>

              <br />

              <p>
                <label>Candidate Email</label>
                <br />

                <input
                    type="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    placeholder="Enter candidate email"
                    required
                />
              </p>

              <br />

              <p>
                <label>Select Job</label>
                <br />

                <select
                    value={selectedJobId}
                    onChange={(e) => setSelectedJobId(e.target.value)}
                    required
                >
                  <option value="">Select a job</option>

                  {jobs.map((job) => (
                      <option key={job.id} value={job.id}>
                        {job.title}
                      </option>
                  ))}
                </select>
              </p>

              <br />

              <p>
                <label>Upload Resume (PDF - Maximum 5 MB)</label>
                <br />

                <input
                    type="file"
                    accept=".pdf,application/pdf"
                    onChange={(e) => {
                      setFile(e.target.files[0] || null)
                      setUploadMessage('')
                    }}
                    required
                />
              </p>

              <br />

              <button
                  type="submit"
                  disabled={uploading || !selectedJobId}
              >
                {uploading ? 'Uploading...' : 'Upload Resume'}
              </button>

              {uploadMessage && (
                  <p>{uploadMessage}</p>
              )}

            </form>
          </section>

          {/* Ranked Candidates */}
          <section className="welcome">
            <h2>Ranked Candidates</h2>

            {/* Search and Filter */}
            <div className="candidate-filters">

              <div className="filter-field">
                <label>Search Candidate</label>

                <input
                    type="text"
                    placeholder="Search by name or email..."
                    value={searchTerm}
                    onChange={(e) => setSearchTerm(e.target.value)}
                />
              </div>

              <div className="filter-field">
                <label>Minimum Match Score</label>

                <select
                    value={minScore}
                    onChange={(e) => setMinScore(e.target.value)}
                >
                  <option value="0">All Scores</option>
                  <option value="50">50% and above</option>
                  <option value="60">60% and above</option>
                  <option value="70">70% and above</option>
                  <option value="80">80% and above</option>
                  <option value="90">90% and above</option>
                </select>
              </div>

            </div>

            <p>
              Showing {filteredCandidates.length} of {candidates.length} candidates
            </p>

            {filteredCandidates.length === 0 ? (
                <p>No matching candidates found.</p>
            ) : (

                <div className="table-container">

                  <table className="candidate-table">

                    <thead>
                    <tr>
                      <th>Rank</th>
                      <th>Candidate</th>
                      <th>Email</th>
                      <th>Resume</th>
                      <th>Match Score</th>
                    </tr>
                    </thead>

                    <tbody>

                    {filteredCandidates.map((candidate, index) => (
                        <tr
                            key={candidate.id}
                            className={index === 0 ? 'top-candidate' : ''}
                        >

                          <td>
                            {index === 0 ? '🏆 1' : `#${index + 1}`}
                          </td>

                          <td>{candidate.name}</td>

                          <td>{candidate.email}</td>

                          <td>{candidate.resumeFilename}</td>

                          <td>
                            <strong>{candidate.score}%</strong>

                            <div className="score-bar">
                              <div
                                  className="score-fill"
                                  style={{
                                    width: `${candidate.score}%`
                                  }}
                              />
                            </div>
                          </td>

                        </tr>
                    ))}

                    </tbody>

                  </table>

                </div>
            )}

          </section>

        </main>
      </div>
  )
}

export default App
