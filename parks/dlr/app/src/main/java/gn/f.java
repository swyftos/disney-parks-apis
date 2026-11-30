package gn;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f implements g {
    private static final Logger LOGGER = Logger.getLogger(f.class.getName());

    private String l(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    @Override // gn.g
    public boolean a() {
        return LOGGER.isLoggable(Level.FINER);
    }

    @Override // gn.g
    public String b(int i) {
        throw new UnsupportedOperationException("logLevelToString is not supported in this implementation.");
    }

    @Override // gn.g
    public boolean c() {
        return LOGGER.isLoggable(Level.FINEST);
    }

    @Override // gn.g
    public int d(String str) {
        throw new UnsupportedOperationException("stringToLogLevel is not supported in this implementation.");
    }

    @Override // gn.g
    public int e(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.FINER;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, l(str, objArr));
        return 0;
    }

    @Override // gn.g
    public int f(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.SEVERE;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, l(str, objArr));
        return 0;
    }

    @Override // gn.g
    public void g(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }

    @Override // gn.g
    public int h(Throwable th, String str, Object... objArr) {
        LOGGER.log(Level.FINER, l(str, objArr), th);
        return 0;
    }

    @Override // gn.g
    public int j(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.WARNING;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, l(str, objArr));
        return 0;
    }
}
