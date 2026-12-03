package androidx.media3.exoplayer.source;

import N0.C0574a;
import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface s {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f11318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0119a> f11319c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.source.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        private static final class C0119a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f11320a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public s f11321b;

            public C0119a(Handler handler, s sVar) {
                this.f11320a = handler;
                this.f11321b = sVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void f(Handler handler, s sVar) {
            C0574a.e(handler);
            C0574a.e(sVar);
            this.f11319c.add(new C0119a(handler, sVar));
        }

        public void g(int i5, K0.r rVar, int i6, Object obj, long j5) {
            h(new Y0.j(1, i5, rVar, i6, obj, N0.G.h1(j5), -9223372036854775807L));
        }

        public void h(final Y0.j jVar) {
            for (C0119a c0119a : this.f11319c) {
                final s sVar = c0119a.f11321b;
                N0.G.R0(c0119a.f11320a, new Runnable() { // from class: Y0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f5283a;
                        sVar.k0(aVar.f11317a, aVar.f11318b, jVar);
                    }
                });
            }
        }

        public void i(Y0.i iVar, int i5, int i6, K0.r rVar, int i7, Object obj, long j5, long j6) {
            j(iVar, new Y0.j(i5, i6, rVar, i7, obj, N0.G.h1(j5), N0.G.h1(j6)));
        }

        public void j(final Y0.i iVar, final Y0.j jVar) {
            for (C0119a c0119a : this.f11319c) {
                final s sVar = c0119a.f11321b;
                N0.G.R0(c0119a.f11320a, new Runnable() { // from class: Y0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f5300a;
                        sVar.G(aVar.f11317a, aVar.f11318b, iVar, jVar);
                    }
                });
            }
        }

        public void k(Y0.i iVar, int i5, int i6, K0.r rVar, int i7, Object obj, long j5, long j6) {
            l(iVar, new Y0.j(i5, i6, rVar, i7, obj, N0.G.h1(j5), N0.G.h1(j6)));
        }

        public void l(final Y0.i iVar, final Y0.j jVar) {
            for (C0119a c0119a : this.f11319c) {
                final s sVar = c0119a.f11321b;
                N0.G.R0(c0119a.f11320a, new Runnable() { // from class: Y0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f5290a;
                        sVar.B(aVar.f11317a, aVar.f11318b, iVar, jVar);
                    }
                });
            }
        }

        public void m(Y0.i iVar, int i5, int i6, K0.r rVar, int i7, Object obj, long j5, long j6, IOException iOException, boolean z4) {
            n(iVar, new Y0.j(i5, i6, rVar, i7, obj, N0.G.h1(j5), N0.G.h1(j6)), iOException, z4);
        }

        public void n(final Y0.i iVar, final Y0.j jVar, final IOException iOException, final boolean z4) {
            for (C0119a c0119a : this.f11319c) {
                final s sVar = c0119a.f11321b;
                N0.G.R0(c0119a.f11320a, new Runnable() { // from class: Y0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f5294a;
                        sVar.N(aVar.f11317a, aVar.f11318b, iVar, jVar, iOException, z4);
                    }
                });
            }
        }

        public void o(Y0.i iVar, int i5, int i6, K0.r rVar, int i7, Object obj, long j5, long j6) {
            p(iVar, new Y0.j(i5, i6, rVar, i7, obj, N0.G.h1(j5), N0.G.h1(j6)));
        }

        public void p(final Y0.i iVar, final Y0.j jVar) {
            for (C0119a c0119a : this.f11319c) {
                final s sVar = c0119a.f11321b;
                N0.G.R0(c0119a.f11320a, new Runnable() { // from class: Y0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f5286a;
                        sVar.m0(aVar.f11317a, aVar.f11318b, iVar, jVar);
                    }
                });
            }
        }

        public void q(s sVar) {
            for (C0119a c0119a : this.f11319c) {
                if (c0119a.f11321b == sVar) {
                    this.f11319c.remove(c0119a);
                }
            }
        }

        public a r(int i5, r.b bVar) {
            return new a(this.f11319c, i5, bVar);
        }

        private a(CopyOnWriteArrayList<C0119a> copyOnWriteArrayList, int i5, r.b bVar) {
            this.f11319c = copyOnWriteArrayList;
            this.f11317a = i5;
            this.f11318b = bVar;
        }
    }

    default void k0(int i5, r.b bVar, Y0.j jVar) {
    }

    default void B(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
    }

    default void G(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
    }

    default void m0(int i5, r.b bVar, Y0.i iVar, Y0.j jVar) {
    }

    default void N(int i5, r.b bVar, Y0.i iVar, Y0.j jVar, IOException iOException, boolean z4) {
    }
}
