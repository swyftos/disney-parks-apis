package jr;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements g {
    private static final Logger LOGGER = Logger.getLogger(f.class.getName());

    private String i(String str, Object... objArr) {
        return (objArr == null || objArr.length != 0) ? String.format(str, objArr) : str;
    }

    @Override // jr.g
    public String a(int i) {
        throw new UnsupportedOperationException("logLevelToString is not supported in this implementation.");
    }

    @Override // jr.g
    public int b(String str) {
        throw new UnsupportedOperationException("stringToLogLevel is not supported in this implementation.");
    }

    @Override // jr.g
    public int c(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.FINER;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, i(str, objArr));
        return 0;
    }

    @Override // jr.g
    public int d(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.SEVERE;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, i(str, objArr));
        return 0;
    }

    @Override // jr.g
    public void e(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }

    @Override // jr.g
    public int g(String str, Object... objArr) {
        Logger logger = LOGGER;
        Level level = Level.WARNING;
        if (!logger.isLoggable(level)) {
            return 0;
        }
        logger.log(level, i(str, objArr));
        return 0;
    }
}
