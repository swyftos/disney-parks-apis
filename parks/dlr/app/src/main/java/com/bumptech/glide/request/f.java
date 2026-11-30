package com.bumptech.glide.request;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface f {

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

    void c(e eVar);

    boolean d(e eVar);

    boolean e(e eVar);

    f getRoot();

    void h(e eVar);

    boolean j(e eVar);
}
