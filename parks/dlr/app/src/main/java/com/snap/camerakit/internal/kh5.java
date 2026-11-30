package com.snap.camerakit.internal;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kh5 {
    public static final Logger c = Logger.getLogger(iq3.class.getName());
    public final Object a;
    public final w61 b;

    public kh5(w61 w61Var, long j, String str) {
        Object obj = new Object();
        this.a = obj;
        gt0.a(str, "description");
        this.b = w61Var;
        String strConcat = str.concat(" created");
        z06 z06Var = z06.CT_INFO;
        gt0.a(strConcat, "description");
        gt0.a(z06Var, "severity");
        int i = m75.a[((z06) gt0.a(z06Var, "severity")).ordinal()];
        Level level = i != 1 ? i != 2 ? Level.FINEST : Level.FINER : Level.FINE;
        synchronized (obj) {
        }
        a(w61Var, level, strConcat);
    }

    public static void a(w61 w61Var, Level level, String str) {
        Logger logger = c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + w61Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }
}
