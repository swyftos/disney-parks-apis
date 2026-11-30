package com.disney.wdpro.dlog;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DefaulPrinter implements LogPrinter {
    private static final Logger LOGGER = Logger.getLogger(DefaulPrinter.class.getName());

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(String str, Object... objArr) {
        Logger logger = LOGGER;
        if (!logger.isLoggable(Level.FINEST)) {
            return 0;
        }
        logger.log(Level.FINEST, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int v(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.FINEST, formatArgs(str, objArr), th);
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int d(String str, Object... objArr) {
        Logger logger = LOGGER;
        if (!logger.isLoggable(Level.FINER)) {
            return 0;
        }
        logger.log(Level.FINER, formatArgs(str, objArr));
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
        if (!logger.isLoggable(Level.INFO)) {
            return 0;
        }
        logger.log(Level.INFO, formatArgs(str, objArr));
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
        if (!logger.isLoggable(Level.WARNING)) {
            return 0;
        }
        logger.log(Level.WARNING, formatArgs(str, objArr));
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
        if (!logger.isLoggable(Level.SEVERE)) {
            return 0;
        }
        logger.log(Level.SEVERE, formatArgs(str, objArr));
        return 0;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isDebugEnabled() {
        return LOGGER.isLoggable(Level.FINER);
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isVerboseEnabled() {
        return LOGGER.isLoggable(Level.FINEST);
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int getLoggingLevel() {
        throw new UnsupportedOperationException("getLoggingLevel is not supported in this implementation.");
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public void setLoggingLevel(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public String logLevelToString(int i) {
        throw new UnsupportedOperationException("logLevelToString is not supported in this implementation.");
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int stringToLogLevel(String str) {
        throw new UnsupportedOperationException("stringToLogLevel is not supported in this implementation.");
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public Map<Integer, String> getAvailableLoggingLevels() {
        throw new UnsupportedOperationException("getAvailableLoggingLevels is not supported in this implementation.");
    }

    private String formatArgs(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }
}
