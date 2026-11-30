package z7;

import com.google.common.base.p;
import com.google.common.collect.j0;
import e7.x0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class j extends i {
    private a n;
    private int o;
    private boolean p;
    private x0.c q;
    private x0.a r;

    static final class a {
        public final x0.c a;
        public final x0.a b;
        public final byte[] c;
        public final x0.b[] d;
        public final int e;

        public a(x0.c cVar, x0.a aVar, byte[] bArr, x0.b[] bVarArr, int i) {
            this.a = cVar;
            this.b = aVar;
            this.c = bArr;
            this.d = bVarArr;
            this.e = i;
        }
    }

    j() {
    }

    static void n(e0 e0Var, long j) {
        if (e0Var.b() < e0Var.j() + 4) {
            e0Var.c0(Arrays.copyOf(e0Var.f(), e0Var.j() + 4));
        } else {
            e0Var.e0(e0Var.j() + 4);
        }
        byte[] bArrF = e0Var.f();
        bArrF[e0Var.j() - 4] = (byte) (j & 255);
        bArrF[e0Var.j() - 3] = (byte) ((j >>> 8) & 255);
        bArrF[e0Var.j() - 2] = (byte) ((j >>> 16) & 255);
        bArrF[e0Var.j() - 1] = (byte) ((j >>> 24) & 255);
    }

    private static int o(byte b, a aVar) {
        return !aVar.d[p(b, aVar.e, 1)].a ? aVar.a.g : aVar.a.h;
    }

    static int p(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    public static boolean r(e0 e0Var) {
        try {
            return x0.o(1, e0Var, true);
        } catch (w unused) {
            return false;
        }
    }

    @Override // z7.i
    protected void e(long j) {
        super.e(j);
        this.p = j != 0;
        x0.c cVar = this.q;
        this.o = cVar != null ? cVar.g : 0;
    }

    @Override // z7.i
    protected long f(e0 e0Var) {
        if ((e0Var.f()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(e0Var.f()[0], (a) p.s(this.n));
        long j = this.p ? (this.o + iO) / 4 : 0;
        n(e0Var, j);
        this.p = true;
        this.o = iO;
        return j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // z7.i
    protected boolean i(e0 e0Var, long j, i.b bVar) throws w, IOException {
        if (this.n != null) {
            p.s(bVar.a);
            return false;
        }
        a aVarQ = q(e0Var);
        this.n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        x0.c cVar = aVarQ.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.j);
        arrayList.add(aVarQ.c);
        bVar.a = new androidx.media3.common.a.b().W("audio/ogg").y0("audio/vorbis").S(cVar.e).t0(cVar.d).T(cVar.b).z0(cVar.c).k0(arrayList).r0(x0.d(j0.t(aVarQ.b.b))).P();
        return true;
    }

    @Override // z7.i
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    a q(e0 e0Var) throws w, IOException {
        x0.c cVar = this.q;
        if (cVar == null) {
            this.q = x0.l(e0Var);
            return null;
        }
        x0.a aVar = this.r;
        if (aVar == null) {
            this.r = x0.j(e0Var);
            return null;
        }
        byte[] bArr = new byte[e0Var.j()];
        System.arraycopy(e0Var.f(), 0, bArr, 0, e0Var.j());
        x0.b[] bVarArrM = x0.m(e0Var, cVar.b);
        return new a(cVar, aVar, bArr, bVarArrM, x0.b(bVarArrM.length - 1));
    }
}
