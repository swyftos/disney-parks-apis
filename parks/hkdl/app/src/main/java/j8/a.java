package j8;

import android.graphics.Bitmap;
import android.graphics.Rect;
import b8.e;
import b8.s;
import com.google.common.collect.j0;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import z5.d0;
import z5.e0;
import z5.m;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements s {
    private final e0 a = new e0();
    private final e0 b = new e0();
    private final b c;
    private Inflater d;

    private static final class b {
        private boolean b;
        private boolean c;
        private int[] d;
        private int e;
        private int f;
        private Rect g;
        private final int[] a = new int[4];
        private int h = -1;
        private int i = -1;

        /* JADX INFO: renamed from: j8.a$b$a, reason: collision with other inner class name */
        private static final class C0190a {
            public int a;
            public int b;

            private C0190a() {
            }
        }

        private static int c(int[] iArr, int i) {
            return (i < 0 || i >= iArr.length) ? iArr[0] : iArr[i];
        }

        private static int d(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException e) {
                v.i("VobsubParser", "Parsing color failed", e);
                return 0;
            }
        }

        private boolean e(e0 e0Var) {
            int iQ = e0Var.Q();
            if (iQ == 255) {
                return false;
            }
            switch (iQ) {
                case 0:
                case 1:
                case 2:
                    return true;
                case 3:
                    return h(e0Var);
                case 4:
                    return f(e0Var);
                case 5:
                    return g(e0Var);
                case 6:
                    return i(e0Var);
                default:
                    v.h("VobsubParser", "Unrecognized command: " + iQ);
                    return false;
            }
        }

        private boolean f(e0 e0Var) {
            if (e0Var.a() < 2) {
                v.h("VobsubParser", "Incomplete alpha command");
                return false;
            }
            if (!this.c) {
                v.h("VobsubParser", "Ignoring alpha command before color command");
                return false;
            }
            int iQ = e0Var.Q();
            int iQ2 = e0Var.Q();
            int[] iArr = this.a;
            iArr[3] = p(iArr[3], iQ >> 4);
            int[] iArr2 = this.a;
            iArr2[2] = p(iArr2[2], iQ & 15);
            int[] iArr3 = this.a;
            iArr3[1] = p(iArr3[1], iQ2 >> 4);
            int[] iArr4 = this.a;
            iArr4[0] = p(iArr4[0], iQ2 & 15);
            return true;
        }

        private boolean g(e0 e0Var) {
            if (e0Var.a() < 6) {
                v.h("VobsubParser", "Incomplete area command");
                return false;
            }
            int iQ = e0Var.Q();
            int iQ2 = e0Var.Q();
            int i = (iQ << 4) | (iQ2 >> 4);
            int iQ3 = ((iQ2 & 15) << 8) | e0Var.Q();
            int iQ4 = e0Var.Q();
            int iQ5 = e0Var.Q();
            this.g = new Rect(i, (iQ4 << 4) | (iQ5 >> 4), iQ3 + 1, (e0Var.Q() | ((iQ5 & 15) << 8)) + 1);
            return true;
        }

        private boolean h(e0 e0Var) {
            if (e0Var.a() < 2) {
                v.h("VobsubParser", "Incomplete color command");
                return false;
            }
            int iQ = e0Var.Q();
            int iQ2 = e0Var.Q();
            this.a[3] = c(this.d, iQ >> 4);
            this.a[2] = c(this.d, iQ & 15);
            this.a[1] = c(this.d, iQ2 >> 4);
            this.a[0] = c(this.d, iQ2 & 15);
            this.c = true;
            return true;
        }

        private boolean i(e0 e0Var) {
            if (e0Var.a() < 4) {
                v.h("VobsubParser", "Incomplete offsets command");
                return false;
            }
            this.h = e0Var.Y();
            this.i = e0Var.Y();
            return true;
        }

        private boolean j(e0 e0Var, int i) {
            boolean z = false;
            if (e0Var.a() < 4) {
                return false;
            }
            int iG = e0Var.g();
            e0Var.g0(2);
            int iY = i + e0Var.Y();
            boolean zE = true;
            if (iY != iG && iY < e0Var.j()) {
                z = true;
            }
            int iJ = z ? iY : e0Var.j();
            while (e0Var.g() < iJ && zE) {
                zE = e(e0Var);
            }
            if (z) {
                e0Var.f0(iY);
            }
            return z;
        }

        private void l(d0 d0Var, boolean z, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i = !z ? 1 : 0;
            int i2 = i * iWidth;
            C0190a c0190a = new C0190a();
            while (true) {
                int i3 = 0;
                do {
                    m(d0Var, iWidth, c0190a);
                    int iMin = Math.min(c0190a.b, iWidth - i3);
                    if (iMin > 0) {
                        int i4 = i2 + iMin;
                        Arrays.fill(iArr, i2, i4, this.a[c0190a.a]);
                        i3 += iMin;
                        i2 = i4;
                    }
                } while (i3 < iWidth);
                i += 2;
                if (i >= iHeight) {
                    return;
                }
                i2 = i * iWidth;
                d0Var.c();
            }
        }

        private static void m(d0 d0Var, int i, C0190a c0190a) {
            int iH = 0;
            for (int i2 = 1; iH < i2 && i2 <= 64; i2 <<= 2) {
                if (d0Var.b() < 4) {
                    c0190a.a = -1;
                    c0190a.b = 0;
                    return;
                }
                iH = (iH << 4) | d0Var.h(4);
            }
            c0190a.a = iH & 3;
            if (iH >= 4) {
                i = iH >> 2;
            }
            c0190a.b = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(e0 e0Var) {
            if (this.d == null) {
                v.h("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (!this.b) {
                    v.h("VobsubParser", "Skipping SPU (no plane)");
                    return;
                }
                int iG = e0Var.g() - 2;
                e0Var.f0(e0Var.Y() + iG);
                while (j(e0Var, iG)) {
                }
            }
        }

        private static int p(int i, int i2) {
            return (i & 16777215) | ((i2 * 17) << 24);
        }

        public y5.a b(e0 e0Var) {
            Rect rect;
            if (this.d == null || !this.b || !this.c || (rect = this.g) == null || this.h == -1 || this.i == -1 || rect.width() < 2 || this.g.height() < 2) {
                return null;
            }
            Rect rect2 = this.g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            d0 d0Var = new d0();
            e0Var.f0(this.h);
            d0Var.m(e0Var);
            l(d0Var, true, rect2, iArr);
            e0Var.f0(this.i);
            d0Var.m(e0Var);
            l(d0Var, false, rect2, iArr);
            return new y5.a.b().f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).k(rect2.left / this.e).l(0).h(rect2.top / this.f, 0).i(0).n(rect2.width() / this.e).g(rect2.height() / this.f).a();
        }

        public void k(String str) {
            for (String str2 : t0.v1(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrV1 = t0.v1(str2.substring(9), ",");
                    this.d = new int[strArrV1.length];
                    for (int i = 0; i < strArrV1.length; i++) {
                        this.d[i] = d(strArrV1[i].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrV2 = t0.v1(str2.substring(6).trim(), "x");
                    if (strArrV2.length != 2) {
                        v.h("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                    } else {
                        try {
                            this.e = Integer.parseInt(strArrV2[0]);
                            this.f = Integer.parseInt(strArrV2[1]);
                            this.b = true;
                        } catch (RuntimeException e) {
                            v.i("VobsubParser", "Parsing IDX failed", e);
                        }
                    }
                }
            }
        }

        public void o() {
            this.c = false;
            this.g = null;
            this.h = -1;
            this.i = -1;
        }
    }

    public a(List<byte[]> list) {
        b bVar = new b();
        this.c = bVar;
        bVar.k(new String(list.get(0), StandardCharsets.UTF_8));
    }

    private y5.a d() {
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (t0.R0(this.a, this.b, this.d)) {
            this.a.d0(this.b.f(), this.b.j());
        }
        this.c.o();
        int iA = this.a.a();
        if (iA < 2 || this.a.Y() != iA) {
            return null;
        }
        this.c.n(this.a);
        return this.c.b(this.a);
    }

    @Override // b8.s
    public void a(byte[] bArr, int i, int i2, s.b bVar, m<e> mVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        y5.a aVarD = d();
        mVar.accept(new e(aVarD != null ? j0.x(aVarD) : j0.w(), -9223372036854775807L, 5000000L));
    }

    @Override // b8.s
    public int b() {
        return 2;
    }
}
