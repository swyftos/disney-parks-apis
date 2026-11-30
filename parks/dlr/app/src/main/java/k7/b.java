package k7;

import e6.w;
import h6.q0;
import j7.i0;
import j7.j;
import j7.m0;
import j7.n0;
import j7.o;
import j7.q;
import j7.r;
import j7.s;
import j7.u0;
import j7.v;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements q {
    public static final v s = new v() { // from class: k7.a
        @Override // j7.v
        public final q[] createExtractors() {
            return b.a();
        }
    };
    private static final int[] t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] v = q0.x0("#!AMR\n");
    private static final byte[] w = q0.x0("#!AMR-WB\n");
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

    public static /* synthetic */ q[] a() {
        return new q[]{new b()};
    }

    private void g() {
        com.google.common.base.s.s(this.m);
        q0.i(this.l);
    }

    private static int h(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private n0 i(long j, boolean z) {
        return new j(j, this.h, h(this.i, 20000L), this.i, z);
    }

    private int j(int i) throws w {
        if (m(i)) {
            return this.d ? u[i] : t[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw w.a(sb.toString(), null);
    }

    private boolean k(int i) {
        if (this.d) {
            return false;
        }
        return i < 12 || i > 14;
    }

    private boolean l(long j, long j2) {
        return Math.abs(j2 - j) < 20000;
    }

    private boolean m(int i) {
        if (i < 0 || i > 15) {
            return false;
        }
        return n(i) || k(i);
    }

    private boolean n(int i) {
        if (this.d) {
            return i < 10 || i > 13;
        }
        return false;
    }

    private void o() {
        if (this.r) {
            return;
        }
        this.r = true;
        boolean z = this.d;
        String str = z ? "audio/amr-wb" : "audio/amr";
        this.m.d(new androidx.media3.common.a.b().W(str).y0(z ? "audio/amr-wb" : "audio/3gpp").o0(z ? u[8] : t[7]).T(1).z0(z ? 16000 : 8000).P());
    }

    private void p(long j, int i) {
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
            n0 n0VarI = i(j, (i3 & 2) != 0);
            this.o = n0VarI;
            this.m.b(n0VarI.getDurationUs());
        }
        n0 n0Var = this.o;
        if (n0Var != null) {
            this.l.e(n0Var);
        }
    }

    private static boolean q(r rVar, byte[] bArr) throws IOException {
        rVar.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        rVar.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int r(r rVar) throws IOException {
        rVar.resetPeekPosition();
        rVar.peekFully(this.a, 0, 1);
        byte b = this.a[0];
        if ((b & 131) <= 0) {
            return j((b >> 3) & 15);
        }
        throw w.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    private boolean s(r rVar) throws IOException {
        byte[] bArr = v;
        if (q(rVar, bArr)) {
            this.d = false;
            rVar.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = w;
        if (!q(rVar, bArr2)) {
            return false;
        }
        this.d = true;
        rVar.skipFully(bArr2.length);
        return true;
    }

    private int t(r rVar) throws IOException {
        if (this.g == 0) {
            try {
                int iR = r(rVar);
                this.f = iR;
                this.g = iR;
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
                    if (!i0Var.e(j, 100000L)) {
                        i0Var.d(j, position);
                    }
                    if (this.p && l(j, this.q)) {
                        this.p = false;
                        this.n = this.m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iG = this.n.g(rVar, this.g, true);
        if (iG == -1) {
            return -1;
        }
        int i = this.g - iG;
        this.g = i;
        if (i > 0) {
            return 0;
        }
        this.n.c(this.k + this.e, 1, this.f, 0, null);
        this.e += 20000;
        return 0;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.l = sVar;
        u0 u0VarTrack = sVar.track(0, 1);
        this.m = u0VarTrack;
        this.n = u0VarTrack;
        sVar.endTracks();
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        g();
        if (rVar.getPosition() == 0 && !s(rVar)) {
            throw w.a("Could not find AMR header.", null);
        }
        o();
        int iT = t(rVar);
        p(rVar.getLength(), iT);
        if (iT == -1) {
            n0 n0Var = this.o;
            if (n0Var instanceof i0) {
                long j = this.k + this.e;
                ((i0) n0Var).f(j);
                this.l.e(this.o);
                this.m.b(j);
            }
        }
        return iT;
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        return s(rVar);
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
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
                this.k = ((j) n0Var).e(j);
                return;
            }
        }
        long timeUs = ((i0) n0Var).getTimeUs(j);
        this.k = timeUs;
        if (l(timeUs, this.q)) {
            return;
        }
        this.p = true;
        this.n = this.c;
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
