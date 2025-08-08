CREATE TABLE web_traffic (
                             id SERIAL PRIMARY KEY,
                             page_url TEXT,
                             user_id TEXT,
                             session_duration DOUBLE PRECISION,
                             timestamp TIMESTAMPTZ
);

-- Convert to hypertable
SELECT create_hypertable('web_traffic', 'timestamp');
