package S0;

import K0.C0405l;
import N0.C0574a;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: S0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC0592b {

    /* JADX INFO: renamed from: S0.b$a */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K0.E f4007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f4009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f4010e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K0.E f4011f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4012g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f4013h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f4014i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f4015j;

        public a(long j5, K0.E e5, int i5, androidx.media3.exoplayer.source.r.b bVar, long j6, K0.E e6, int i6, androidx.media3.exoplayer.source.r.b bVar2, long j7, long j8) {
            this.f4006a = j5;
            this.f4007b = e5;
            this.f4008c = i5;
            this.f4009d = bVar;
            this.f4010e = j6;
            this.f4011f = e6;
            this.f4012g = i6;
            this.f4013h = bVar2;
            this.f4014i = j7;
            this.f4015j = j8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f4006a == aVar.f4006a && this.f4008c == aVar.f4008c && this.f4010e == aVar.f4010e && this.f4012g == aVar.f4012g && this.f4014i == aVar.f4014i && this.f4015j == aVar.f4015j && u5.k.a(this.f4007b, aVar.f4007b) && u5.k.a(this.f4009d, aVar.f4009d) && u5.k.a(this.f4011f, aVar.f4011f) && u5.k.a(this.f4013h, aVar.f4013h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return u5.k.b(new Object[]{Long.valueOf(this.f4006a), this.f4007b, Integer.valueOf(this.f4008c), this.f4009d, Long.valueOf(this.f4010e), this.f4011f, Integer.valueOf(this.f4012g), this.f4013h, Long.valueOf(this.f4014i), Long.valueOf(this.f4015j)});
        }
    }

    /* JADX INFO: renamed from: S0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class C0045b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K0.q f4016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f4017b;

        public C0045b(K0.q qVar, SparseArray<a> sparseArray) {
            this.f4016a = qVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(qVar.d());
            for (int i5 = 0; i5 < qVar.d(); i5++) {
                int iC = qVar.c(i5);
                sparseArray2.append(iC, (a) C0574a.e(sparseArray.get(iC)));
            }
            this.f4017b = sparseArray2;
        }

        public boolean a(int i5) {
            return this.f4016a.a(i5);
        }

        public int b(int i5) {
            return this.f4016a.c(i5);
        }

        public a c(int i5) {
            return (a) C0574a.e(this.f4017b.get(i5));
        }

        public int d() {
            return this.f4016a.d();
        }
    }

    default void H(a aVar) {
    }

    default void L(a aVar) {
    }

    default void N(a aVar) {
    }

    default void S(a aVar) {
    }

    @Deprecated
    default void c(a aVar) {
    }

    @Deprecated
    default void j(a aVar) {
    }

    default void s(a aVar) {
    }

    default void A(a aVar, PlaybackException playbackException) {
    }

    default void C(a aVar, K0.H h5) {
    }

    @Deprecated
    default void E(a aVar, int i5) {
    }

    default void G(a aVar, K0.A.b bVar) {
    }

    default void J(a aVar, K0.z zVar) {
    }

    default void K(a aVar, int i5) {
    }

    default void M(a aVar, K0.L l5) {
    }

    default void O(a aVar, boolean z4) {
    }

    default void P(a aVar, String str) {
    }

    default void Q(a aVar, AudioSink.a aVar2) {
    }

    default void R(a aVar, int i5) {
    }

    default void W(a aVar, Exception exc) {
    }

    default void X(a aVar, Y0.j jVar) {
    }

    default void Y(a aVar, K0.I i5) {
    }

    default void a(a aVar, boolean z4) {
    }

    default void a0(a aVar, int i5) {
    }

    default void d(a aVar, Exception exc) {
    }

    default void d0(a aVar, int i5) {
    }

    @Deprecated
    default void e(a aVar, List<M0.a> list) {
    }

    default void e0(a aVar, String str) {
    }

    default void f(a aVar, boolean z4) {
    }

    default void g(a aVar, Exception exc) {
    }

    default void g0(a aVar, AudioSink.a aVar2) {
    }

    default void i(a aVar, K0.x xVar) {
    }

    default void i0(a aVar, Exception exc) {
    }

    default void k(a aVar, M0.b bVar) {
    }

    default void l0(a aVar, R0.b bVar) {
    }

    default void m(a aVar, R0.b bVar) {
    }

    default void n(a aVar, C0405l c0405l) {
    }

    default void o(K0.A a5, C0045b c0045b) {
    }

    @Deprecated
    default void o0(a aVar, boolean z4) {
    }

    default void p0(a aVar, boolean z4) {
    }

    default void q0(a aVar, PlaybackException playbackException) {
    }

    default void r(a aVar, long j5) {
    }

    default void r0(a aVar, K0.w wVar) {
    }

    default void v(a aVar, R0.b bVar) {
    }

    default void x(a aVar, int i5) {
    }

    default void z(a aVar, R0.b bVar) {
    }

    default void B(a aVar, int i5, int i6) {
    }

    @Deprecated
    default void D(a aVar, String str, long j5) {
    }

    default void F(a aVar, Y0.i iVar, Y0.j jVar) {
    }

    @Deprecated
    default void T(a aVar, String str, long j5) {
    }

    default void Z(a aVar, Y0.i iVar, Y0.j jVar) {
    }

    default void b(a aVar, int i5, boolean z4) {
    }

    @Deprecated
    default void b0(a aVar, boolean z4, int i5) {
    }

    default void c0(a aVar, Y0.i iVar, Y0.j jVar) {
    }

    default void h0(a aVar, boolean z4, int i5) {
    }

    default void l(a aVar, Object obj, long j5) {
    }

    default void n0(a aVar, int i5, long j5) {
    }

    default void p(a aVar, K0.u uVar, int i5) {
    }

    default void s0(a aVar, long j5, int i5) {
    }

    default void t(a aVar, K0.r rVar, R0.c cVar) {
    }

    default void w(a aVar, K0.r rVar, R0.c cVar) {
    }

    default void I(a aVar, int i5, long j5, long j6) {
    }

    default void U(a aVar, int i5, long j5, long j6) {
    }

    default void f0(a aVar, String str, long j5, long j6) {
    }

    default void u(a aVar, String str, long j5, long j6) {
    }

    default void y(a aVar, K0.A.e eVar, K0.A.e eVar2, int i5) {
    }

    @Deprecated
    default void h(a aVar, int i5, int i6, int i7, float f5) {
    }

    default void j0(a aVar, Y0.i iVar, Y0.j jVar, IOException iOException, boolean z4) {
    }
}
