CREATE TABLE favorite_activity (
  id TEXT PRIMARY KEY NOT NULL UNIQUE,
  isOffResort TEXT,
  offResortLabel TEXT,
  title TEXT,
  icon TEXT,
  mediaIcon TEXT,
  labelIndicator TEXT,
  serviceType TEXT,
  locationId TEXT,
  isBookable INT
);
