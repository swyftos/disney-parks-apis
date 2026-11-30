package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated
public interface Logger {
    LogLevel getLevel();

    void log(LogLevel logLevel, LogDomain logDomain, String str);
}
