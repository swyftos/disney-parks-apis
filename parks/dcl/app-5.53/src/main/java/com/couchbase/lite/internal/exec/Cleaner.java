package com.couchbase.lite.internal.exec;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    Cleaner(String str, int i) {
        final CleanerImpl cleanerImpl = new CleanerImpl(str + "-clean", i);
        cleanerImpl.register(this, new Cleanable() { // from class: com.couchbase.lite.internal.exec.Cleaner$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.exec.Cleaner.Cleanable
            public final void clean(boolean z) {
                cleanerImpl.stopCleaner();
            }
        });
        this.impl = cleanerImpl;
    }

    public Cleanable register(Object obj, Cleanable cleanable) {
        return this.impl.register(obj, cleanable);
    }

    public Stats getStats() {
        return this.impl.getStats();
    }

    void stop() {
        this.impl.stopCleaner();
    }

    boolean isStopped() {
        return this.impl.isStopped();
    }
}
