package e8;

import android.graphics.Bitmap;
import b8.e;
import b8.s;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import z5.e0;
import z5.m;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements s {
    private final e0 a = new e0();
    private final e0 b = new e0();
    private final C0161a c = new C0161a();
    private Inflater d;

    /* JADX INFO: renamed from: e8.a$a, reason: collision with other inner class name */
    private static final class C0161a {
        private final e0 a = new e0();
        private final int[] b = new int[256];
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(e0 e0Var, int i) {
            int iT;
            if (i < 4) {
                return;
            }
            e0Var.g0(3);
            int i2 = i - 4;
            if ((e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
                if (i2 < 7 || (iT = e0Var.T()) < 4) {
                    return;
                }
                this.h = e0Var.Y();
                this.i = e0Var.Y();
                this.a.b0(iT - 4);
                i2 = i - 11;
            }
            int iG = this.a.g();
            int iJ = this.a.j();
            if (iG >= iJ || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iJ - iG);
            e0Var.u(this.a.f(), iG, iMin);
            this.a.f0(iG + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(e0 e0Var, int i) {
            if (i < 19) {
                return;
            }
            this.d = e0Var.Y();
            this.e = e0Var.Y();
            e0Var.g0(11);
            this.f = e0Var.Y();
            this.g = e0Var.Y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(e0 e0Var, int i) {
            if (i % 5 != 2) {
                return;
            }
            e0Var.g0(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int iQ = e0Var.Q();
                int iQ2 = e0Var.Q();
                int iQ3 = e0Var.Q();
                int iQ4 = e0Var.Q();
                double d = iQ2;
                double d2 = iQ3 - 128;
                double d3 = iQ4 - 128;
                this.b[iQ] = (t0.o((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (e0Var.Q() << 24) | (t0.o((int) ((1.402d * d2) + d), 0, 255) << 16) | t0.o((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.c = true;
        }

        public y5.a d() {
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
                        Arrays.fill(iArr, i2, iQ, (iQ3 & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0 ? this.b[0] : this.b[this.a.Q()]);
                    }
                }
                i2 = iQ;
            }
            return new y5.a.b().f(Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888)).k(this.f / this.d).l(0).h(this.g / this.e, 0).i(0).n(this.h / this.d).g(this.i / this.e).a();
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

    private static y5.a d(e0 e0Var, C0161a c0161a) {
        int iJ = e0Var.j();
        int iQ = e0Var.Q();
        int iY = e0Var.Y();
        int iG = e0Var.g() + iY;
        y5.a aVarD = null;
        if (iG > iJ) {
            e0Var.f0(iJ);
            return null;
        }
        if (iQ != 128) {
            switch (iQ) {
                case 20:
                    c0161a.g(e0Var, iY);
                    break;
                case 21:
                    c0161a.e(e0Var, iY);
                    break;
                case 22:
                    c0161a.f(e0Var, iY);
                    break;
            }
        } else {
            aVarD = c0161a.d();
            c0161a.h();
        }
        e0Var.f0(iG);
        return aVarD;
    }

    @Override // b8.s
    public void a(byte[] bArr, int i, int i2, s.b bVar, m<e> mVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (t0.R0(this.a, this.b, this.d)) {
            this.a.d0(this.b.f(), this.b.j());
        }
        this.c.h();
        ArrayList arrayList = new ArrayList();
        while (this.a.a() >= 3) {
            y5.a aVarD = d(this.a, this.c);
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        mVar.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // b8.s
    public int b() {
        return 2;
    }
}
