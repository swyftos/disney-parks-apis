package f7;

import com.google.common.base.p;
import e7.i0;
import e7.j;
import e7.m0;
import e7.n0;
import e7.o;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import e7.v;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import x5.w;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements q {
    public static final v s = new v() { // from class: f7.a
        @Override // e7.v
        public final q[] e() {
            return b.g();
        }
    };
    private static final int[] t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] v = t0.x0("#!AMR\n");
    private static final byte[] w = t0.x0("#!AMR-WB\n");
    private final byte[] a;
    private final int b;
    private final u0 c;
    private boolean d;
    private long e;
    private int f;
    private int g;
    private long h;
    private int i;
    private int j;
    private long k;
    private s l;
    private u0 m;
    private u0 n;
    private n0 o;
    private boolean p;
    private long q;
    private boolean r;

    public b() {
        this(0);
    }

    public static /* synthetic */ q[] g() {
        return new q[]{new b()};
    }

    private void h() {
        p.s(this.m);
        t0.i(this.l);
    }

    private static int i(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private n0 j(long j, boolean z) {
        return new j(j, this.h, i(this.i, 20000L), this.i, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int k(int i) throws w {
        if (n(i)) {
            return this.d ? u[i] : t[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw w.a(sb.toString(), (Throwable) null);
    }

    private boolean l(int i) {
        if (this.d) {
            return false;
        }
        return i < 12 || i > 14;
    }

    private boolean m(long j, long j2) {
        return Math.abs(j2 - j) < 20000;
    }

    private boolean n(int i) {
        if (i < 0 || i > 15) {
            return false;
        }
        return o(i) || l(i);
    }

    private boolean o(int i) {
        if (this.d) {
            return i < 10 || i > 13;
        }
        return false;
    }

    private void p() {
        if (this.r) {
            return;
        }
        this.r = true;
        boolean z = this.d;
        String str = z ? "audio/amr-wb" : "audio/amr";
        this.m.g(new androidx.media3.common.a.b().W(str).y0(z ? "audio/amr-wb" : "audio/3gpp").o0(z ? u[8] : t[7]).T(1).z0(z ? 16000 : 8000).P());
    }

    private void q(long j, int i) {
        int i2;
        if (this.o != null) {
            return;
        }
        int i3 = this.b;
        if ((i3 & 4) != 0) {
            this.o = new i0(new long[]{this.h}, new long[]{0}, -9223372036854775807L);
        } else if ((i3 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
            this.o = new n0.b(-9223372036854775807L);
        } else if (this.j >= 20 || i == -1) {
            n0 n0VarJ = j(j, (i3 & 2) != 0);
            this.o = n0VarJ;
            this.m.e(n0VarJ.i());
        }
        n0 n0Var = this.o;
        if (n0Var != null) {
            this.l.k(n0Var);
        }
    }

    private static boolean r(r rVar, byte[] bArr) throws IOException {
        rVar.i();
        byte[] bArr2 = new byte[bArr.length];
        rVar.f(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int s(r rVar) throws w, IOException {
        rVar.i();
        rVar.f(this.a, 0, 1);
        byte b = this.a[0];
        if ((b & 131) <= 0) {
            return k((b >> 3) & 15);
        }
        throw w.a("Invalid padding bits for frame header " + ((int) b), (Throwable) null);
    }

    private boolean t(r rVar) throws IOException {
        byte[] bArr = v;
        if (r(rVar, bArr)) {
            this.d = false;
            rVar.o(bArr.length);
            return true;
        }
        byte[] bArr2 = w;
        if (!r(rVar, bArr2)) {
            return false;
        }
        this.d = true;
        rVar.o(bArr2.length);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int u(r rVar) throws w, IOException {
        if (this.g == 0) {
            try {
                int iS = s(rVar);
                this.f = iS;
                this.g = iS;
                if (this.i == -1) {
                    this.h = rVar.getPosition();
                    this.i = this.f;
                }
                if (this.i == this.f) {
                    this.j++;
                }
                n0 n0Var = this.o;
                if (n0Var instanceof i0) {
                    i0 i0Var = (i0) n0Var;
                    long j = this.k + this.e + 20000;
                    long position = rVar.getPosition() + ((long) this.f);
                    if (!i0Var.j(j, 100000L)) {
                        i0Var.b(j, position);
                    }
                    if (this.p && m(j, this.q)) {
                        this.p = false;
                        this.n = this.m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iD = this.n.d(rVar, this.g, true);
        if (iD == -1) {
            return -1;
        }
        int i = this.g - iD;
        this.g = i;
        if (i > 0) {
            return 0;
        }
        this.n.b(this.k + this.e, 1, this.f, 0, null);
        this.e += 20000;
        return 0;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        n0 n0Var = this.o;
        if (!(n0Var instanceof i0)) {
            if (j == 0 || !(n0Var instanceof j)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((j) n0Var).j(j);
                return;
            }
        }
        long jA = ((i0) n0Var).a(j);
        this.k = jA;
        if (m(jA, this.q)) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // e7.q
    public void b(s sVar) {
        this.l = sVar;
        u0 u0VarD = sVar.d(0, 1);
        this.m = u0VarD;
        this.n = u0VarD;
        sVar.p();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws w, IOException {
        h();
        if (rVar.getPosition() == 0 && !t(rVar)) {
            throw w.a("Could not find AMR header.", (Throwable) null);
        }
        p();
        int iU = u(rVar);
        q(rVar.getLength(), iU);
        if (iU == -1) {
            n0 n0Var = this.o;
            if (n0Var instanceof i0) {
                long j = this.k + this.e;
                ((i0) n0Var).k(j);
                this.l.k(this.o);
                this.m.e(j);
            }
        }
        return iU;
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        return t(rVar);
    }

    @Override // e7.q
    public void release() {
    }

    public b(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        o oVar = new o();
        this.c = oVar;
        this.n = oVar;
    }
}
