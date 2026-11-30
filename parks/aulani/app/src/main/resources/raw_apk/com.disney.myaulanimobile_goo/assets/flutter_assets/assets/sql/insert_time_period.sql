INSERT
  OR REPLACE INTO time_period (
    endTime,
    scheduleDate,
    startTime,
    ownerId,
    subScheduleTypeName,
    timezone 
  )
VALUES
  (
    ?,
    ?,
    ?,
    ?,
    ?,
    ?
  )
  