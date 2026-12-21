package androidx.media3.exoplayer.drm;

import J0.r;
import R0.u1;
import android.os.Looper;

/* JADX INFO: compiled from: DrmSessionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f20015a = new a();

    int b(r rVar);

    default b c(h.a aVar, r rVar) {
        return b.f20016a;
    }

    void d(Looper looper, u1 u1Var);

    DrmSession e(h.a aVar, r rVar);

    /* JADX INFO: compiled from: DrmSessionManager.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20016a = new b() { // from class: T0.j
            @Override // androidx.media3.exoplayer.drm.i.b
            public final void a() {
                androidx.media3.exoplayer.drm.i.b.b();
            }
        };

        void a();

        static /* synthetic */ void b() {
        }
    }

    default void a() {
    }

    default void t() {
    }

    /* JADX INFO: compiled from: DrmSessionManager.java */
    class a implements i {
        a() {
        }

        @Override // androidx.media3.exoplayer.drm.i
        public int b(r rVar) {
            return rVar.f3467r != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.i
        public DrmSession e(h.a aVar, r rVar) {
            if (rVar.f3467r == null) {
                return null;
            }
            return new l(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // androidx.media3.exoplayer.drm.i
        public void d(Looper looper, u1 u1Var) {
        }
    }
}
