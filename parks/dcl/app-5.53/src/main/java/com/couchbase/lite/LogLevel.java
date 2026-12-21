package com.couchbase.lite;

import java.util.EnumMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.couchbase.lite.LogLevel, still in use, count: 1, list:
  (r0v0 com.couchbase.lite.LogLevel) from 0x004d: INVOKE (r6v3 java.util.EnumMap<com.couchbase.lite.LogLevel, java.lang.String>), (r0v0 com.couchbase.lite.LogLevel), ("D") VIRTUAL call: java.util.EnumMap.put(java.lang.Enum, java.lang.Object):java.lang.Object A[MD:(K extends java.lang.Enum<K>, V):V (c)] (LINE:62)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LogLevel {
    DEBUG,
    VERBOSE,
    INFO,
    WARNING,
    ERROR,
    NONE;

    private static final EnumMap<LogLevel, String> LEVELS;

    private LogLevel() {
        super(str, i);
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    static {
        EnumMap<LogLevel, String> enumMap = new EnumMap<>(LogLevel.class);
        LEVELS = enumMap;
        enumMap.put(new LogLevel(), "D");
        enumMap.put(new LogLevel(), "V");
        enumMap.put(new LogLevel(), "I");
        enumMap.put(new LogLevel(), "W");
        enumMap.put(new LogLevel(), "E");
        enumMap.put(new LogLevel(), "");
    }

    @Override // java.lang.Enum
    public String toString() {
        String str = LEVELS.get(this);
        if (str != null) {
            return str;
        }
        com.couchbase.lite.internal.logging.Log.d(LogDomain.DATABASE, "Unrecognized log level: %s", this);
        return "?";
    }
}
