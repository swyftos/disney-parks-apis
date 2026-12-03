package E1;

import B1.e;
import B1.r;
import N0.G;
import N0.InterfaceC0580g;
import N0.v;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: PgsParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f801a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f802b = new v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0016a f803c = new C0016a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f804d;

    /* JADX INFO: renamed from: E1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsParser.java */
    private static final class C0016a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f805a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f806b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f813i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(v vVar, int i5) {
            int iK;
            if (i5 < 4) {
                return;
            }
            vVar.V(3);
            int i6 = i5 - 4;
            if ((vVar.H() & 128) != 0) {
                if (i6 < 7 || (iK = vVar.K()) < 4) {
                    return;
                }
                this.f812h = vVar.N();
                this.f813i = vVar.N();
                this.f805a.Q(iK - 4);
                i6 = i5 - 11;
            }
            int iF = this.f805a.f();
            int iG = this.f805a.g();
            if (iF >= iG || i6 <= 0) {
                return;
            }
            int iMin = Math.min(i6, iG - iF);
            vVar.l(this.f805a.e(), iF, iMin);
            this.f805a.U(iF + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(v vVar, int i5) {
            if (i5 < 19) {
                return;
            }
            this.f808d = vVar.N();
            this.f809e = vVar.N();
            vVar.V(11);
            this.f810f = vVar.N();
            this.f811g = vVar.N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(v vVar, int i5) {
            if (i5 % 5 != 2) {
                return;
            }
            vVar.V(2);
            Arrays.fill(this.f806b, 0);
            int i6 = i5 / 5;
            for (int i7 = 0; i7 < i6; i7++) {
                int iH = vVar.H();
                int iH2 = vVar.H();
                int iH3 = vVar.H();
                int iH4 = vVar.H();
                double d5 = iH2;
                double d6 = iH3 - 128;
                double d7 = iH4 - 128;
                this.f806b[iH] = (G.o((int) ((d5 - (0.34414d * d7)) - (d6 * 0.71414d)), 0, 255) << 8) | (vVar.H() << 24) | (G.o((int) ((1.402d * d6) + d5), 0, 255) << 16) | G.o((int) (d5 + (d7 * 1.772d)), 0, 255);
            }
            this.f807c = true;
        }

        public M0.a d() {
            int iH;
            if (this.f808d == 0 || this.f809e == 0 || this.f812h == 0 || this.f813i == 0 || this.f805a.g() == 0 || this.f805a.f() != this.f805a.g() || !this.f807c) {
                return null;
            }
            this.f805a.U(0);
            int i5 = this.f812h * this.f813i;
            int[] iArr = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int iH2 = this.f805a.H();
                if (iH2 != 0) {
                    iH = i6 + 1;
                    iArr[i6] = this.f806b[iH2];
                } else {
                    int iH3 = this.f805a.H();
                    if (iH3 != 0) {
                        iH = ((iH3 & 64) == 0 ? iH3 & 63 : ((iH3 & 63) << 8) | this.f805a.H()) + i6;
                        Arrays.fill(iArr, i6, iH, (iH3 & 128) == 0 ? this.f806b[0] : this.f806b[this.f805a.H()]);
                    }
                }
                i6 = iH;
            }
            return new M0.a.b().f(Bitmap.createBitmap(iArr, this.f812h, this.f813i, Bitmap.Config.ARGB_8888)).k(this.f810f / this.f808d).l(0).h(this.f811g / this.f809e, 0).i(0).n(this.f812h / this.f808d).g(this.f813i / this.f809e).a();
        }

        public void h() {
            this.f808d = 0;
            this.f809e = 0;
            this.f810f = 0;
            this.f811g = 0;
            this.f812h = 0;
            this.f813i = 0;
            this.f805a.Q(0);
            this.f807c = false;
        }
    }

    private void a(v vVar) {
        if (vVar.a() <= 0 || vVar.j() != 120) {
            return;
        }
        if (this.f804d == null) {
            this.f804d = new Inflater();
        }
        if (G.x0(vVar, this.f802b, this.f804d)) {
            vVar.S(this.f802b.e(), this.f802b.g());
        }
    }

    private static M0.a b(v vVar, C0016a c0016a) {
        int iG = vVar.g();
        int iH = vVar.H();
        int iN = vVar.N();
        int iF = vVar.f() + iN;
        M0.a aVarD = null;
        if (iF > iG) {
            vVar.U(iG);
            return null;
        }
        if (iH != 128) {
            switch (iH) {
                case 20:
                    c0016a.g(vVar, iN);
                    break;
                case 21:
                    c0016a.e(vVar, iN);
                    break;
                case 22:
                    c0016a.f(vVar, iN);
                    break;
            }
        } else {
            aVarD = c0016a.d();
            c0016a.h();
        }
        vVar.U(iF);
        return aVarD;
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<e> interfaceC0580g) {
        this.f801a.S(bArr, i6 + i5);
        this.f801a.U(i5);
        a(this.f801a);
        this.f803c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f801a.a() >= 3) {
            M0.a aVarB = b(this.f801a, this.f803c);
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        interfaceC0580g.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // B1.r
    public int g() {
        return 2;
    }
}
