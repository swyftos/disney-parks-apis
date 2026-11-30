package com.couchbase.lite.internal.exec;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class Cleaner {
    private final CleanerImpl impl;

    @FunctionalInterface
    public interface Cleanable {
        void clean(boolean z);
    }

    public static final class Stats {
        public final List<Long> alive;
        public final int maxSize;
        public final int minSize;
        public final long timeIn;

        public Stats(long j, int i, int i2, List<Long> list) {
            this.timeIn = j;
            this.minSize = i;
            this.maxSize = i2;
            this.alive = list;
        }

        public String toString() {
            return "CleanerStats{" + this.timeIn + ", " + this.minSize + ", " + this.maxSize + ", " + this.alive + "}";
        }
    }

    public Cleaner(String str) {
        this(str, 2000);
    }

    public Stats getStats() {
        return this.impl.getStats();
    }

    boolean isStopped() {
        return this.impl.isStopped();
    }

    public Cleanable register(Object obj, Cleanable cleanable) {
        return this.impl.register(obj, cleanable);
    }

    void stop() {
        this.impl.stopCleaner();
    }

    Cleaner(String str, int i) {
        final CleanerImpl cleanerImpl = new CleanerImpl(str + "-clean", i);
        cleanerImpl.register(this, new Cleanable() { // from class: com.couchbase.lite.internal.exec.b
            @Override // com.couchbase.lite.internal.exec.Cleaner.Cleanable
            public final void clean(boolean z) {
                cleanerImpl.stopCleaner();
            }
        });
        this.impl = cleanerImpl;
    }
}
