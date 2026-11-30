package o8;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.common.collect.v0;
import g8.e;
import g8.s;
import h6.b0;
import h6.c0;
import h6.k;
import h6.q0;
import h6.t;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements s {
    private final c0 a = new c0();
    private final c0 b = new c0();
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

        /* JADX INFO: renamed from: o8.a$b$a, reason: collision with other inner class name */
        private static final class C0275a {
            public int a;
            public int b;

            private C0275a() {
            }
        }

        private static int c(int[] iArr, int i) {
            return (i < 0 || i >= iArr.length) ? iArr[0] : iArr[i];
        }

        private static int d(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException e) {
                t.i("VobsubParser", "Parsing color failed", e);
                return 0;
            }
        }

        private boolean e(c0 c0Var) {
            int iQ = c0Var.Q();
            if (iQ == 255) {
                return false;
            }
            switch (iQ) {
                case 0:
                case 1:
                case 2:
                    return true;
                case 3:
                    return h(c0Var);
                case 4:
                    return f(c0Var);
                case 5:
                    return g(c0Var);
                case 6:
                    return i(c0Var);
                default:
                    t.h("VobsubParser", "Unrecognized command: " + iQ);
                    return false;
            }
        }

        private boolean f(c0 c0Var) {
            if (c0Var.a() < 2) {
                t.h("VobsubParser", "Incomplete alpha command");
                return false;
            }
            if (!this.c) {
                t.h("VobsubParser", "Ignoring alpha command before color command");
                return false;
            }
            int iQ = c0Var.Q();
            int iQ2 = c0Var.Q();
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

        private boolean g(c0 c0Var) {
            if (c0Var.a() < 6) {
                t.h("VobsubParser", "Incomplete area command");
                return false;
            }
            int iQ = c0Var.Q();
            int iQ2 = c0Var.Q();
            int i = (iQ << 4) | (iQ2 >> 4);
            int iQ3 = ((iQ2 & 15) << 8) | c0Var.Q();
            int iQ4 = c0Var.Q();
            int iQ5 = c0Var.Q();
            this.g = new Rect(i, (iQ4 << 4) | (iQ5 >> 4), iQ3 + 1, (c0Var.Q() | ((iQ5 & 15) << 8)) + 1);
            return true;
        }

        private boolean h(c0 c0Var) {
            if (c0Var.a() < 2) {
                t.h("VobsubParser", "Incomplete color command");
                return false;
            }
            int iQ = c0Var.Q();
            int iQ2 = c0Var.Q();
            this.a[3] = c(this.d, iQ >> 4);
            this.a[2] = c(this.d, iQ & 15);
            this.a[1] = c(this.d, iQ2 >> 4);
            this.a[0] = c(this.d, iQ2 & 15);
            this.c = true;
            return true;
        }

        private boolean i(c0 c0Var) {
            if (c0Var.a() < 4) {
                t.h("VobsubParser", "Incomplete offsets command");
                return false;
            }
            this.h = c0Var.Y();
            this.i = c0Var.Y();
            return true;
        }

        private boolean j(c0 c0Var, int i) {
            boolean z = false;
            if (c0Var.a() < 4) {
                return false;
            }
            int iG = c0Var.g();
            c0Var.g0(2);
            int iY = i + c0Var.Y();
            boolean zE = true;
            if (iY != iG && iY < c0Var.j()) {
                z = true;
            }
            int iJ = z ? iY : c0Var.j();
            while (c0Var.g() < iJ && zE) {
                zE = e(c0Var);
            }
            if (z) {
                c0Var.f0(iY);
            }
            return z;
        }

        private void l(b0 b0Var, boolean z, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i = !z ? 1 : 0;
            int i2 = i * iWidth;
            C0275a c0275a = new C0275a();
            while (true) {
                int i3 = 0;
                do {
                    m(b0Var, iWidth, c0275a);
                    int iMin = Math.min(c0275a.b, iWidth - i3);
                    if (iMin > 0) {
                        int i4 = i2 + iMin;
                        Arrays.fill(iArr, i2, i4, this.a[c0275a.a]);
                        i3 += iMin;
                        i2 = i4;
                    }
                } while (i3 < iWidth);
                i += 2;
                if (i >= iHeight) {
                    return;
                }
                i2 = i * iWidth;
                b0Var.c();
            }
        }

        private static void m(b0 b0Var, int i, C0275a c0275a) {
            int iH = 0;
            for (int i2 = 1; iH < i2 && i2 <= 64; i2 <<= 2) {
                if (b0Var.b() < 4) {
                    c0275a.a = -1;
                    c0275a.b = 0;
                    return;
                }
                iH = (iH << 4) | b0Var.h(4);
            }
            c0275a.a = iH & 3;
            if (iH >= 4) {
                i = iH >> 2;
            }
            c0275a.b = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(c0 c0Var) {
            if (this.d == null) {
                t.h("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (!this.b) {
                    t.h("VobsubParser", "Skipping SPU (no plane)");
                    return;
                }
                int iG = c0Var.g() - 2;
                c0Var.f0(c0Var.Y() + iG);
                while (j(c0Var, iG)) {
                }
            }
        }

        private static int p(int i, int i2) {
            return (i & 16777215) | ((i2 * 17) << 24);
        }

        public g6.a b(c0 c0Var) {
            Rect rect;
            if (this.d == null || !this.b || !this.c || (rect = this.g) == null || this.h == -1 || this.i == -1 || rect.width() < 2 || this.g.height() < 2) {
                return null;
            }
            Rect rect2 = this.g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            b0 b0Var = new b0();
            c0Var.f0(this.h);
            b0Var.m(c0Var);
            l(b0Var, true, rect2, iArr);
            c0Var.f0(this.i);
            b0Var.m(c0Var);
            l(b0Var, false, rect2, iArr);
            return new g6.a.b().f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).k(rect2.left / this.e).l(0).h(rect2.top / this.f, 0).i(0).n(rect2.width() / this.e).g(rect2.height() / this.f).a();
        }

        public void k(String str) {
            for (String str2 : q0.s1(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrS1 = q0.s1(str2.substring(9), ",");
                    this.d = new int[strArrS1.length];
                    for (int i = 0; i < strArrS1.length; i++) {
                        this.d[i] = d(strArrS1[i].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrS2 = q0.s1(str2.substring(6).trim(), "x");
                    if (strArrS2.length != 2) {
                        t.h("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                    } else {
                        try {
                            this.e = Integer.parseInt(strArrS2[0]);
                            this.f = Integer.parseInt(strArrS2[1]);
                            this.b = true;
                        } catch (RuntimeException e) {
                            t.i("VobsubParser", "Parsing IDX failed", e);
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

    private g6.a d() {
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (q0.R0(this.a, this.b, this.d)) {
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

    @Override // g8.s
    public int a() {
        return 2;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<e> kVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        g6.a aVarD = d();
        kVar.accept(new e(aVarD != null ? v0.z(aVarD) : v0.y(), -9223372036854775807L, 5000000L));
    }
}
