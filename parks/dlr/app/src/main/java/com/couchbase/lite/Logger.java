package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Deprecated
public interface Logger {
    LogLevel getLevel();

    void log(LogLevel logLevel, LogDomain logDomain, String str);
}
