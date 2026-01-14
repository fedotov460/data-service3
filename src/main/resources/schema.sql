CREATE TABLE IF NOT EXISTS user_event (
    id          BIGSERIAL PRIMARY KEY,
    event_type  TEXT NOT NULL,
    event_time  TIMESTAMPTZ NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_userevent_time ON user_event(event_time);
CREATE INDEX IF NOT EXISTS idx_userevent_type ON user_event(event_type);