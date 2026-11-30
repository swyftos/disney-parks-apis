CREATE TABLE facility (
  card TEXT,
  categoryId TEXT,
  contentType TEXT,
  displayOrder INT,
  latitude FLOAT,
  longitude FLOAT,
  nameHtml FLOAT,
  nameText FLOAT,
  icon TEXT,
  id INTEGER,
  subType TEXT,
  type TEXT,
  title TEXT,
  PRIMARY KEY (id, categoryId)
);
CREATE INDEX idx_facility_category ON facility (categoryId);
CREATE INDEX idx_facility_lat_lng ON facility (latitude, longitude);
