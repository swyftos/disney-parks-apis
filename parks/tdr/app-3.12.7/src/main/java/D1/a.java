package D1;

import A1.e;
import A1.r;
import M0.G;
import M0.InterfaceC1472g;
import M0.v;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: PgsParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1437a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f1438b = new v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0022a f1439c = new C0022a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f1440d;

    /* JADX INFO: renamed from: D1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsParser.java */
    private static final class C0022a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f1441a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1442b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1447g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1448h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1449i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(v vVar, int i10) {
            int iK;
            if (i10 < 4) {
                return;
            }
            vVar.V(3);
            int i11 = i10 - 4;
            if ((vVar.H() & 128) != 0) {
                if (i11 < 7 || (iK = vVar.K()) < 4) {
                    return;
                }
                this.f1448h = vVar.N();
                this.f1449i = vVar.N();
                this.f1441a.Q(iK - 4);
                i11 = i10 - 11;
            }
            int iF = this.f1441a.f();
            int iG = this.f1441a.g();
            if (iF >= iG || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iG - iF);
            vVar.l(this.f1441a.e(), iF, iMin);
            this.f1441a.U(iF + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(v vVar, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f1444d = vVar.N();
            this.f1445e = vVar.N();
            vVar.V(11);
            this.f1446f = vVar.N();
            this.f1447g = vVar.N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(v vVar, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            vVar.V(2);
            Arrays.fill(this.f1442b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iH = vVar.H();
                int iH2 = vVar.H();
                int iH3 = vVar.H();
                int iH4 = vVar.H();
                double d10 = iH2;
                double d11 = iH3 - 128;
                double d12 = iH4 - 128;
                this.f1442b[iH] = (G.o((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (vVar.H() << 24) | (G.o((int) ((1.402d * d11) + d10), 0, 255) << 16) | G.o((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f1443c = true;
        }

        public L0.a d() {
            int iH;
            if (this.f1444d == 0 || this.f1445e == 0 || this.f1448h == 0 || this.f1449i == 0 || this.f1441a.g() == 0 || this.f1441a.f() != this.f1441a.g() || !this.f1443c) {
                return null;
            }
            this.f1441a.U(0);
            int i10 = this.f1448h * this.f1449i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iH2 = this.f1441a.H();
                if (iH2 != 0) {
                    iH = i11 + 1;
                    iArr[i11] = this.f1442b[iH2];
                } else {
                    int iH3 = this.f1441a.H();
                    if (iH3 != 0) {
                        iH = ((iH3 & 64) == 0 ? iH3 & 63 : ((iH3 & 63) << 8) | this.f1441a.H()) + i11;
                        Arrays.fill(iArr, i11, iH, (iH3 & 128) == 0 ? this.f1442b[0] : this.f1442b[this.f1441a.H()]);
                    }
                }
                i11 = iH;
            }
            return new L0.a.b().f(Bitmap.createBitmap(iArr, this.f1448h, this.f1449i, Bitmap.Config.ARGB_8888)).k(this.f1446f / this.f1444d).l(0).h(this.f1447g / this.f1445e, 0).i(0).n(this.f1448h / this.f1444d).g(this.f1449i / this.f1445e).a();
        }

        public void h() {
            this.f1444d = 0;
            this.f1445e = 0;
            this.f1446f = 0;
            this.f1447g = 0;
            this.f1448h = 0;
            this.f1449i = 0;
            this.f1441a.Q(0);
            this.f1443c = false;
        }
    }

    private void a(v vVar) {
        if (vVar.a() <= 0 || vVar.j() != 120) {
            return;
        }
        if (this.f1440d == null) {
            this.f1440d = new Inflater();
        }
        if (G.x0(vVar, this.f1438b, this.f1440d)) {
            vVar.S(this.f1438b.e(), this.f1438b.g());
        }
    }

    private static L0.a g(v vVar, C0022a c0022a) {
        int iG = vVar.g();
        int iH = vVar.H();
        int iN = vVar.N();
        int iF = vVar.f() + iN;
        L0.a aVarD = null;
        if (iF > iG) {
            vVar.U(iG);
            return null;
        }
        if (iH != 128) {
            switch (iH) {
                case 20:
                    c0022a.g(vVar, iN);
                    break;
                case 21:
                    c0022a.e(vVar, iN);
                    break;
                case 22:
                    c0022a.f(vVar, iN);
                    break;
            }
        } else {
            aVarD = c0022a.d();
            c0022a.h();
        }
        vVar.U(iF);
        return aVarD;
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<e> interfaceC1472g) {
        this.f1437a.S(bArr, i11 + i10);
        this.f1437a.U(i10);
        a(this.f1437a);
        this.f1439c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f1437a.a() >= 3) {
            L0.a aVarG = g(this.f1437a, this.f1439c);
            if (aVarG != null) {
                arrayList.add(aVarG);
            }
        }
        interfaceC1472g.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // A1.r
    public int f() {
        return 2;
    }
}
