package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@Deprecated
public interface Logger {
    LogLevel getLevel();

    void log(LogLevel logLevel, LogDomain logDomain, String str);
}
