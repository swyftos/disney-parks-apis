package yn;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes36.dex */
public final class f implements g {
    private static final Logger LOGGER = Logger.getLogger(f.class.getName());

    private String k(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    @Override // yn.g
    public String a(int i) {
        throw new UnsupportedOperationException("logLevelToString is not supported in this implementation.");
    }

    @Override // yn.g
    public boolean b() {
        return LOGGER.isLoggable(Level.FINEST);
    }

    @Override // yn.g
    public int c(String str) {
        throw new UnsupportedOperationException("stringToLogLevel is not supported in this implementation.");
    }

    @Override // yn.g
    public int d(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.FINER;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, k(str, objArr));
        return 0;
    }

    @Override // yn.g
    public int e(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.SEVERE;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, k(str, objArr));
        return 0;
    }

    @Override // yn.g
    public void f(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }

    @Override // yn.g
    public int g(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.FINER, k(str, objArr), th);
        return 0;
    }

    @Override // yn.g
    public int i(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.WARNING;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, k(str, objArr));
        return 0;
    }

    @Override // yn.g
    public boolean isDebugEnabled() {
        return LOGGER.isLoggable(Level.FINER);
    }
}
