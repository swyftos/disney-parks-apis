package androidx.work;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public abstract class Logger {
    private static final int MAX_PREFIXED_TAG_LENGTH = 20;
    private static final Object sLock = new Object();
    private static volatile Logger sLogger;

    public abstract void debug(String tag, String message);

    public abstract void debug(String tag, String message, Throwable throwable);

    public abstract void error(String tag, String message);

    public abstract void error(String tag, String message, Throwable throwable);

    public abstract void info(String tag, String message);

    public abstract void info(String tag, String message, Throwable throwable);

    public abstract void verbose(String tag, String message);

    public abstract void warning(String tag, String message);

    public abstract void warning(String tag, String message, Throwable throwable);

    public static void setLogger(Logger logger) {
        synchronized (sLock) {
            sLogger = logger;
        }
    }

    public static String tagWithPrefix(String tag) {
        int length = tag.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i = MAX_PREFIXED_TAG_LENGTH;
        if (length >= i) {
            sb.append(tag.substring(0, i));
        } else {
            sb.append(tag);
        }
        return sb.toString();
    }

    public static Logger get() {
        Logger logger;
        synchronized (sLock) {
            try {
                if (sLogger == null) {
                    sLogger = new LogcatLogger(3);
                }
                logger = sLogger;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logger;
    }

    public Logger(int loggingLevel) {
    }

    public static class LogcatLogger extends Logger {
        private final int mLoggingLevel;

        @Override // androidx.work.Logger
        public void debug(String tag, String message) {
        }

        @Override // androidx.work.Logger
        public void debug(String tag, String message, Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void error(String tag, String message) {
        }

        @Override // androidx.work.Logger
        public void error(String tag, String message, Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void info(String tag, String message) {
        }

        @Override // androidx.work.Logger
        public void info(String tag, String message, Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void verbose(String tag, String message) {
        }

        @Override // androidx.work.Logger
        public void warning(String tag, String message) {
        }

        @Override // androidx.work.Logger
        public void warning(String tag, String message, Throwable throwable) {
        }

        public LogcatLogger(int loggingLevel) {
            super(loggingLevel);
            this.mLoggingLevel = loggingLevel;
        }
    }
}
