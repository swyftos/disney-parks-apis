package com.couchbase.lite.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.logging.AbstractLogSink;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class BaseLogSink extends AbstractLogSink {
    public BaseLogSink(LogLevel logLevel) {
        this(logLevel, null);
    }

    public BaseLogSink(LogLevel logLevel, LogDomain logDomain, LogDomain... logDomainArr) {
        this(logLevel, AbstractLogSink.aggregateDomains(logDomain, logDomainArr));
    }

    protected BaseLogSink(LogLevel logLevel, Collection<LogDomain> collection) {
        super(logLevel, AbstractLogSink.defaultDomains(collection));
    }
}
