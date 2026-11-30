package q8;

import com.assaabloy.seos.access.apdu.ApduCommand;
import h6.q0;
import j7.u0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k implements m {
    private final h6.c0 a;
    private final String c;
    private final int d;
    private final String e;
    private String f;
    private u0 g;
    private int i;
    private int j;
    private long k;
    private androidx.media3.common.a l;
    private int m;
    private int n;
    private int h = 0;
    private long q = -9223372036854775807L;
    private final AtomicInteger b = new AtomicInteger();
    private int o = -1;
    private int p = -1;

    public k(String str, int i, int i2, String str2) {
        this.a = new h6.c0(new byte[i2]);
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    private boolean d(h6.c0 c0Var, byte[] bArr, int i) {
        int iMin = Math.min(c0Var.a(), i - this.i);
        c0Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void e() {
        byte[] bArrF = this.a.f();
        if (this.l == null) {
            androidx.media3.common.a aVarI = j7.p.i(bArrF, this.f, this.c, this.d, this.e, null);
            this.l = aVarI;
            this.g.d(aVarI);
        }
        this.m = j7.p.b(bArrF);
        this.k = com.google.common.primitives.g.e(q0.i1(j7.p.h(bArrF), this.l.H));
    }

    private void f() throws e6.w {
        j7.p.b bVarJ = j7.p.j(this.a.f());
        i(bVarJ);
        this.m = bVarJ.d;
        long j = bVarJ.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    private void g() throws e6.w {
        j7.p.b bVarL = j7.p.l(this.a.f(), this.b);
        if (this.n == 3) {
            i(bVarL);
        }
        this.m = bVarL.d;
        long j = bVarL.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    private boolean h(h6.c0 c0Var) {
        while (c0Var.a() > 0) {
            int i = this.j << 8;
            this.j = i;
            int iQ = i | c0Var.Q();
            this.j = iQ;
            int iC = j7.p.c(iQ);
            this.n = iC;
            if (iC != 0) {
                byte[] bArrF = this.a.f();
                int i2 = this.j;
                bArrF[0] = (byte) ((i2 >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[1] = (byte) ((i2 >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[2] = (byte) ((i2 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[3] = (byte) (i2 & ApduCommand.APDU_DATA_MAX_LENGTH);
                this.i = 4;
                this.j = 0;
                return true;
            }
        }
        return false;
    }

    private void i(j7.p.b bVar) {
        int i;
        int i2 = bVar.b;
        if (i2 == -2147483647 || (i = bVar.c) == -1) {
            return;
        }
        androidx.media3.common.a aVar = this.l;
        if (aVar != null && i == aVar.G && i2 == aVar.H && Objects.equals(bVar.a, aVar.o)) {
            return;
        }
        androidx.media3.common.a aVar2 = this.l;
        androidx.media3.common.a aVarP = (aVar2 == null ? new androidx.media3.common.a.b() : aVar2.b()).j0(this.f).W(this.e).y0(bVar.a).T(bVar.c).z0(bVar.b).n0(this.c).w0(this.d).P();
        this.l = aVarP;
        this.g.d(aVarP);
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) throws e6.w {
        com.google.common.base.s.s(this.g);
        while (c0Var.a() > 0) {
            switch (this.h) {
                case 0:
                    if (h(c0Var)) {
                        int i = this.n;
                        if (i == 3 || i == 4) {
                            this.h = 4;
                        } else if (i != 1) {
                            this.h = 2;
                        } else {
                            this.h = 1;
                        }
                    }
                    break;
                case 1:
                    if (d(c0Var, this.a.f(), 18)) {
                        e();
                        this.a.f0(0);
                        this.g.e(this.a, 18);
                        this.h = 6;
                    }
                    break;
                case 2:
                    if (d(c0Var, this.a.f(), 7)) {
                        this.o = j7.p.k(this.a.f());
                        this.h = 3;
                    }
                    break;
                case 3:
                    if (d(c0Var, this.a.f(), this.o)) {
                        f();
                        this.a.f0(0);
                        this.g.e(this.a, this.o);
                        this.h = 6;
                    }
                    break;
                case 4:
                    if (d(c0Var, this.a.f(), 6)) {
                        int iM = j7.p.m(this.a.f());
                        this.p = iM;
                        int i2 = this.i;
                        if (i2 > iM) {
                            int i3 = i2 - iM;
                            this.i = i2 - i3;
                            c0Var.f0(c0Var.g() - i3);
                        }
                        this.h = 5;
                    }
                    break;
                case 5:
                    if (d(c0Var, this.a.f(), this.p)) {
                        g();
                        this.a.f0(0);
                        this.g.e(this.a, this.p);
                        this.h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(c0Var.a(), this.m - this.i);
                    this.g.e(c0Var, iMin);
                    int i4 = this.i + iMin;
                    this.i = i4;
                    if (i4 == this.m) {
                        com.google.common.base.s.y(this.q != -9223372036854775807L);
                        this.g.c(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.f = dVar.b();
        this.g = sVar.track(dVar.c(), 1);
    }

    @Override // q8.m
    public void c(boolean z) {
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        this.q = j;
    }

    @Override // q8.m
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = -9223372036854775807L;
        this.b.set(0);
    }
}
