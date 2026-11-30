package j8;

import android.graphics.Bitmap;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.ApduCommand;
import g8.e;
import g8.s;
import h6.c0;
import h6.k;
import h6.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements s {
    private final c0 a = new c0();
    private final c0 b = new c0();
    private final C0241a c = new C0241a();
    private Inflater d;

    /* JADX INFO: renamed from: j8.a$a, reason: collision with other inner class name */
    private static final class C0241a {
        private final c0 a = new c0();
        private final int[] b = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(c0 c0Var, int i) {
            int iT;
            if (i < 4) {
                return;
            }
            c0Var.g0(3);
            int i2 = i - 4;
            if ((c0Var.Q() & 128) != 0) {
                if (i2 < 7 || (iT = c0Var.T()) < 4) {
                    return;
                }
                this.h = c0Var.Y();
                this.i = c0Var.Y();
                this.a.b0(iT - 4);
                i2 = i - 11;
            }
            int iG = this.a.g();
            int iJ = this.a.j();
            if (iG >= iJ || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iJ - iG);
            c0Var.u(this.a.f(), iG, iMin);
            this.a.f0(iG + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(c0 c0Var, int i) {
            if (i < 19) {
                return;
            }
            this.d = c0Var.Y();
            this.e = c0Var.Y();
            c0Var.g0(11);
            this.f = c0Var.Y();
            this.g = c0Var.Y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(c0 c0Var, int i) {
            if (i % 5 != 2) {
                return;
            }
            c0Var.g0(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int iQ = c0Var.Q();
                int iQ2 = c0Var.Q();
                int iQ3 = c0Var.Q();
                int iQ4 = c0Var.Q();
                double d = iQ2;
                double d2 = iQ3 - 128;
                double d3 = iQ4 - 128;
                this.b[iQ] = (q0.o((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ApduCommand.APDU_DATA_MAX_LENGTH) << 8) | (c0Var.Q() << 24) | (q0.o((int) ((1.402d * d2) + d), 0, ApduCommand.APDU_DATA_MAX_LENGTH) << 16) | q0.o((int) (d + (d3 * 1.772d)), 0, ApduCommand.APDU_DATA_MAX_LENGTH);
            }
            this.c = true;
        }

        public g6.a d() {
            int iQ;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.a.j() == 0 || this.a.g() != this.a.j() || !this.c) {
                return null;
            }
            this.a.f0(0);
            int i = this.h * this.i;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int iQ2 = this.a.Q();
                if (iQ2 != 0) {
                    iQ = i2 + 1;
                    iArr[i2] = this.b[iQ2];
                } else {
                    int iQ3 = this.a.Q();
                    if (iQ3 != 0) {
                        iQ = ((iQ3 & 64) == 0 ? iQ3 & 63 : ((iQ3 & 63) << 8) | this.a.Q()) + i2;
                        Arrays.fill(iArr, i2, iQ, (iQ3 & 128) == 0 ? this.b[0] : this.b[this.a.Q()]);
                    }
                }
                i2 = iQ;
            }
            return new g6.a.b().f(Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888)).k(this.f / this.d).l(0).h(this.g / this.e, 0).i(0).n(this.h / this.d).g(this.i / this.e).a();
        }

        public void h() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.b0(0);
            this.c = false;
        }
    }

    private static g6.a d(c0 c0Var, C0241a c0241a) {
        int iJ = c0Var.j();
        int iQ = c0Var.Q();
        int iY = c0Var.Y();
        int iG = c0Var.g() + iY;
        g6.a aVarD = null;
        if (iG > iJ) {
            c0Var.f0(iJ);
            return null;
        }
        if (iQ != 128) {
            switch (iQ) {
                case 20:
                    c0241a.g(c0Var, iY);
                    break;
                case 21:
                    c0241a.e(c0Var, iY);
                    break;
                case 22:
                    c0241a.f(c0Var, iY);
                    break;
            }
        } else {
            aVarD = c0241a.d();
            c0241a.h();
        }
        c0Var.f0(iG);
        return aVarD;
    }

    @Override // g8.s
    public int a() {
        return 2;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<e> kVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (q0.R0(this.a, this.b, this.d)) {
            this.a.d0(this.b.f(), this.b.j());
        }
        this.c.h();
        ArrayList arrayList = new ArrayList();
        while (this.a.a() >= 3) {
            g6.a aVarD = d(this.a, this.c);
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        kVar.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
