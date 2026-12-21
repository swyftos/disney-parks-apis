package androidx.media3.exoplayer.source;

import M0.C1466a;
import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface s {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f20670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0235a> f20671c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.source.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        private static final class C0235a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f20672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public s f20673b;

            public C0235a(Handler handler, s sVar) {
                this.f20672a = handler;
                this.f20673b = sVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void f(Handler handler, s sVar) {
            C1466a.e(handler);
            C1466a.e(sVar);
            this.f20671c.add(new C0235a(handler, sVar));
        }

        public void g(int i10, J0.r rVar, int i11, Object obj, long j10) {
            h(new X0.j(1, i10, rVar, i11, obj, M0.G.h1(j10), -9223372036854775807L));
        }

        public void h(final X0.j jVar) {
            for (C0235a c0235a : this.f20671c) {
                final s sVar = c0235a.f20673b;
                M0.G.R0(c0235a.f20672a, new Runnable() { // from class: X0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f13040a;
                        sVar.N(aVar.f20669a, aVar.f20670b, jVar);
                    }
                });
            }
        }

        public void i(X0.i iVar, int i10, int i11, J0.r rVar, int i12, Object obj, long j10, long j11) {
            j(iVar, new X0.j(i10, i11, rVar, i12, obj, M0.G.h1(j10), M0.G.h1(j11)));
        }

        public void j(final X0.i iVar, final X0.j jVar) {
            for (C0235a c0235a : this.f20671c) {
                final s sVar = c0235a.f20673b;
                M0.G.R0(c0235a.f20672a, new Runnable() { // from class: X0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f13057a;
                        sVar.H(aVar.f20669a, aVar.f20670b, iVar, jVar);
                    }
                });
            }
        }

        public void k(X0.i iVar, int i10, int i11, J0.r rVar, int i12, Object obj, long j10, long j11) {
            l(iVar, new X0.j(i10, i11, rVar, i12, obj, M0.G.h1(j10), M0.G.h1(j11)));
        }

        public void l(final X0.i iVar, final X0.j jVar) {
            for (C0235a c0235a : this.f20671c) {
                final s sVar = c0235a.f20673b;
                M0.G.R0(c0235a.f20672a, new Runnable() { // from class: X0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f13047a;
                        sVar.j0(aVar.f20669a, aVar.f20670b, iVar, jVar);
                    }
                });
            }
        }

        public void m(X0.i iVar, int i10, int i11, J0.r rVar, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            n(iVar, new X0.j(i10, i11, rVar, i12, obj, M0.G.h1(j10), M0.G.h1(j11)), iOException, z10);
        }

        public void n(final X0.i iVar, final X0.j jVar, final IOException iOException, final boolean z10) {
            for (C0235a c0235a : this.f20671c) {
                final s sVar = c0235a.f20673b;
                M0.G.R0(c0235a.f20672a, new Runnable() { // from class: X0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f13051a;
                        sVar.C(aVar.f20669a, aVar.f20670b, iVar, jVar, iOException, z10);
                    }
                });
            }
        }

        public void o(X0.i iVar, int i10, int i11, J0.r rVar, int i12, Object obj, long j10, long j11) {
            p(iVar, new X0.j(i10, i11, rVar, i12, obj, M0.G.h1(j10), M0.G.h1(j11)));
        }

        public void p(final X0.i iVar, final X0.j jVar) {
            for (C0235a c0235a : this.f20671c) {
                final s sVar = c0235a.f20673b;
                M0.G.R0(c0235a.f20672a, new Runnable() { // from class: X0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.source.s.a aVar = this.f13043a;
                        sVar.A(aVar.f20669a, aVar.f20670b, iVar, jVar);
                    }
                });
            }
        }

        public void q(s sVar) {
            for (C0235a c0235a : this.f20671c) {
                if (c0235a.f20673b == sVar) {
                    this.f20671c.remove(c0235a);
                }
            }
        }

        public a r(int i10, r.b bVar) {
            return new a(this.f20671c, i10, bVar);
        }

        private a(CopyOnWriteArrayList<C0235a> copyOnWriteArrayList, int i10, r.b bVar) {
            this.f20671c = copyOnWriteArrayList;
            this.f20669a = i10;
            this.f20670b = bVar;
        }
    }

    default void N(int i10, r.b bVar, X0.j jVar) {
    }

    default void A(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
    }

    default void H(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
    }

    default void j0(int i10, r.b bVar, X0.i iVar, X0.j jVar) {
    }

    default void C(int i10, r.b bVar, X0.i iVar, X0.j jVar, IOException iOException, boolean z10) {
    }
}
