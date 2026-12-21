package androidx.media3.exoplayer.drm;

import M0.C1466a;
import M0.G;
import android.os.Handler;
import androidx.media3.exoplayer.source.r;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: DrmSessionEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface h {

    /* JADX INFO: compiled from: DrmSessionEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f20011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0233a> f20012c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrmSessionEventListener.java */
        private static final class C0233a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f20013a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h f20014b;

            public C0233a(Handler handler, h hVar) {
                this.f20013a = handler;
                this.f20014b = hVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void c(a aVar, h hVar, int i10) {
            hVar.K(aVar.f20010a, aVar.f20011b);
            hVar.I(aVar.f20010a, aVar.f20011b, i10);
        }

        public void g(Handler handler, h hVar) {
            C1466a.e(handler);
            C1466a.e(hVar);
            this.f20012c.add(new C0233a(handler, hVar));
        }

        public void h() {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f11253a;
                        hVar.G(aVar.f20010a, aVar.f20011b);
                    }
                });
            }
        }

        public void i() {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f11249a;
                        hVar.L(aVar.f20010a, aVar.f20011b);
                    }
                });
            }
        }

        public void j() {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f11251a;
                        hVar.O(aVar.f20010a, aVar.f20011b);
                    }
                });
            }
        }

        public void k(final int i10) {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a.c(this.f11244a, hVar, i10);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f11241a;
                        hVar.M(aVar.f20010a, aVar.f20011b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0233a c0233a : this.f20012c) {
                final h hVar = c0233a.f20014b;
                G.R0(c0233a.f20013a, new Runnable() { // from class: T0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.drm.h.a aVar = this.f11247a;
                        hVar.n0(aVar.f20010a, aVar.f20011b);
                    }
                });
            }
        }

        public void n(h hVar) {
            for (C0233a c0233a : this.f20012c) {
                if (c0233a.f20014b == hVar) {
                    this.f20012c.remove(c0233a);
                }
            }
        }

        public a o(int i10, r.b bVar) {
            return new a(this.f20012c, i10, bVar);
        }

        private a(CopyOnWriteArrayList<C0233a> copyOnWriteArrayList, int i10, r.b bVar) {
            this.f20012c = copyOnWriteArrayList;
            this.f20010a = i10;
            this.f20011b = bVar;
        }
    }

    default void G(int i10, r.b bVar) {
    }

    @Deprecated
    default void K(int i10, r.b bVar) {
    }

    default void L(int i10, r.b bVar) {
    }

    default void O(int i10, r.b bVar) {
    }

    default void n0(int i10, r.b bVar) {
    }

    default void I(int i10, r.b bVar, int i11) {
    }

    default void M(int i10, r.b bVar, Exception exc) {
    }
}
