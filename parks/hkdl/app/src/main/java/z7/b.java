package z7;

import com.google.common.base.p;
import e7.n0;
import e7.r;
import e7.w;
import e7.x;
import e7.y;
import e7.z;
import java.util.Arrays;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b extends i {
    private z n;
    private a o;

    private static final class a implements g {
        private z a;
        private z.a b;
        private long c = -1;
        private long d = -1;

        public a(z zVar, z.a aVar) {
            this.a = zVar;
            this.b = aVar;
        }

        @Override // z7.g
        public long a(r rVar) {
            long j = this.d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.d = -1L;
            return j2;
        }

        @Override // z7.g
        public n0 b() {
            p.y(this.c != -1);
            return new y(this.a, this.c);
        }

        @Override // z7.g
        public void c(long j) {
            long[] jArr = this.b.a;
            this.d = jArr[t0.h(jArr, j, true, true)];
        }

        public void d(long j) {
            this.c = j;
        }
    }

    b() {
    }

    private int n(e0 e0Var) {
        int i = (e0Var.f()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            e0Var.g0(4);
            e0Var.Z();
        }
        int iK = w.k(e0Var, i);
        e0Var.f0(0);
        return iK;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(e0 e0Var) {
        return e0Var.a() >= 5 && e0Var.Q() == 127 && e0Var.S() == 1179402563;
    }

    @Override // z7.i
    protected long f(e0 e0Var) {
        if (o(e0Var.f())) {
            return n(e0Var);
        }
        return -1L;
    }

    @Override // z7.i
    protected boolean i(e0 e0Var, long j, i.b bVar) {
        byte[] bArrF = e0Var.f();
        z zVar = this.n;
        if (zVar == null) {
            z zVar2 = new z(bArrF, 17);
            this.n = zVar2;
            bVar.a = zVar2.g(Arrays.copyOfRange(bArrF, 9, e0Var.j()), null).b().W("audio/ogg").P();
            return true;
        }
        if ((bArrF[0] & 127) == 3) {
            z.a aVarG = x.g(e0Var);
            z zVarB = zVar.b(aVarG);
            this.n = zVarB;
            this.o = new a(zVarB, aVarG);
            return true;
        }
        if (!o(bArrF)) {
            return true;
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.d(j);
            bVar.b = this.o;
        }
        p.s(bVar.a);
        return false;
    }

    @Override // z7.i
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
