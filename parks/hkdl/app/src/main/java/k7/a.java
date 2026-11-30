package k7;

import e7.u0;
import java.util.Collections;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a extends e {
    private static final int[] e = {5512, 11025, 22050, 44100};
    private boolean b;
    private boolean c;
    private int d;

    public a(u0 u0Var) {
        super(u0Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [k7.e$a] */
    @Override // k7.e
    protected boolean b(e0 e0Var) throws w {
        if (this.b) {
            e0Var.g0(1);
        } else {
            int iQ = e0Var.Q();
            int i = (iQ >> 4) & 15;
            this.d = i;
            if (i == 2) {
                this.a.g(new androidx.media3.common.a.b().W("video/x-flv").y0("audio/mpeg").T(1).z0(e[(iQ >> 2) & 3]).P());
                this.c = true;
            } else if (i == 7 || i == 8) {
                this.a.g(new androidx.media3.common.a.b().W("video/x-flv").y0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").T(1).z0(8000).P());
                this.c = true;
            } else if (i != 10) {
                throw new e.a("Audio format not supported: " + this.d);
            }
            this.b = true;
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // k7.e
    protected boolean c(e0 e0Var, long j) throws w {
        if (this.d == 2) {
            int iA = e0Var.a();
            this.a.a(e0Var, iA);
            this.a.b(j, 1, iA, 0, null);
            return true;
        }
        int iQ = e0Var.Q();
        if (iQ != 0 || this.c) {
            if (this.d == 10 && iQ != 1) {
                return false;
            }
            int iA2 = e0Var.a();
            this.a.a(e0Var, iA2);
            this.a.b(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = e0Var.a();
        byte[] bArr = new byte[iA3];
        e0Var.u(bArr, 0, iA3);
        e7.a.b bVarF = e7.a.f(bArr);
        this.a.g(new androidx.media3.common.a.b().W("video/x-flv").y0("audio/mp4a-latm").U(bVarF.c).T(bVarF.b).z0(bVarF.a).k0(Collections.singletonList(bArr)).P());
        this.c = true;
        return false;
    }
}
