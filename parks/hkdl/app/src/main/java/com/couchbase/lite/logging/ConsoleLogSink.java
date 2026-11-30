package com.couchbase.lite.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.logging.AbstractLogSink;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class ConsoleLogSink extends AbstractLogSink {

    /* JADX INFO: renamed from: com.couchbase.lite.logging.ConsoleLogSink$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$couchbase$lite$LogLevel = iArr;
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$couchbase$lite$LogLevel[LogLevel.VERBOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$couchbase$lite$LogLevel[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$couchbase$lite$LogLevel[LogLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$couchbase$lite$LogLevel[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ConsoleLogSink(LogLevel logLevel) {
        this(logLevel, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsoleLogSink)) {
            return false;
        }
        ConsoleLogSink consoleLogSink = (ConsoleLogSink) obj;
        return similarLevels(consoleLogSink) && similarDomains(consoleLogSink);
    }

    public final int hashCode() {
        return Objects.hash(getLevel(), getDomains());
    }

    public final String toString() {
        return "ConsoleLogSink{" + AbstractLogSink.listDomains(getDomains()) + "@" + getLevel() + "}";
    }

    @Override // com.couchbase.lite.internal.logging.AbstractLogSink
    protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
        String str2 = "CouchbaseLite/" + logDomain;
        int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$LogLevel[logLevel.ordinal()];
        if (i == 1) {
            LogInstrumentation.d(str2, str);
            return;
        }
        if (i == 2) {
            LogInstrumentation.v(str2, str);
            return;
        }
        if (i == 3) {
            LogInstrumentation.i(str2, str);
        } else if (i == 4) {
            LogInstrumentation.w(str2, str);
        } else {
            if (i != 5) {
                return;
            }
            LogInstrumentation.e(str2, str);
        }
    }

    public ConsoleLogSink(LogLevel logLevel, LogDomain logDomain, LogDomain... logDomainArr) {
        this(logLevel, AbstractLogSink.aggregateDomains(logDomain, logDomainArr));
    }

    public ConsoleLogSink(LogLevel logLevel, Collection<LogDomain> collection) {
        super(logLevel, AbstractLogSink.defaultDomains(collection));
    }
}
