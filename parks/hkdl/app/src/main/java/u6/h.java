package u6;

import com.google.common.base.p;
import com.google.common.collect.l0;
import e7.s;
import e7.u0;
import x5.w;
import z5.d0;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private final int b;
    private u0 c;
    private long d;
    private int e;
    private int f;
    private long g;
    private long h;

    public h(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
        try {
            this.b = e(hVar.d);
            this.d = -9223372036854775807L;
            this.e = -1;
            this.f = 0;
            this.g = 0L;
            this.h = -9223372036854775807L;
        } catch (w e) {
            throw new IllegalArgumentException((Throwable) e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int e(l0<String, String> l0Var) throws w {
        String str = (String) l0Var.get("config");
        int i = 0;
        i = 0;
        if (str != null && str.length() % 2 == 0) {
            d0 d0Var = new d0(t0.R(str));
            int iH = d0Var.h(1);
            if (iH != 0) {
                throw w.b("unsupported audio mux version: " + iH, (Throwable) null);
            }
            p.e(d0Var.h(1) == 1, "Only supports allStreamsSameTimeFraming.");
            int iH2 = d0Var.h(6);
            p.e(d0Var.h(4) == 0, "Only suppors one program.");
            p.e(d0Var.h(3) == 0, "Only suppors one layer.");
            i = iH2;
        }
        return i + 1;
    }

    private void f() {
        ((u0) p.s(this.c)).b(this.h, 1, this.f, 0, null);
        this.f = 0;
        this.h = -9223372036854775807L;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.d = j;
        this.f = 0;
        this.g = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        p.y(this.d == -9223372036854775807L);
        this.d = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        p.s(this.c);
        int iB = t6.a.b(this.e);
        if (this.f > 0 && iB < i) {
            f();
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            int i3 = 0;
            while (e0Var.g() < e0Var.j()) {
                int iQ = e0Var.Q();
                i3 += iQ;
                if (iQ != 255) {
                    break;
                }
            }
            this.c.a(e0Var, i3);
            this.f += i3;
        }
        this.h = m.a(this.g, j, this.d, this.a.b);
        if (z) {
            f();
        }
        this.e = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.c = u0VarD;
        ((u0) t0.i(u0VarD)).g(this.a.c);
    }
}
