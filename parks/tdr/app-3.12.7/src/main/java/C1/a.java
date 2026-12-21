package C1;

import A1.r;
import M0.G;
import M0.InterfaceC1472g;
import M0.m;
import M0.u;
import M0.v;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: DvbParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f819h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f820i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f821j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0015a f826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f828g;

    /* JADX INFO: renamed from: C1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DvbParser.java */
    private static final class C0015a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f832d;

        public C0015a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f829a = i10;
            this.f830b = iArr;
            this.f831c = iArr2;
            this.f832d = iArr3;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f838f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f833a = i10;
            this.f834b = i11;
            this.f835c = i12;
            this.f836d = i13;
            this.f837e = i14;
            this.f838f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f842d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f839a = i10;
            this.f840b = z10;
            this.f841c = bArr;
            this.f842d = bArr2;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f846d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f843a = i10;
            this.f844b = i11;
            this.f845c = i12;
            this.f846d = sparseArray;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f848b;

        public e(int i10, int i11) {
            this.f847a = i10;
            this.f848b = i11;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f853e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f854f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f855g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f856h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f857i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f858j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f859k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f849a = i10;
            this.f850b = z10;
            this.f851c = i11;
            this.f852d = i12;
            this.f853e = i13;
            this.f854f = i14;
            this.f855g = i15;
            this.f856h = i16;
            this.f857i = i17;
            this.f858j = i18;
            this.f859k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.f859k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f859k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f863d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f864e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f865f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f860a = i10;
            this.f861b = i11;
            this.f862c = i12;
            this.f863d = i13;
            this.f864e = i14;
            this.f865f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f868c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<C0015a> f869d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f870e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<C0015a> f871f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f872g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f873h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f874i;

        public h(int i10, int i11) {
            this.f866a = i10;
            this.f867b = i11;
        }

        public void a() {
            this.f868c.clear();
            this.f869d.clear();
            this.f870e.clear();
            this.f871f.clear();
            this.f872g.clear();
            this.f873h = null;
            this.f874i = null;
        }
    }

    public a(List<byte[]> list) {
        v vVar = new v(list.get(0));
        int iN = vVar.N();
        int iN2 = vVar.N();
        Paint paint = new Paint();
        this.f822a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f823b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f824c = new Canvas();
        this.f825d = new b(719, 575, 0, 719, 0, 575);
        this.f826e = new C0015a(0, g(), h(), i());
        this.f827f = new h(iN, iN2);
    }

    private static byte[] a(int i10, int i11, u uVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) uVar.h(i11);
        }
        return bArr;
    }

    private static int[] g() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] h() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = j(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = j(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] i() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = j(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = j(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = j(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = j(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = j(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int j(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int k(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = uVar.h(2);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (uVar.g()) {
                    iH = uVar.h(3) + 3;
                    iH2 = uVar.h(2);
                } else {
                    if (uVar.g()) {
                        i12 = 1;
                    } else {
                        int iH4 = uVar.h(2);
                        if (iH4 == 0) {
                            z10 = true;
                        } else if (iH4 == 1) {
                            i12 = 2;
                        } else if (iH4 == 2) {
                            iH = uVar.h(4) + 12;
                            iH2 = uVar.h(2);
                        } else if (iH4 != 3) {
                            z10 = z10;
                        } else {
                            iH = uVar.h(8) + 29;
                            iH2 = uVar.h(2);
                        }
                        iH3 = 0;
                        i12 = 0;
                    }
                    iH3 = 0;
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int l(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = uVar.h(4);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (uVar.g()) {
                if (uVar.g()) {
                    int iH4 = uVar.h(2);
                    if (iH4 == 0) {
                        i12 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i12 = 2;
                        z10 = z10;
                    } else if (iH4 == 2) {
                        iH = uVar.h(4) + 9;
                        iH2 = uVar.h(4);
                    } else if (iH4 != 3) {
                        z10 = z10;
                        iH3 = 0;
                        i12 = 0;
                    } else {
                        iH = uVar.h(8) + 25;
                        iH2 = uVar.h(4);
                    }
                } else {
                    iH = uVar.h(2) + 4;
                    iH2 = uVar.h(4);
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            } else {
                int iH5 = uVar.h(3);
                if (iH5 != 0) {
                    i12 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z10 = true;
                    iH3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int m(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iH;
        boolean z11 = false;
        while (true) {
            int iH2 = uVar.h(8);
            if (iH2 != 0) {
                z10 = z11;
                iH = 1;
            } else if (uVar.g()) {
                z10 = z11;
                iH = uVar.h(7);
                iH2 = uVar.h(8);
            } else {
                int iH3 = uVar.h(7);
                if (iH3 != 0) {
                    z10 = z11;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z10 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i10, i11, i10 + iH, 1 + i11, paint);
            }
            i10 += iH;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static void n(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        u uVar = new u(bArr);
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        int iK = i11;
        int i13 = i12;
        byte[] bArrA3 = null;
        while (uVar.b() != 0) {
            int iH = uVar.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrA2 == null ? f819h : bArrA2;
                            } else {
                                bArr2 = null;
                            }
                            iK = k(uVar, iArr2, bArr2, iK, i13, paint2, canvas2);
                            uVar.c();
                        } else {
                            bArr3 = bArrA3 == null ? f820i : bArrA3;
                        }
                        bArr2 = bArr3;
                        iK = k(uVar, iArr2, bArr2, iK, i13, paint2, canvas2);
                        uVar.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iK = l(uVar, iArr2, i10 == 3 ? bArrA == null ? f821j : bArrA : null, iK, i13, paint2, canvas2);
                        uVar.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iK = m(uVar, iArr2, null, iK, i13, paint2, canvas2);
                        break;
                    default:
                        switch (iH) {
                            case 32:
                                bArrA2 = a(4, 4, uVar);
                                break;
                            case 33:
                                bArrA3 = a(4, 8, uVar);
                                break;
                            case 34:
                                bArrA = a(16, 8, uVar);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i13 += 2;
                iK = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void o(c cVar, C0015a c0015a, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = c0015a.f832d;
        } else {
            iArr = i10 == 2 ? c0015a.f831c : c0015a.f830b;
        }
        int[] iArr2 = iArr;
        n(cVar.f841c, iArr2, i10, i11, i12, paint, canvas);
        n(cVar.f842d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    private A1.e p(u uVar) {
        int i10;
        while (uVar.b() >= 48 && uVar.h(8) == 15) {
            v(uVar, this.f827f);
        }
        h hVar = this.f827f;
        d dVar = hVar.f874i;
        if (dVar == null) {
            return new A1.e(AbstractC5173t.B(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f873h;
        if (bVar == null) {
            bVar = this.f825d;
        }
        Bitmap bitmap = this.f828g;
        if (bitmap == null || bVar.f833a + 1 != bitmap.getWidth() || bVar.f834b + 1 != this.f828g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f833a + 1, bVar.f834b + 1, Bitmap.Config.ARGB_8888);
            this.f828g = bitmapCreateBitmap;
            this.f824c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.f846d;
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            this.f824c.save();
            e eVarValueAt = sparseArray.valueAt(i11);
            f fVar = this.f827f.f868c.get(sparseArray.keyAt(i11));
            int i12 = eVarValueAt.f847a + bVar.f835c;
            int i13 = eVarValueAt.f848b + bVar.f837e;
            this.f824c.clipRect(i12, i13, Math.min(fVar.f851c + i12, bVar.f836d), Math.min(fVar.f852d + i13, bVar.f838f));
            C0015a c0015a = this.f827f.f869d.get(fVar.f855g);
            if (c0015a == null && (c0015a = this.f827f.f871f.get(fVar.f855g)) == null) {
                c0015a = this.f826e;
            }
            C0015a c0015a2 = c0015a;
            SparseArray<g> sparseArray2 = fVar.f859k;
            int i14 = 0;
            while (i14 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i14);
                g gVarValueAt = sparseArray2.valueAt(i14);
                c cVar = this.f827f.f870e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f827f.f872g.get(iKeyAt);
                }
                if (cVar != null) {
                    o(cVar, c0015a2, fVar.f854f, gVarValueAt.f862c + i12, gVarValueAt.f863d + i13, cVar.f840b ? null : this.f822a, this.f824c);
                }
                i14++;
                sparseArray = sparseArray;
            }
            SparseArray<e> sparseArray3 = sparseArray;
            if (fVar.f850b) {
                int i15 = fVar.f854f;
                if (i15 == 3) {
                    i10 = c0015a2.f832d[fVar.f856h];
                } else {
                    i10 = i15 == 2 ? c0015a2.f831c[fVar.f857i] : c0015a2.f830b[fVar.f858j];
                }
                this.f823b.setColor(i10);
                this.f824c.drawRect(i12, i13, fVar.f851c + i12, fVar.f852d + i13, this.f823b);
            }
            arrayList.add(new L0.a.b().f(Bitmap.createBitmap(this.f828g, i12, i13, fVar.f851c, fVar.f852d)).k(i12 / bVar.f833a).l(0).h(i13 / bVar.f834b, 0).i(0).n(fVar.f851c / bVar.f833a).g(fVar.f852d / bVar.f834b).a());
            this.f824c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f824c.restore();
            i11++;
            sparseArray = sparseArray3;
        }
        return new A1.e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0015a q(u uVar, int i10) {
        int[] iArr;
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = uVar.h(8);
        uVar.r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrG = g();
        int[] iArrH = h();
        int[] iArrI = i();
        while (i14 > 0) {
            int iH6 = uVar.h(i12);
            int iH7 = uVar.h(i12);
            if ((iH7 & 128) != 0) {
                iArr = iArrG;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrH : iArrI;
            }
            if ((iH7 & 1) != 0) {
                iH3 = uVar.h(i12);
                iH4 = uVar.h(i12);
                iH = uVar.h(i12);
                iH2 = uVar.h(i12);
                i11 = i14 - 6;
            } else {
                int iH8 = uVar.h(6) << i13;
                int iH9 = uVar.h(4) << 4;
                iH = uVar.h(4) << 4;
                i11 = i14 - 4;
                iH2 = uVar.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d10 = iH3;
            double d11 = iH4 - 128;
            double d12 = iH - 128;
            iArr[iH6] = j((byte) (255 - (iH2 & 255)), G.o((int) (d10 + (1.402d * d11)), 0, 255), G.o((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), G.o((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new C0015a(iH5, iArrG, iArrH, iArrI);
    }

    private static b r(u uVar) {
        int i10;
        int i11;
        int i12;
        int iH;
        uVar.r(4);
        boolean zG = uVar.g();
        uVar.r(3);
        int iH2 = uVar.h(16);
        int iH3 = uVar.h(16);
        if (zG) {
            int iH4 = uVar.h(16);
            int iH5 = uVar.h(16);
            int iH6 = uVar.h(16);
            iH = uVar.h(16);
            i12 = iH5;
            i11 = iH6;
            i10 = iH4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i10, i12, i11, iH);
    }

    private static c s(u uVar) {
        byte[] bArr;
        int iH = uVar.h(16);
        uVar.r(4);
        int iH2 = uVar.h(2);
        boolean zG = uVar.g();
        uVar.r(1);
        byte[] bArr2 = G.f7404f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = uVar.h(16);
                int iH4 = uVar.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    uVar.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    uVar.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        uVar.r(uVar.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d t(u uVar, int i10) {
        int iH = uVar.h(8);
        int iH2 = uVar.h(4);
        int iH3 = uVar.h(2);
        uVar.r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = uVar.h(8);
            uVar.r(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(uVar.h(16), uVar.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f u(u uVar, int i10) {
        int i11;
        int iH;
        int iH2;
        char c10;
        int iH3 = uVar.h(8);
        int i12 = 4;
        uVar.r(4);
        boolean zG = uVar.g();
        uVar.r(3);
        int i13 = 16;
        int iH4 = uVar.h(16);
        int iH5 = uVar.h(16);
        int iH6 = uVar.h(3);
        int iH7 = uVar.h(3);
        int i14 = 2;
        uVar.r(2);
        int iH8 = uVar.h(8);
        int iH9 = uVar.h(8);
        int iH10 = uVar.h(4);
        int iH11 = uVar.h(2);
        uVar.r(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iH12 = uVar.h(i13);
            int iH13 = uVar.h(i14);
            int iH14 = uVar.h(i14);
            int iH15 = uVar.h(12);
            uVar.r(i12);
            int iH16 = uVar.h(12);
            int i16 = i15 - 6;
            if (iH13 != 1) {
                i11 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iH2 = uVar.h(8);
            iH = uVar.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void v(u uVar, h hVar) {
        f fVar;
        int iH = uVar.h(8);
        int iH2 = uVar.h(16);
        int iH3 = uVar.h(16);
        int iD = uVar.d() + iH3;
        if (iH3 * 8 > uVar.b()) {
            m.h("DvbParser", "Data field length exceeds limit");
            uVar.r(uVar.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f866a) {
                    d dVar = hVar.f874i;
                    d dVarT = t(uVar, iH3);
                    if (dVarT.f845c != 0) {
                        hVar.f874i = dVarT;
                        hVar.f868c.clear();
                        hVar.f869d.clear();
                        hVar.f870e.clear();
                    } else if (dVar != null && dVar.f844b != dVarT.f844b) {
                        hVar.f874i = dVarT;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f874i;
                if (iH2 == hVar.f866a && dVar2 != null) {
                    f fVarU = u(uVar, iH3);
                    if (dVar2.f845c == 0 && (fVar = hVar.f868c.get(fVarU.f849a)) != null) {
                        fVarU.a(fVar);
                    }
                    hVar.f868c.put(fVarU.f849a, fVarU);
                }
                break;
            case 18:
                if (iH2 == hVar.f866a) {
                    C0015a c0015aQ = q(uVar, iH3);
                    hVar.f869d.put(c0015aQ.f829a, c0015aQ);
                } else if (iH2 == hVar.f867b) {
                    C0015a c0015aQ2 = q(uVar, iH3);
                    hVar.f871f.put(c0015aQ2.f829a, c0015aQ2);
                }
                break;
            case 19:
                if (iH2 == hVar.f866a) {
                    c cVarS = s(uVar);
                    hVar.f870e.put(cVarS.f839a, cVarS);
                } else if (iH2 == hVar.f867b) {
                    c cVarS2 = s(uVar);
                    hVar.f872g.put(cVarS2.f839a, cVarS2);
                }
                break;
            case 20:
                if (iH2 == hVar.f866a) {
                    hVar.f873h = r(uVar);
                }
                break;
        }
        uVar.s(iD - uVar.d());
    }

    @Override // A1.r
    public void b() {
        this.f827f.a();
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<A1.e> interfaceC1472g) {
        u uVar = new u(bArr, i11 + i10);
        uVar.p(i10);
        interfaceC1472g.accept(p(uVar));
    }

    @Override // A1.r
    public int f() {
        return 2;
    }
}
