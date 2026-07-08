-- =========================================================================
-- STEP 1: CLEAN AND SEED THE COMPANIES TABLE (10 RECOORDS)
-- =========================================================================
-- Clears previous data to avoid duplicate Primary Key errors
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE jobs;
TRUNCATE TABLE companies;
SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO companies (id, name, email, location, industry, created_at) VALUES
(1, 'TechCorp Solutions', 'contact@techcorp.com', 'Bengaluru, India', 'Information_Technology', '2026-07-07 19:53:54'),
(2, 'FinHealth Global', 'hr@finhealth.com', 'Mumbai, India', 'Banking', '2026-07-07 19:53:54'),
(3, 'EduLearn Academy', 'info@edulearn.org', 'Pune, India', 'Education', '2026-07-07 19:53:54'),
(4, 'MedLife Diagnostics', 'careers@medlife.com', 'Hyderabad, India', 'Healthcare', '2026-07-08 09:00:00'),
(5, 'Grand Plaza Resorts', 'hiring@grandplaza.com', 'Goa, India', 'Hospitality', '2026-07-08 09:15:00'),
(6, 'Apex Cyber Systems', 'sec@apexcyber.io', 'Bengaluru, India', 'Information_Technology', '2026-07-08 10:30:00'),
(7, 'Capital Trust Bank', 'recruitment@captrust.com', 'Mumbai, India', 'Banking', '2026-07-08 11:00:00'),
(8, 'Global BioPharma', 'jobs@biopharma.org', 'Hyderabad, India', 'Healthcare', '2026-07-08 11:45:00'),
(9, 'Scholar Ship Group', 'talent@scholarship.edu', 'Delhi, India', 'Education', '2026-07-08 13:20:00'),
(10, 'Ocean Breeze Hotels', 'hr@oceanbreeze.com', 'Kochi, India', 'Hospitality', '2026-07-08 14:00:00');


-- =========================================================================
-- STEP 2: SEED THE JOBS TABLE (30 RECORDS)
-- =========================================================================
-- Exhaustive matrix covering all 5 industries, JobTypes, JobStatuses, and varied salary ranges
INSERT INTO jobs (id, title, description, salary, location, job_type, posted_date, status, company_id) VALUES
-- Company 1: TechCorp Solutions (Information_Technology)
(1, 'Backend Java Engineer', 'Develop high-scale Spring Boot REST APIs.', 1500000.00, 'Bengaluru, India', 'FULL_TIME', '2026-07-07 19:54:04', 'AVAILABLE', 1),
(2, 'Frontend Developer', 'Build slick user interfaces using React.', 1200000.00, 'Remote', 'FULL_TIME', '2026-07-07 19:54:04', 'AVAILABLE', 1),
(3, 'Cloud Support Associate', 'Monitor deployment servers and handle basic AWS queries.', 550000.00, 'Bengaluru, India', 'CONTRACT', '2026-07-08 08:00:00', 'AVAILABLE', 1),

-- Company 2: FinHealth Global (Banking)
(4, 'Data Analyst', 'Analyze financial transaction datasets.', 950000.00, 'Mumbai, India', 'CONTRACT', '2026-07-07 19:54:04', 'AVAILABLE', 2),
(5, 'DevOps Architect', 'Manage cloud infrastructure pipelines.', 2400000.00, 'Mumbai, India', 'FULL_TIME', '2026-07-07 19:54:04', 'UNAVAILABLE', 2),
(6, 'Risk Management Specialist', 'Perform regular auditing checks on active trade books.', 1750000.00, 'Remote', 'FULL_TIME', '2026-07-08 08:30:00', 'AVAILABLE', 2),

-- Company 3: EduLearn Academy (Education)
(7, 'Content Creator', 'Produce educational videos and technical blogs.', 600000.00, 'Pune, India', 'CONTRACT', '2026-07-07 19:54:04', 'AVAILABLE', 3),
(8, 'Curriculum Planner', 'Draft syllabus maps for computer science streams.', 750000.00, 'Pune, India', 'FULL_TIME', '2026-07-08 09:10:00', 'AVAILABLE', 3),
(9, 'Online Mathematics Tutor', 'Conduct evening sessions for high school seniors.', 400000.00, 'Remote', 'CONTRACT', '2026-07-08 09:40:00', 'UNAVAILABLE', 3),

