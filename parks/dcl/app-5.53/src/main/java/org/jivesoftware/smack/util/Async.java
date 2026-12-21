package org.jivesoftware.smack.util;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Async {
    public static Thread go(Runnable runnable) {
        Thread threadDaemonThreadFrom = daemonThreadFrom(runnable);
        threadDaemonThreadFrom.start();
        return threadDaemonThreadFrom;
    }

    public static Thread go(Runnable runnable, String str) {
        Thread threadDaemonThreadFrom = daemonThreadFrom(runnable);
        threadDaemonThreadFrom.setName(str);
        threadDaemonThreadFrom.start();
        return threadDaemonThreadFrom;
    }

    public static Thread daemonThreadFrom(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        return thread;
    }

    public static abstract class ThrowingRunnable implements Runnable {
        public static final Logger LOGGER = Logger.getLogger(ThrowingRunnable.class.getName());

        public abstract void runOrThrow() throws Exception;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                runOrThrow();
            } catch (Exception e) {
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                LOGGER.log(Level.WARNING, "Caught Exception", (Throwable) e);
            }
        }
    }
}
