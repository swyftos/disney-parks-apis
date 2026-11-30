INSERT
  OR REPLACE INTO Log(
    level,
    msg,
    stacktrace,
    timestampUtc,
    xconversationid
  )
VALUES
  (?, ?, ?, ?, ?)
  