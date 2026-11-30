package com.twilio.voice;

/* JADX INFO: loaded from: classes6.dex */
class ThreadUtils {
    ThreadUtils() {
    }

    public static class ThreadChecker {
        private final long threadId;

        public void checkIsOnValidThread() {
        }

        public ThreadChecker(Thread thread) {
            this.threadId = thread.getId();
        }
    }
}
