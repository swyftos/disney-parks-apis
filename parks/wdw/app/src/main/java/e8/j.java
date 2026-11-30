package e8;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.base.s;
import com.google.common.collect.y0;
import e6.w;
import h6.c0;
import j7.x0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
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

    static void n(c0 c0Var, long j) {
        if (c0Var.b() < c0Var.j() + 4) {
            c0Var.c0(Arrays.copyOf(c0Var.f(), c0Var.j() + 4));
        } else {
            c0Var.e0(c0Var.j() + 4);
        }
        byte[] bArrF = c0Var.f();
        bArrF[c0Var.j() - 4] = (byte) (j & 255);
        bArrF[c0Var.j() - 3] = (byte) ((j >>> 8) & 255);
        bArrF[c0Var.j() - 2] = (byte) ((j >>> 16) & 255);
        bArrF[c0Var.j() - 1] = (byte) ((j >>> 24) & 255);
    }

    private static int o(byte b, a aVar) {
        return !aVar.d[p(b, aVar.e, 1)].a ? aVar.a.g : aVar.a.h;
    }

    static int p(byte b, int i, int i2) {
        return (b >> i2) & (ApduCommand.APDU_DATA_MAX_LENGTH >>> (8 - i));
    }

    public static boolean r(c0 c0Var) {
        try {
            return x0.o(1, c0Var, true);
        } catch (w unused) {
            return false;
        }
    }

    @Override // e8.i
    protected void e(long j) {
        super.e(j);
        this.p = j != 0;
        x0.c cVar = this.q;
        this.o = cVar != null ? cVar.g : 0;
    }

    @Override // e8.i
    protected long f(c0 c0Var) {
        if ((c0Var.f()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(c0Var.f()[0], (a) s.s(this.n));
        long j = this.p ? (this.o + iO) / 4 : 0;
        n(c0Var, j);
        this.p = true;
        this.o = iO;
        return j;
    }

    @Override // e8.i
    protected boolean h(c0 c0Var, long j, i.b bVar) throws IOException {
        if (this.n != null) {
            s.s(bVar.a);
            return false;
        }
        a aVarQ = q(c0Var);
        this.n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        x0.c cVar = aVarQ.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.j);
        arrayList.add(aVarQ.c);
        bVar.a = new androidx.media3.common.a.b().W("audio/ogg").y0("audio/vorbis").S(cVar.e).t0(cVar.d).T(cVar.b).z0(cVar.c).k0(arrayList).r0(x0.d(y0.u(aVarQ.b.b))).P();
        return true;
    }

    @Override // e8.i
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

    a q(c0 c0Var) throws IOException {
        x0.c cVar = this.q;
        if (cVar == null) {
            this.q = x0.l(c0Var);
            return null;
        }
        x0.a aVar = this.r;
        if (aVar == null) {
            this.r = x0.j(c0Var);
            return null;
        }
        byte[] bArr = new byte[c0Var.j()];
        System.arraycopy(c0Var.f(), 0, bArr, 0, c0Var.j());
        x0.b[] bVarArrM = x0.m(c0Var, cVar.b);
        return new a(cVar, aVar, bArr, bVarArrM, x0.b(bVarArrM.length - 1));
    }
}
