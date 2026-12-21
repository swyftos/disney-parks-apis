package com.disney.wdpro.dlog;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DefaulPrinter implements LogPrinter {
    private static final Logger LOGGER = Logger.getLogger(DefaulPrinter.class.getName());

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.FINEST;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int d(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.FINER;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int d(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.FINER, formatArgs(str, objArr), th);
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int i(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.INFO, formatArgs(str, objArr), th);
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int i(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.INFO;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int w(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.WARNING, formatArgs(str, objArr), th);
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int w(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.WARNING;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int e(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.SEVERE, formatArgs(str, objArr), th);
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int e(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.SEVERE;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public void setLoggingLevel(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }

    private String formatArgs(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }
}
