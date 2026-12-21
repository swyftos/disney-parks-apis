package R0;

import J0.C0893l;
import M0.C1466a;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: R0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC1693b {

    /* JADX INFO: renamed from: R0.b$a */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J0.E f10313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f10315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f10316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final J0.E f10317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f10318g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f10319h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f10320i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f10321j;

        public a(long j10, J0.E e10, int i10, androidx.media3.exoplayer.source.r.b bVar, long j11, J0.E e11, int i11, androidx.media3.exoplayer.source.r.b bVar2, long j12, long j13) {
            this.f10312a = j10;
            this.f10313b = e10;
            this.f10314c = i10;
            this.f10315d = bVar;
            this.f10316e = j11;
            this.f10317f = e11;
            this.f10318g = i11;
            this.f10319h = bVar2;
            this.f10320i = j12;
            this.f10321j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f10312a == aVar.f10312a && this.f10314c == aVar.f10314c && this.f10316e == aVar.f10316e && this.f10318g == aVar.f10318g && this.f10320i == aVar.f10320i && this.f10321j == aVar.f10321j && p254t5.k.a(this.f10313b, aVar.f10313b) && p254t5.k.a(this.f10315d, aVar.f10315d) && p254t5.k.a(this.f10317f, aVar.f10317f) && p254t5.k.a(this.f10319h, aVar.f10319h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return p254t5.k.b(Long.valueOf(this.f10312a), this.f10313b, Integer.valueOf(this.f10314c), this.f10315d, Long.valueOf(this.f10316e), this.f10317f, Integer.valueOf(this.f10318g), this.f10319h, Long.valueOf(this.f10320i), Long.valueOf(this.f10321j));
        }
    }

    /* JADX INFO: renamed from: R0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class C0108b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J0.q f10322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f10323b;

        public C0108b(J0.q qVar, SparseArray<a> sparseArray) {
            this.f10322a = qVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(qVar.d());
            for (int i10 = 0; i10 < qVar.d(); i10++) {
                int iC = qVar.c(i10);
                sparseArray2.append(iC, (a) C1466a.e(sparseArray.get(iC)));
            }
            this.f10323b = sparseArray2;
        }

        public boolean a(int i10) {
            return this.f10322a.a(i10);
        }

        public int b(int i10) {
            return this.f10322a.c(i10);
        }

        public a c(int i10) {
            return (a) C1466a.e(this.f10323b.get(i10));
        }

        public int d() {
            return this.f10322a.d();
        }
    }

    default void L(a aVar) {
    }

    default void V(a aVar) {
    }

    default void d(a aVar) {
    }

    @Deprecated
    default void o0(a aVar) {
    }

    @Deprecated
    default void p0(a aVar) {
    }

    default void s(a aVar) {
    }

    default void x(a aVar) {
    }

    @Deprecated
    default void A(a aVar, int i10) {
    }

    default void B(a aVar, Q0.b bVar) {
    }

    default void E(a aVar, J0.w wVar) {
    }

    default void F(a aVar, boolean z10) {
    }

    @Deprecated
    default void G(a aVar, List<L0.a> list) {
    }

    default void I(a aVar, boolean z10) {
    }

    default void J(J0.A a10, C0108b c0108b) {
    }

    default void M(a aVar, AudioSink.a aVar2) {
    }

    default void O(a aVar, L0.b bVar) {
    }

    default void R(a aVar, J0.x xVar) {
    }

    default void S(a aVar, int i10) {
    }

    default void T(a aVar, String str) {
    }

    default void W(a aVar, Exception exc) {
    }

    default void X(a aVar, int i10) {
    }

    default void Y(a aVar, int i10) {
    }

    default void a0(a aVar, J0.L l10) {
    }

    default void b(a aVar, Exception exc) {
    }

    default void c(a aVar, boolean z10) {
    }

    default void e(a aVar, J0.I i10) {
    }

    default void e0(a aVar, int i10) {
    }

    default void f0(a aVar, int i10) {
    }

    default void g(a aVar, X0.j jVar) {
    }

    default void g0(a aVar, AudioSink.a aVar2) {
    }

    default void h(a aVar, Q0.b bVar) {
    }

    default void h0(a aVar, Exception exc) {
    }

    default void i0(a aVar, String str) {
    }

    default void j(a aVar, Q0.b bVar) {
    }

    default void m0(a aVar, PlaybackException playbackException) {
    }

    default void n(a aVar, long j10) {
    }

    default void n0(a aVar, J0.z zVar) {
    }

    default void o(a aVar, Exception exc) {
    }

    default void p(a aVar, Q0.b bVar) {
    }

    default void q(a aVar, PlaybackException playbackException) {
    }

    @Deprecated
    default void r0(a aVar, boolean z10) {
    }

    default void s0(a aVar, boolean z10) {
    }

    default void u(a aVar, C0893l c0893l) {
    }

    default void y(a aVar, J0.A.b bVar) {
    }

    default void z(a aVar, J0.H h10) {
    }

    default void D(a aVar, X0.i iVar, X0.j jVar) {
    }

    @Deprecated
    default void H(a aVar, boolean z10, int i10) {
    }

    default void K(a aVar, J0.u uVar, int i10) {
    }

    default void N(a aVar, X0.i iVar, X0.j jVar) {
    }

    @Deprecated
    default void Q(a aVar, String str, long j10) {
    }

    @Deprecated
    default void U(a aVar, String str, long j10) {
    }

    default void a(a aVar, J0.r rVar, Q0.c cVar) {
    }

    default void f(a aVar, Object obj, long j10) {
    }

    default void i(a aVar, J0.r rVar, Q0.c cVar) {
    }

    default void j0(a aVar, int i10, long j10) {
    }

    default void k(a aVar, int i10, boolean z10) {
    }

    default void k0(a aVar, boolean z10, int i10) {
    }

    default void l0(a aVar, X0.i iVar, X0.j jVar) {
    }

    default void q0(a aVar, long j10, int i10) {
    }

    default void v(a aVar, int i10, int i11) {
    }

    default void C(a aVar, J0.A.e eVar, J0.A.e eVar2, int i10) {
    }

    default void P(a aVar, String str, long j10, long j11) {
    }

    default void b0(a aVar, int i10, long j10, long j11) {
    }

    default void c0(a aVar, int i10, long j10, long j11) {
    }

    default void r(a aVar, String str, long j10, long j11) {
    }

    default void t(a aVar, X0.i iVar, X0.j jVar, IOException iOException, boolean z10) {
    }

    @Deprecated
    default void w(a aVar, int i10, int i11, int i12, float f10) {
    }
}
