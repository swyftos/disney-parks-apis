package p7;

import e6.w;
import h6.c0;
import j7.u0;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a extends e {
    private static final int[] e = {5512, 11025, 22050, 44100};
    private boolean b;
    private boolean c;
    private int d;

    public a(u0 u0Var) {
        super(u0Var);
    }

    @Override // p7.e
    protected boolean b(c0 c0Var) throws e.a {
        if (this.b) {
            c0Var.g0(1);
        } else {
            int iQ = c0Var.Q();
            int i = (iQ >> 4) & 15;
            this.d = i;
            if (i == 2) {
                this.a.d(new androidx.media3.common.a.b().W("video/x-flv").y0("audio/mpeg").T(1).z0(e[(iQ >> 2) & 3]).P());
                this.c = true;
            } else if (i == 7 || i == 8) {
                this.a.d(new androidx.media3.common.a.b().W("video/x-flv").y0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").T(1).z0(8000).P());
                this.c = true;
            } else if (i != 10) {
                throw new e.a("Audio format not supported: " + this.d);
            }
            this.b = true;
        }
        return true;
    }

    @Override // p7.e
    protected boolean c(c0 c0Var, long j) throws w {
        if (this.d == 2) {
            int iA = c0Var.a();
            this.a.e(c0Var, iA);
            this.a.c(j, 1, iA, 0, null);
            return true;
        }
        int iQ = c0Var.Q();
        if (iQ != 0 || this.c) {
            if (this.d == 10 && iQ != 1) {
                return false;
            }
            int iA2 = c0Var.a();
            this.a.e(c0Var, iA2);
            this.a.c(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = c0Var.a();
        byte[] bArr = new byte[iA3];
        c0Var.u(bArr, 0, iA3);
        j7.a.b bVarF = j7.a.f(bArr);
        this.a.d(new androidx.media3.common.a.b().W("video/x-flv").y0("audio/mp4a-latm").U(bVarF.c).T(bVarF.b).z0(bVarF.a).k0(Collections.singletonList(bArr)).P());
        this.c = true;
        return false;
    }
}
