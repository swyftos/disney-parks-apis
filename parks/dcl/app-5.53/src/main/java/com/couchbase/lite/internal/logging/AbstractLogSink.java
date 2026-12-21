package com.couchbase.lite.internal.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractLogSink {
    private final Set<LogDomain> domains;
    private final LogLevel level;

    protected boolean isLegacy() {
        return false;
    }

    protected abstract void writeLog(LogLevel logLevel, LogDomain logDomain, String str);

    protected static Set<LogDomain> defaultDomains(Collection<LogDomain> collection) {
        return collection == null ? LogDomain.ALL : Collections.unmodifiableSet(new HashSet(collection));
    }

    protected static Set<LogDomain> aggregateDomains(LogDomain logDomain, LogDomain[] logDomainArr) {
        HashSet hashSet = new HashSet();
        hashSet.add((LogDomain) Preconditions.assertNotNull(logDomain, "domain"));
        if (logDomainArr != null) {
            hashSet.addAll(Arrays.asList(logDomainArr));
        }
        return hashSet;
    }

    protected static String listDomains(Set<LogDomain> set) {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        for (LogDomain logDomain : set) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(logDomain);
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    protected AbstractLogSink(LogLevel logLevel, Set<LogDomain> set) {
        this.level = (LogLevel) Preconditions.assertNotNull(logLevel, "level");
        this.domains = (Set) Preconditions.assertNotNull(set, "domains");
    }

    public final LogLevel getLevel() {
        return this.level;
    }

    public final Set<LogDomain> getDomains() {
        return new HashSet(this.domains);
    }

    protected final void log(LogLevel logLevel, LogDomain logDomain, String str) {
        if (this.level.compareTo(logLevel) > 0 || !this.domains.contains(logDomain)) {
            return;
        }
        writeLog(logLevel, logDomain, str);
    }

    protected final boolean similarLevels(AbstractLogSink abstractLogSink) {
        return this.level == abstractLogSink.level;
    }

    protected final boolean similarDomains(AbstractLogSink abstractLogSink) {
        return this.domains.size() == abstractLogSink.domains.size() && this.domains.containsAll(abstractLogSink.domains);
    }
}
