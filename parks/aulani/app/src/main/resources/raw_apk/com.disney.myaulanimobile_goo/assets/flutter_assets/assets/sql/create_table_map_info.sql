CREATE TABLE map_info (
  centerLat FLOAT,
  centerLng FLOAT,
  name TEXT PRIMARY KEY,
  tiles TEXT,
  northEastBoundsLat FLOAT,
  northEastBoundsLng FLOAT,
  southWestBoundsLat FLOAT,
  southWestBoundsLng FLOAT,
  zoomInitial INTEGER,
  zoomMax INTEGER,
  zoomMin INTEGER
);