-- Company 4: MedLife Diagnostics (Healthcare)
(10, 'Senior Cardiologist', 'Provide specialized outpatient cardiac treatments.', 3500000.00, 'Hyderabad, India', 'FULL_TIME', '2026-07-08 10:00:00', 'AVAILABLE', 4),
(11, 'Lab Technician', 'Analyze clinical blood and tissue samples.', 450000.00, 'Hyderabad, India', 'CONTRACT', '2026-07-08 10:15:00', 'AVAILABLE', 4),
(12, 'Medical Record Clerk', 'Maintain health data records securely.', 350000.00, 'Remote', 'CONTRACT', '2026-07-08 10:30:00', 'UNAVAILABLE', 4),

-- Company 5: Grand Plaza Resorts (Hospitality)
(13, 'Hotel General Manager', 'Oversee operations and guest satisfaction metrics.', 1800000.00, 'Goa, India', 'FULL_TIME', '2026-07-08 11:00:00', 'AVAILABLE', 5),
(14, 'Executive Pastry Chef', 'Design seasonal baked goods menu plans.', 800000.00, 'Goa, India', 'CONTRACT', '2026-07-08 11:15:00', 'AVAILABLE', 5),
(15, 'Front Desk Agent', 'Handle guest check-ins and reservations.', 400000.00, 'Goa, India', 'FULL_TIME', '2026-07-08 11:30:00', 'UNAVAILABLE', 5),

-- Company 6: Apex Cyber Systems (Information_Technology)
(16, 'Cybersecurity Lead', 'Defend target networks and execute system audits.', 2900000.00, 'Bengaluru, India', 'FULL_TIME', '2026-07-08 12:00:00', 'AVAILABLE', 6),
(17, 'Penetration Tester', 'Run vulnerability scans and manual security checks.', 1400000.00, 'Remote', 'CONTRACT', '2026-07-08 12:15:00', 'AVAILABLE', 6),
(18, 'SOC Security Intern', 'Monitor daily firewall logs for anomaly triggers.', 300000.00, 'Bengaluru, India', 'CONTRACT', '2026-07-08 12:30:00', 'UNAVAILABLE', 6),

-- Company 7: Capital Trust Bank (Banking)
(19, 'Investment Banker', 'Manage corporate asset portfolios and valuations.', 2800000.00, 'Mumbai, India', 'FULL_TIME', '2026-07-08 13:00:00', 'AVAILABLE', 7),
(20, 'Loan Verification Officer', 'Review incoming mortgage applications and records.', 650000.00, 'Mumbai, India', 'FULL_TIME', '2026-07-08 13:15:00', 'AVAILABLE', 7),
(21, 'Telesales Representative', 'Call pre-approved leads to pitch credit card upgrades.', 320000.00, 'Remote', 'CONTRACT', '2026-07-08 13:30:00', 'UNAVAILABLE', 7),

-- Company 8: Global BioPharma (Healthcare)
(22, 'Research Pharmacist', 'Formulate test chemical mixtures for drug testing.', 2100000.00, 'Hyderabad, India', 'FULL_TIME', '2026-07-08 14:00:00', 'AVAILABLE', 8),
(23, 'Clinical Trial Assistant', 'Record physical patient feedback parameters.', 500000.00, 'Hyderabad, India', 'CONTRACT', '2026-07-08 14:15:00', 'AVAILABLE', 8),
(24, 'Data Entry Operator', 'Log raw historical research figures inside databases.', 280000.00, 'Remote', 'CONTRACT', '2026-07-08 14:30:00', 'UNAVAILABLE', 8),

-- Company 9: Scholar Ship Group (Education)
(25, 'Academic Principal', 'Manage operations, staff distributions, and budgeting.', 1600000.00, 'Delhi, India', 'FULL_TIME', '2026-07-08 15:00:00', 'AVAILABLE', 9),
(26, 'Physics Lecturer', 'Conduct standard lectures for advanced students.', 850000.00, 'Delhi, India', 'FULL_TIME', '2026-07-08 15:15:00', 'AVAILABLE', 9),
(27, 'Substitute Teacher', 'Take over classes when main teachers are on leave.', 300000.00, 'Delhi, India', 'CONTRACT', '2026-07-08 15:30:00', 'UNAVAILABLE', 9),

-- Company 10: Ocean Breeze Hotels (Hospitality)
(28, 'Resort Event Manager', 'Coordinate corporate workshops and weddings.', 1100000.00, 'Kochi, India', 'FULL_TIME', '2026-07-08 16:00:00', 'AVAILABLE', 10),
(29, 'Sous Chef', 'Oversee kitchen assignments and preserve recipe metrics.', 900000.00, 'Kochi, India', 'FULL_TIME', '2026-07-08 16:15:00', 'AVAILABLE', 10),
(30, 'Housekeeping Supervisor', 'Audit room hygiene statuses and update inventories.', 380000.00, 'Kochi, India', 'CONTRACT', '2026-07-08 16:30:00', 'UNAVAILABLE', 10);
