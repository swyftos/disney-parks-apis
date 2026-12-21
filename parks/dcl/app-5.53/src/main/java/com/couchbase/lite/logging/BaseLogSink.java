package com.couchbase.lite.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.logging.AbstractLogSink;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
