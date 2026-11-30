package e8;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import j7.n0;
import j7.r;
import j7.w;
import j7.x;
import j7.y;
import j7.z;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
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

        @Override // e8.g
        public long a(r rVar) {
            long j = this.d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.d = -1L;
            return j2;
        }

        public void b(long j) {
            this.c = j;
        }

        @Override // e8.g
        public n0 createSeekMap() {
            s.y(this.c != -1);
            return new y(this.a, this.c);
        }

        @Override // e8.g
        public void startSeek(long j) {
            long[] jArr = this.b.a;
            this.d = jArr[q0.h(jArr, j, true, true)];
        }
    }

    b() {
    }

    private int n(c0 c0Var) {
        int i = (c0Var.f()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            c0Var.g0(4);
            c0Var.Z();
        }
        int iK = w.k(c0Var, i);
        c0Var.f0(0);
        return iK;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(c0 c0Var) {
        return c0Var.a() >= 5 && c0Var.Q() == 127 && c0Var.S() == 1179402563;
    }

    @Override // e8.i
    protected long f(c0 c0Var) {
        if (o(c0Var.f())) {
            return n(c0Var);
        }
        return -1L;
    }

    @Override // e8.i
    protected boolean h(c0 c0Var, long j, i.b bVar) {
        byte[] bArrF = c0Var.f();
        z zVar = this.n;
        if (zVar == null) {
            z zVar2 = new z(bArrF, 17);
            this.n = zVar2;
            bVar.a = zVar2.g(Arrays.copyOfRange(bArrF, 9, c0Var.j()), null).b().W("audio/ogg").P();
            return true;
        }
        if ((bArrF[0] & 127) == 3) {
            z.a aVarF = x.f(c0Var);
            z zVarB = zVar.b(aVarF);
            this.n = zVarB;
            this.o = new a(zVarB, aVarF);
            return true;
        }
        if (!o(bArrF)) {
            return true;
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.b(j);
            bVar.b = this.o;
        }
        s.s(bVar.a);
        return false;
    }

    @Override // e8.i
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
