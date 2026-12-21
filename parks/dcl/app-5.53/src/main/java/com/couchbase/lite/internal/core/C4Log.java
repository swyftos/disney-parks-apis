package com.couchbase.lite.internal.core;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.core.impl.NativeC4Log;
import com.couchbase.lite.internal.logging.LogSinksImpl;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4Log {
    private static final CallbackGuard CALLBACK;
    private static final AtomicReference<Instrumentation> CALLBACK_INSTRUMENTATION;
    private static final Set<String> KNOWN_C4_LOGGING_DOMAINS;
    private static final Map<String, LogDomain> LOGGING_DOMAIN_FROM_C4;
    private static final Map<LogDomain, Set<String>> LOGGING_DOMAIN_TO_C4;
    private static final Map<LogDomain, String> LOGGING_DOMAIN_TO_CANONICAL_C4;
    private static final Map<Integer, LogLevel> LOG_LEVEL_FROM_C4;
    private static final Map<LogLevel, Integer> LOG_LEVEL_TO_C4;
    private final NativeImpl impl;

    public interface Instrumentation {
        boolean onCallback(String str, int i, String str2);

        boolean onLogToCore(LogDomain logDomain, LogLevel logLevel, String str);
    }

    public interface NativeImpl {
        void nLog(String str, int i, String str2);

        void nSetBinaryFileLevel(int i);

        void nSetCallbackLevel(int i);

        void nSetLevel(String str, int i);

        void nWriteToBinaryFile(String str, int i, int i2, long j, boolean z, String str2);
    }

    private static final class CallbackGuard extends ThreadLocal<Boolean> {
        private CallbackGuard() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean initialValue() {
            return Boolean.FALSE;
        }

        public boolean isInUse() {
            Boolean bool = (Boolean) super.get();
            return bool != null && bool.booleanValue();
        }

        public void setInUse(boolean z) {
            super.set(Boolean.valueOf(z));
        }

        @Override // java.lang.ThreadLocal
        public void set(Boolean bool) {
            throw new UnsupportedOperationException("set not supported");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean get() {
            throw new UnsupportedOperationException("get not supported");
        }
    }

    static {
        HashMap map = new HashMap();
        LogLevel logLevel = LogLevel.DEBUG;
        map.put(0, logLevel);
        LogLevel logLevel2 = LogLevel.VERBOSE;
        map.put(1, logLevel2);
        LogLevel logLevel3 = LogLevel.INFO;
        map.put(2, logLevel3);
        LogLevel logLevel4 = LogLevel.WARNING;
        map.put(3, logLevel4);
        LogLevel logLevel5 = LogLevel.ERROR;
        map.put(4, logLevel5);
        LOG_LEVEL_FROM_C4 = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put(logLevel, 0);
        map2.put(logLevel2, 1);
        map2.put(logLevel3, 2);
        map2.put(logLevel4, 3);
        map2.put(logLevel5, 4);
        LOG_LEVEL_TO_C4 = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        LogDomain logDomain = LogDomain.DATABASE;
        map3.put("", logDomain);
        LogDomain logDomain2 = LogDomain.REPLICATOR;
        map3.put(C4Constants.LogDomain.ACTOR, logDomain2);
        LogDomain logDomain3 = LogDomain.NETWORK;
        map3.put(C4Constants.LogDomain.BLIP, logDomain3);
        map3.put(C4Constants.LogDomain.BLIP_MESSAGES, logDomain3);
        map3.put(C4Constants.LogDomain.BLOB, logDomain);
        map3.put(C4Constants.LogDomain.CHANGES, logDomain);
        map3.put(C4Constants.LogDomain.DATABASE, logDomain);
        LogDomain logDomain4 = LogDomain.QUERY;
        map3.put(C4Constants.LogDomain.ENUM, logDomain4);
        map3.put(C4Constants.LogDomain.LISTENER, LogDomain.LISTENER);
        map3.put(C4Constants.LogDomain.QUERY, logDomain4);
        map3.put(C4Constants.LogDomain.SQL, logDomain);
        map3.put(C4Constants.LogDomain.SYNC, logDomain2);
        map3.put(C4Constants.LogDomain.SYNC_BUSY, logDomain2);
        map3.put(C4Constants.LogDomain.TLS, logDomain3);
        map3.put(C4Constants.LogDomain.WEB_SOCKET, logDomain3);
        map3.put(C4Constants.LogDomain.ZIP, logDomain3);
        Map<String, LogDomain> mapUnmodifiableMap = Collections.unmodifiableMap(map3);
        LOGGING_DOMAIN_FROM_C4 = mapUnmodifiableMap;
        HashSet hashSet = new HashSet();
        HashMap map4 = new HashMap();
        for (Map.Entry<String, LogDomain> entry : mapUnmodifiableMap.entrySet()) {
            LogDomain value = entry.getValue();
            Set hashSet2 = (Set) map4.get(value);
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
                map4.put(value, hashSet2);
            }
            hashSet2.add(entry.getKey());
        }
        for (Map.Entry entry2 : map4.entrySet()) {
            Set set = (Set) entry2.getValue();
            map4.put((LogDomain) entry2.getKey(), Collections.unmodifiableSet(set));
            hashSet.addAll(set);
        }
        LOGGING_DOMAIN_TO_C4 = Collections.unmodifiableMap(map4);
        KNOWN_C4_LOGGING_DOMAINS = Collections.unmodifiableSet(hashSet);
        HashMap map5 = new HashMap();
        map5.put(LogDomain.DATABASE, C4Constants.LogDomain.DATABASE);
        map5.put(LogDomain.NETWORK, C4Constants.LogDomain.WEB_SOCKET);
        map5.put(LogDomain.REPLICATOR, C4Constants.LogDomain.SYNC);
        map5.put(LogDomain.QUERY, C4Constants.LogDomain.QUERY);
        map5.put(LogDomain.LISTENER, C4Constants.LogDomain.LISTENER);
        LOGGING_DOMAIN_TO_CANONICAL_C4 = Collections.unmodifiableMap(map5);
        CALLBACK = new CallbackGuard();
        CALLBACK_INSTRUMENTATION = new AtomicReference<>(null);
    }

    public static void logCallback(String str, int i, String str2) {
        CallbackGuard callbackGuard = CALLBACK;
        callbackGuard.setInUse(true);
        Instrumentation instrumentation = CALLBACK_INSTRUMENTATION.get();
        if (instrumentation == null || instrumentation.onCallback(str, i, str2)) {
            LogSinksImpl.logFromCore(getLogLevelForC4Level(i), getLoggingDomainForC4Domain(str), str2);
        }
        callbackGuard.setInUse(false);
    }

    public static C4Log create() {
        return new C4Log(new NativeC4Log());
    }

    private static LogLevel getLogLevelForC4Level(int i) {
        LogLevel logLevel = LOG_LEVEL_FROM_C4.get(Integer.valueOf(i));
        return logLevel != null ? logLevel : LogLevel.INFO;
    }

    private static LogDomain getLoggingDomainForC4Domain(String str) {
        LogDomain logDomain = LOGGING_DOMAIN_FROM_C4.get(str);
        return logDomain != null ? logDomain : LogDomain.DATABASE;
    }

    private C4Log(NativeImpl nativeImpl) {
        this.impl = nativeImpl;
    }

    public void logToCore(LogDomain logDomain, LogLevel logLevel, String str) {
        if (CALLBACK.isInUse()) {
            LogSinksImpl.logFailure("logToCore", str, null);
            return;
        }
        Instrumentation instrumentation = CALLBACK_INSTRUMENTATION.get();
        if (instrumentation == null || instrumentation.onLogToCore(logDomain, logLevel, str)) {
            this.impl.nLog(getCanonicalC4DomainForLoggingDomain(logDomain), getC4LevelForLogLevel(logLevel), str);
        }
    }

    public void initFileLogging(String str, LogLevel logLevel, int i, long j, boolean z, String str2) {
        this.impl.nWriteToBinaryFile(str, getC4LevelForLogLevel(logLevel), i - 1, j, z, str2);
    }

    public void setFileLogLevel(LogLevel logLevel) {
        this.impl.nSetBinaryFileLevel(getC4LevelForLogLevel(logLevel));
    }

    public void setCallbackLevel(LogLevel logLevel) {
        this.impl.nSetCallbackLevel(getC4LevelForLogLevel(logLevel));
    }

    public void setLogFilter(LogLevel logLevel, LogLevel logLevel2, Set<LogDomain> set) {
        HashSet hashSet = new HashSet(KNOWN_C4_LOGGING_DOMAINS);
        Set<String> c4DomainsForLoggingDomains = getC4DomainsForLoggingDomains(set);
        if (logLevel2.compareTo(logLevel) < 0) {
            Iterator<String> it = c4DomainsForLoggingDomains.iterator();
            while (it.hasNext()) {
                setLogLevel(it.next(), logLevel2);
            }
            hashSet.removeAll(c4DomainsForLoggingDomains);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            setLogLevel((String) it2.next(), logLevel);
        }
    }

    public void setLogLevel(LogDomain logDomain, LogLevel logLevel) {
        setLogLevel(getCanonicalC4DomainForLoggingDomain(logDomain), getC4LevelForLogLevel(logLevel));
    }

    public void setCallbackInstrumentation(Instrumentation instrumentation) {
        CALLBACK_INSTRUMENTATION.set(instrumentation);
    }

    private void setLogLevel(String str, LogLevel logLevel) {
        setLogLevel(str, getC4LevelForLogLevel(logLevel));
    }

    private void setLogLevel(String str, int i) {
        if (CALLBACK.isInUse()) {
            LogSinksImpl.logFailure("setLogLevel", null, null);
        } else {
            this.impl.nSetLevel(str, i);
        }
    }

    private Set<String> getC4DomainsForLoggingDomains(Set<LogDomain> set) {
        HashSet hashSet = new HashSet();
        Iterator<LogDomain> it = set.iterator();
        while (it.hasNext()) {
            Set<String> set2 = LOGGING_DOMAIN_TO_C4.get(it.next());
            if (set2 != null) {
                hashSet.addAll(set2);
            }
        }
        return hashSet;
    }

    private String getCanonicalC4DomainForLoggingDomain(LogDomain logDomain) {
        String str = LOGGING_DOMAIN_TO_CANONICAL_C4.get(logDomain);
        return str != null ? str : C4Constants.LogDomain.DATABASE;
    }

    private int getC4LevelForLogLevel(LogLevel logLevel) {
        Integer num = LOG_LEVEL_TO_C4.get(logLevel);
        if (num != null) {
            return num.intValue();
        }
        return 2;
    }
}
