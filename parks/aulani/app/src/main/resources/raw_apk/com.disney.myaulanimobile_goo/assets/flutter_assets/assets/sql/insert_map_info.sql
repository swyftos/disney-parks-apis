INSERT
  OR REPLACE INTO map_info (
    centerLat,
    centerLng,
    name,
    tiles,
    northEastBoundsLat,
    northEastBoundsLng,
    southWestBoundsLat,
    southWestBoundsLng,
    zoomInitial,
    zoomMax,
    zoomMin
  )
VALUES
  (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)