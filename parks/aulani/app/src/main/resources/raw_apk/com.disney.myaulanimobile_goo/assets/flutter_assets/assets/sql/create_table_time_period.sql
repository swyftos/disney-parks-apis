CREATE TABLE time_period(
  endTime TEXT,
  scheduleDate INTEGER,
  startTime TEXT,
  ownerId INTEGER,
  subScheduleTypeName TEXT,
  timezone TEXT,
  FOREIGN KEY(ownerId) REFERENCES resort_activity(id)
);
