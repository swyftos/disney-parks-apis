package androidx.media3.exoplayer.drm;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19992a;

        public DrmSessionException(Throwable th, int i10) {
            super(th);
            this.f19992a = i10;
        }
    }

    static void c(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.f(null);
        }
        if (drmSession != null) {
            drmSession.h(null);
        }
    }

    UUID a();

    default boolean b() {
        return false;
    }

    DrmSessionException d();

    P0.b e();

    void f(h.a aVar);

    Map<String, String> g();

    int getState();

    void h(h.a aVar);

    boolean i(String str);
}
