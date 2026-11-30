package com.bumptech.glide.request;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface e {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        a(boolean z) {
            this.isComplete = z;
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean b();

    void c(d dVar);

    boolean d(d dVar);

    boolean e(d dVar);

    e getRoot();

    void h(d dVar);

    boolean j(d dVar);
}
