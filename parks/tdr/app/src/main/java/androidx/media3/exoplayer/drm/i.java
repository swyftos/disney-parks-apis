package androidx.media3.exoplayer.drm;

import K0.r;
import S0.u1;
import android.os.Looper;

/* JADX INFO: compiled from: DrmSessionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f10663a = new a();

    void b(Looper looper, u1 u1Var);

    int c(r rVar);

    default b d(h.a aVar, r rVar) {
        return b.f10664a;
    }

    DrmSession e(h.a aVar, r rVar);

    /* JADX INFO: compiled from: DrmSessionManager.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10664a = new b() { // from class: U0.j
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
        public int c(r rVar) {
            return rVar.f1912r != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.i
        public DrmSession e(h.a aVar, r rVar) {
            if (rVar.f1912r == null) {
                return null;
            }
            return new l(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // androidx.media3.exoplayer.drm.i
        public void b(Looper looper, u1 u1Var) {
        }
    }
}
