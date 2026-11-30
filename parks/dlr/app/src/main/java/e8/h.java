package e8;

import com.google.common.base.s;
import com.google.common.collect.v0;
import e6.u;
import e6.w;
import h6.c0;
import j7.l0;
import j7.x0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class h extends i {
    private static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean n;

    h() {
    }

    private static boolean n(c0 c0Var, byte[] bArr) {
        if (c0Var.a() < bArr.length) {
            return false;
        }
        int iG = c0Var.g();
        byte[] bArr2 = new byte[bArr.length];
        c0Var.u(bArr2, 0, bArr.length);
        c0Var.f0(iG);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(c0 c0Var) {
        return n(c0Var, o);
    }

    @Override // e8.i
    protected long f(c0 c0Var) {
        return c(l0.e(c0Var.f()));
    }

    @Override // e8.i
    protected boolean h(c0 c0Var, long j, i.b bVar) throws w {
        if (n(c0Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c0Var.f(), c0Var.j());
            int iC = l0.c(bArrCopyOf);
            List<byte[]> listA = l0.a(bArrCopyOf);
            if (bVar.a != null) {
                return true;
            }
            bVar.a = new androidx.media3.common.a.b().W("audio/ogg").y0("audio/opus").T(iC).z0(48000).k0(listA).P();
            return true;
        }
        byte[] bArr = p;
        if (!n(c0Var, bArr)) {
            s.s(bVar.a);
            return false;
        }
        s.s(bVar.a);
        if (this.n) {
            return true;
        }
        this.n = true;
        c0Var.g0(bArr.length);
        u uVarD = x0.d(v0.t(x0.k(c0Var, false, false).b));
        if (uVarD == null) {
            return true;
        }
        bVar.a = bVar.a.b().r0(uVarD.b(bVar.a.l)).P();
        return true;
    }

    @Override // e8.i
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = false;
        }
    }
}
