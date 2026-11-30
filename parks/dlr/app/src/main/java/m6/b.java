package m6;

import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface b {

    public static final class a {
        public final long a;
        public final e6.d0 b;
        public final int c;
        public final b7.d0.b d;
        public final long e;
        public final e6.d0 f;
        public final int g;
        public final b7.d0.b h;
        public final long i;
        public final long j;

        public a(long j, e6.d0 d0Var, int i, b7.d0.b bVar, long j2, e6.d0 d0Var2, int i2, b7.d0.b bVar2, long j3, long j4) {
            this.a = j;
            this.b = d0Var;
            this.c = i;
            this.d = bVar;
            this.e = j2;
            this.f = d0Var2;
            this.g = i2;
            this.h = bVar2;
            this.i = j3;
            this.j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.c == aVar.c && this.e == aVar.e && this.g == aVar.g && this.i == aVar.i && this.j == aVar.j && Objects.equals(this.b, aVar.b) && Objects.equals(this.d, aVar.d) && Objects.equals(this.f, aVar.f) && Objects.equals(this.h, aVar.h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
        }
    }

    /* JADX INFO: renamed from: m6.b$b, reason: collision with other inner class name */
    public static final class C0256b {
        private final e6.n a;
        private final SparseArray<a> b;

        public C0256b(e6.n nVar, SparseArray<a> sparseArray) {
            this.a = nVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(nVar.d());
            for (int i = 0; i < nVar.d(); i++) {
                int iC = nVar.c(i);
                sparseArray2.append(iC, (a) com.google.common.base.s.s(sparseArray.get(iC)));
            }
            this.b = sparseArray2;
        }

        public boolean a(int i) {
            return this.a.a(i);
        }

        public int b(int i) {
            return this.a.c(i);
        }

        public a c(int i) {
            return (a) com.google.common.base.s.s(this.b.get(i));
        }

        public int d() {
            return this.a.d();
        }
    }

    @Deprecated
    default void A(a aVar, int i) {
    }

    default void A0(a aVar, String str) {
    }

    default void B(a aVar, b7.b0 b0Var) {
    }

    default void C(a aVar, Exception exc) {
    }

    default void D(a aVar, e6.z.b bVar) {
    }

    default void E(a aVar, int i, long j, long j2) {
    }

    default void F(a aVar, int i, boolean z) {
    }

    default void G(a aVar, e6.x xVar) {
    }

    default void H(a aVar, l6.c cVar) {
    }

    default void I(a aVar, int i) {
    }

    default void J(a aVar, l6.c cVar) {
    }

    @Deprecated
    default void K(a aVar) {
    }

    @Deprecated
    default void L(a aVar, boolean z) {
    }

    default void M(a aVar) {
    }

    default void N(a aVar, int i) {
    }

    default void O(a aVar, long j, int i) {
    }

    default void P(a aVar, n6.v.a aVar2) {
    }

    default void Q(a aVar, boolean z, int i) {
    }

    default void R(a aVar, int i) {
    }

    default void S(a aVar, int i, long j) {
    }

    default void U(a aVar, e6.r rVar, int i) {
    }

    default void V(a aVar, e6.h0 h0Var) {
    }

    default void W(a aVar, l6.c cVar) {
    }

    default void X(a aVar, e6.c cVar) {
    }

    default void Y(a aVar, Exception exc) {
    }

    default void Z(a aVar, int i) {
    }

    default void a(a aVar, String str) {
    }

    default void a0(a aVar, boolean z) {
    }

    @Deprecated
    default void b(a aVar, int i, int i2, int i3, float f) {
    }

    default void b0(a aVar, e6.x xVar) {
    }

    default void c0(a aVar, e6.g0 g0Var) {
    }

    default void d(a aVar, b7.y yVar, b7.b0 b0Var, IOException iOException, boolean z) {
    }

    default void d0(a aVar) {
    }

    default void e(a aVar, e6.u uVar) {
    }

    default void e0(a aVar, g6.c cVar) {
    }

    default void f(a aVar, int i) {
    }

    default void f0(a aVar, int i) {
    }

    default void g(a aVar, androidx.media3.common.a aVar2, l6.d dVar) {
    }

    default void g0(a aVar, l6.c cVar) {
    }

    default void h(e6.z zVar, C0256b c0256b) {
    }

    default void h0(a aVar, androidx.media3.common.a aVar2, l6.d dVar) {
    }

    default void i0(a aVar, b7.y yVar, b7.b0 b0Var) {
    }

    default void j(a aVar, b7.y yVar, b7.b0 b0Var) {
    }

    default void j0(a aVar, e6.y yVar) {
    }

    default void k(a aVar, q6.h0 h0Var) {
    }

    default void k0(a aVar, e6.t tVar) {
    }

    default void l(a aVar, e6.k kVar) {
    }

    @Deprecated
    default void l0(a aVar, String str, long j) {
    }

    default void m(a aVar, e6.z.e eVar, e6.z.e eVar2, int i) {
    }

    default void n(a aVar, int i) {
    }

    @Deprecated
    default void n0(a aVar) {
    }

    default void o(a aVar, e6.m0 m0Var) {
    }

    default void o0(a aVar, b7.b0 b0Var) {
    }

    default void p(a aVar, int i, long j, long j2) {
    }

    @Deprecated
    default void p0(a aVar, List<g6.a> list) {
    }

    default void q(a aVar, int i, int i2) {
    }

    default void q0(a aVar, n6.v.a aVar2) {
    }

    default void r(a aVar, String str, long j, long j2) {
    }

    default void r0(a aVar, boolean z) {
    }

    default void s(a aVar, int i, int i2, boolean z) {
    }

    @Deprecated
    default void s0(a aVar, b7.y yVar, b7.b0 b0Var) {
    }

    default void t(a aVar, String str, long j, long j2) {
    }

    default void t0(a aVar, Object obj, long j) {
    }

    default void u(a aVar, Exception exc) {
    }

    @Deprecated
    default void u0(a aVar, String str, long j) {
    }

    default void v(a aVar, boolean z) {
    }

    default void v0(a aVar, float f) {
    }

    default void w(a aVar, boolean z) {
    }

    @Deprecated
    default void w0(a aVar, boolean z, int i) {
    }

    default void x(a aVar) {
    }

    default void x0(a aVar, Exception exc) {
    }

    @Deprecated
    default void y(a aVar) {
    }

    default void y0(a aVar, b7.y yVar, b7.b0 b0Var, int i) {
    }

    default void z(a aVar) {
    }

    default void z0(a aVar, long j) {
    }
}
