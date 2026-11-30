package z7;

import com.google.common.base.p;
import com.google.common.collect.j0;
import e7.l0;
import e7.x0;
import java.util.Arrays;
import java.util.List;
import x5.u;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h extends i {
    private static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean n;

    h() {
    }

    private static boolean n(e0 e0Var, byte[] bArr) {
        if (e0Var.a() < bArr.length) {
            return false;
        }
        int iG = e0Var.g();
        byte[] bArr2 = new byte[bArr.length];
        e0Var.u(bArr2, 0, bArr.length);
        e0Var.f0(iG);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(e0 e0Var) {
        return n(e0Var, o);
    }

    @Override // z7.i
    protected long f(e0 e0Var) {
        return c(l0.e(e0Var.f()));
    }

    @Override // z7.i
    protected boolean i(e0 e0Var, long j, i.b bVar) throws w {
        if (n(e0Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(e0Var.f(), e0Var.j());
            int iC = l0.c(bArrCopyOf);
            List<byte[]> listA = l0.a(bArrCopyOf);
            if (bVar.a != null) {
                return true;
            }
            bVar.a = new androidx.media3.common.a.b().W("audio/ogg").y0("audio/opus").T(iC).z0(48000).k0(listA).P();
            return true;
        }
        byte[] bArr = p;
        if (!n(e0Var, bArr)) {
            p.s(bVar.a);
            return false;
        }
        p.s(bVar.a);
        if (this.n) {
            return true;
        }
        this.n = true;
        e0Var.g0(bArr.length);
        u uVarD = x0.d(j0.t(x0.k(e0Var, false, false).b));
        if (uVarD == null) {
            return true;
        }
        bVar.a = bVar.a.b().r0(uVarD.b(bVar.a.l)).P();
        return true;
    }

    @Override // z7.i
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = false;
        }
    }
}
