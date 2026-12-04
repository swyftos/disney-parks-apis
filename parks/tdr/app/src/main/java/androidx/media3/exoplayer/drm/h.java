package androidx.media3.exoplayer.drm;

import N0.C0574a;
import N0.G;
import android.os.Handler;
import androidx.media3.exoplayer.source.r;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: DrmSessionEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface h {

    /* JADX INFO: compiled from: DrmSessionEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f10659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0117a> f10660c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrmSessionEventListener.java */
        private static final class C0117a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f10661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h f10662b;

            public C0117a(Handler handler, h hVar) {
                this.f10661a = handler;
                this.f10662b = hVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void c(a aVar, h hVar, int i5) {
            hVar.J(aVar.f10658a, aVar.f10659b);
            hVar.I(aVar.f10658a, aVar.f10659b, i5);
        }

        public void g(Handler handler, h hVar) {
            C0574a.e(handler);
            C0574a.e(hVar);
            this.f10660c.add(new C0117a(handler, hVar));
        }

        public void h() {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f4459a;
                        hVar.H(aVar.f10658a, aVar.f10659b);
                    }
                });
            }
        }

        public void i() {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f4455a;
                        hVar.K(aVar.f10658a, aVar.f10659b);
                    }
                });
            }
        }

        public void j() {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f4457a;
                        hVar.M(aVar.f10658a, aVar.f10659b);
                    }
                });
            }
        }

        public void k(final int i5) {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a.c(this.f4450a, hVar, i5);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f4447a;
                        hVar.L(aVar.f10658a, aVar.f10659b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0117a c0117a : this.f10660c) {
                final h hVar = c0117a.f10662b;
                G.R0(c0117a.f10661a, new Runnable() { // from class: U0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f4453a;
                        hVar.j0(aVar.f10658a, aVar.f10659b);
                    }
                });
            }
        }

        public void n(h hVar) {
            for (C0117a c0117a : this.f10660c) {
                if (c0117a.f10662b == hVar) {
                    this.f10660c.remove(c0117a);
                }
            }
        }

        public a o(int i5, r.b bVar) {
            return new a(this.f10660c, i5, bVar);
        }

        private a(CopyOnWriteArrayList<C0117a> copyOnWriteArrayList, int i5, r.b bVar) {
            this.f10660c = copyOnWriteArrayList;
            this.f10658a = i5;
            this.f10659b = bVar;
        }
    }

    default void H(int i5, r.b bVar) {
    }

    @Deprecated
    default void J(int i5, r.b bVar) {
    }

    default void K(int i5, r.b bVar) {
    }

    default void M(int i5, r.b bVar) {
    }

    default void j0(int i5, r.b bVar) {
    }

    default void I(int i5, r.b bVar, int i6) {
    }

    default void L(int i5, r.b bVar, Exception exc) {
    }
}
