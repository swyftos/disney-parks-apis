package D1;

import B1.r;
import N0.G;
import N0.InterfaceC0580g;
import N0.m;
import N0.u;
import N0.v;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import v5.t;

/* JADX INFO: compiled from: DvbParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f600h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f601i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f602j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0010a f607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f609g;

    /* JADX INFO: renamed from: D1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DvbParser.java */
    private static final class C0010a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f613d;

        public C0010a(int i5, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f610a = i5;
            this.f611b = iArr;
            this.f612c = iArr2;
            this.f613d = iArr3;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f619f;

        public b(int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f614a = i5;
            this.f615b = i6;
            this.f616c = i7;
            this.f617d = i8;
            this.f618e = i9;
            this.f619f = i10;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f623d;

        public c(int i5, boolean z4, byte[] bArr, byte[] bArr2) {
            this.f620a = i5;
            this.f621b = z4;
            this.f622c = bArr;
            this.f623d = bArr2;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f627d;

        public d(int i5, int i6, int i7, SparseArray<e> sparseArray) {
            this.f624a = i5;
            this.f625b = i6;
            this.f626c = i7;
            this.f627d = sparseArray;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f629b;

        public e(int i5, int i6) {
            this.f628a = i5;
            this.f629b = i6;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f634e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f635f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f636g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f637h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f638i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f639j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f640k;

        public f(int i5, boolean z4, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, SparseArray<g> sparseArray) {
            this.f630a = i5;
            this.f631b = z4;
            this.f632c = i6;
            this.f633d = i7;
            this.f634e = i8;
            this.f635f = i9;
            this.f636g = i10;
            this.f637h = i11;
            this.f638i = i12;
            this.f639j = i13;
            this.f640k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.f640k;
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                this.f640k.put(sparseArray.keyAt(i5), sparseArray.valueAt(i5));
            }
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f646f;

        public g(int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f641a = i5;
            this.f642b = i6;
            this.f643c = i7;
            this.f644d = i8;
            this.f645e = i9;
            this.f646f = i10;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f649c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<C0010a> f650d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f651e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<C0010a> f652f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f653g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f654h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f655i;

        public h(int i5, int i6) {
            this.f647a = i5;
            this.f648b = i6;
        }

        public void a() {
            this.f649c.clear();
            this.f650d.clear();
            this.f651e.clear();
            this.f652f.clear();
            this.f653g.clear();
            this.f654h = null;
            this.f655i = null;
        }
    }

    public a(List<byte[]> list) {
        v vVar = new v(list.get(0));
        int iN = vVar.N();
        int iN2 = vVar.N();
        Paint paint = new Paint();
        this.f603a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f604b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f605c = new Canvas();
        this.f606d = new b(719, 575, 0, 719, 0, 575);
        this.f607e = new C0010a(0, b(), h(), i());
        this.f608f = new h(iN, iN2);
    }

    private static byte[] a(int i5, int i6, u uVar) {
        byte[] bArr = new byte[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            bArr[i7] = (byte) uVar.h(i6);
        }
        return bArr;
    }

    private static int[] b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] h() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i5 = 1; i5 < 16; i5++) {
            if (i5 < 8) {
                iArr[i5] = j(255, (i5 & 1) != 0 ? 255 : 0, (i5 & 2) != 0 ? 255 : 0, (i5 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i5] = j(255, (i5 & 1) != 0 ? 127 : 0, (i5 & 2) != 0 ? 127 : 0, (i5 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] i() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i5 = 0; i5 < 256; i5++) {
            if (i5 < 8) {
                iArr[i5] = j(63, (i5 & 1) != 0 ? 255 : 0, (i5 & 2) != 0 ? 255 : 0, (i5 & 4) == 0 ? 0 : 255);
            } else {
                int i6 = i5 & 136;
                if (i6 == 0) {
                    iArr[i5] = j(255, ((i5 & 1) != 0 ? 85 : 0) + ((i5 & 16) != 0 ? 170 : 0), ((i5 & 2) != 0 ? 85 : 0) + ((i5 & 32) != 0 ? 170 : 0), ((i5 & 4) == 0 ? 0 : 85) + ((i5 & 64) == 0 ? 0 : 170));
                } else if (i6 == 8) {
                    iArr[i5] = j(127, ((i5 & 1) != 0 ? 85 : 0) + ((i5 & 16) != 0 ? 170 : 0), ((i5 & 2) != 0 ? 85 : 0) + ((i5 & 32) != 0 ? 170 : 0), ((i5 & 4) == 0 ? 0 : 85) + ((i5 & 64) == 0 ? 0 : 170));
                } else if (i6 == 128) {
                    iArr[i5] = j(255, ((i5 & 1) != 0 ? 43 : 0) + 127 + ((i5 & 16) != 0 ? 85 : 0), ((i5 & 2) != 0 ? 43 : 0) + 127 + ((i5 & 32) != 0 ? 85 : 0), ((i5 & 4) == 0 ? 0 : 43) + 127 + ((i5 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i5] = j(255, ((i5 & 1) != 0 ? 43 : 0) + ((i5 & 16) != 0 ? 85 : 0), ((i5 & 2) != 0 ? 43 : 0) + ((i5 & 32) != 0 ? 85 : 0), ((i5 & 4) == 0 ? 0 : 43) + ((i5 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int j(int i5, int i6, int i7, int i8) {
        return (i5 << 24) | (i6 << 16) | (i7 << 8) | i8;
    }

    private static int k(u uVar, int[] iArr, byte[] bArr, int i5, int i6, Paint paint, Canvas canvas) {
        int i7;
        int iH;
        int iH2;
        boolean z4 = false;
        while (true) {
            int iH3 = uVar.h(2);
            if (iH3 != 0) {
                z4 = z4;
                i7 = 1;
            } else {
                if (uVar.g()) {
                    iH = uVar.h(3) + 3;
                    iH2 = uVar.h(2);
                } else {
                    if (uVar.g()) {
                        i7 = 1;
                    } else {
                        int iH4 = uVar.h(2);
                        if (iH4 == 0) {
                            z4 = true;
                        } else if (iH4 == 1) {
                            i7 = 2;
                        } else if (iH4 == 2) {
                            iH = uVar.h(4) + 12;
                            iH2 = uVar.h(2);
                        } else if (iH4 != 3) {
                            z4 = z4;
                        } else {
                            iH = uVar.h(8) + 29;
                            iH2 = uVar.h(2);
                        }
                        iH3 = 0;
                        i7 = 0;
                    }
                    iH3 = 0;
                }
                z4 = z4;
                i7 = iH;
                iH3 = iH2;
            }
            if (i7 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i5, i6, i5 + i7, 1 + i6, paint);
            }
            i5 += i7;
            if (z4) {
                return i5;
            }
            z4 = z4;
        }
    }

    private static int l(u uVar, int[] iArr, byte[] bArr, int i5, int i6, Paint paint, Canvas canvas) {
        int i7;
        int iH;
        int iH2;
        boolean z4 = false;
        while (true) {
            int iH3 = uVar.h(4);
            if (iH3 != 0) {
                z4 = z4;
                i7 = 1;
            } else if (uVar.g()) {
                if (uVar.g()) {
                    int iH4 = uVar.h(2);
                    if (iH4 == 0) {
                        i7 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i7 = 2;
                        z4 = z4;
                    } else if (iH4 == 2) {
                        iH = uVar.h(4) + 9;
                        iH2 = uVar.h(4);
                    } else if (iH4 != 3) {
                        z4 = z4;
                        iH3 = 0;
                        i7 = 0;
                    } else {
                        iH = uVar.h(8) + 25;
                        iH2 = uVar.h(4);
                    }
                } else {
                    iH = uVar.h(2) + 4;
                    iH2 = uVar.h(4);
                }
                z4 = z4;
                i7 = iH;
                iH3 = iH2;
            } else {
                int iH5 = uVar.h(3);
                if (iH5 != 0) {
                    i7 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z4 = true;
                    iH3 = 0;
                    i7 = 0;
                }
            }
            if (i7 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i5, i6, i5 + i7, 1 + i6, paint);
            }
            i5 += i7;
            if (z4) {
                return i5;
            }
            z4 = z4;
        }
    }

    private static int m(u uVar, int[] iArr, byte[] bArr, int i5, int i6, Paint paint, Canvas canvas) {
        boolean z4;
        int iH;
        boolean z5 = false;
        while (true) {
            int iH2 = uVar.h(8);
            if (iH2 != 0) {
                z4 = z5;
                iH = 1;
            } else if (uVar.g()) {
                z4 = z5;
                iH = uVar.h(7);
                iH2 = uVar.h(8);
            } else {
                int iH3 = uVar.h(7);
                if (iH3 != 0) {
                    z4 = z5;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z4 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i5, i6, i5 + iH, 1 + i6, paint);
            }
            i5 += iH;
            if (z4) {
                return i5;
            }
            z5 = z4;
        }
    }

    private static void n(byte[] bArr, int[] iArr, int i5, int i6, int i7, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        u uVar = new u(bArr);
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        int iK = i6;
        int i8 = i7;
        byte[] bArrA3 = null;
        while (uVar.b() != 0) {
            int iH = uVar.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i5 != 3) {
                            if (i5 == 2) {
                                bArr3 = bArrA2 == null ? f600h : bArrA2;
                            } else {
                                bArr2 = null;
                            }
                            iK = k(uVar, iArr2, bArr2, iK, i8, paint2, canvas2);
                            uVar.c();
                        } else {
                            bArr3 = bArrA3 == null ? f601i : bArrA3;
                        }
                        bArr2 = bArr3;
                        iK = k(uVar, iArr2, bArr2, iK, i8, paint2, canvas2);
                        uVar.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iK = l(uVar, iArr2, i5 == 3 ? bArrA == null ? f602j : bArrA : null, iK, i8, paint2, canvas2);
                        uVar.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iK = m(uVar, iArr2, null, iK, i8, paint2, canvas2);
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
                i8 += 2;
                iK = i6;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void o(c cVar, C0010a c0010a, int i5, int i6, int i7, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i5 == 3) {
            iArr = c0010a.f613d;
        } else {
            iArr = i5 == 2 ? c0010a.f612c : c0010a.f611b;
        }
        int[] iArr2 = iArr;
        n(cVar.f622c, iArr2, i5, i6, i7, paint, canvas);
        n(cVar.f623d, iArr2, i5, i6, i7 + 1, paint, canvas);
    }

    private B1.e p(u uVar) {
        int i5;
        while (uVar.b() >= 48 && uVar.h(8) == 15) {
            v(uVar, this.f608f);
        }
        h hVar = this.f608f;
        d dVar = hVar.f655i;
        if (dVar == null) {
            return new B1.e(t.z(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f654h;
        if (bVar == null) {
            bVar = this.f606d;
        }
        Bitmap bitmap = this.f609g;
        if (bitmap == null || bVar.f614a + 1 != bitmap.getWidth() || bVar.f615b + 1 != this.f609g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f614a + 1, bVar.f615b + 1, Bitmap.Config.ARGB_8888);
            this.f609g = bitmapCreateBitmap;
            this.f605c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.f627d;
        int i6 = 0;
        while (i6 < sparseArray.size()) {
            this.f605c.save();
            e eVarValueAt = sparseArray.valueAt(i6);
            f fVar = this.f608f.f649c.get(sparseArray.keyAt(i6));
            int i7 = eVarValueAt.f628a + bVar.f616c;
            int i8 = eVarValueAt.f629b + bVar.f618e;
            this.f605c.clipRect(i7, i8, Math.min(fVar.f632c + i7, bVar.f617d), Math.min(fVar.f633d + i8, bVar.f619f));
            C0010a c0010a = this.f608f.f650d.get(fVar.f636g);
            if (c0010a == null && (c0010a = this.f608f.f652f.get(fVar.f636g)) == null) {
                c0010a = this.f607e;
            }
            C0010a c0010a2 = c0010a;
            SparseArray<g> sparseArray2 = fVar.f640k;
            int i9 = 0;
            while (i9 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i9);
                g gVarValueAt = sparseArray2.valueAt(i9);
                c cVar = this.f608f.f651e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f608f.f653g.get(iKeyAt);
                }
                if (cVar != null) {
                    o(cVar, c0010a2, fVar.f635f, gVarValueAt.f643c + i7, gVarValueAt.f644d + i8, cVar.f621b ? null : this.f603a, this.f605c);
                }
                i9++;
                sparseArray = sparseArray;
            }
            SparseArray<e> sparseArray3 = sparseArray;
            if (fVar.f631b) {
                int i10 = fVar.f635f;
                if (i10 == 3) {
                    i5 = c0010a2.f613d[fVar.f637h];
                } else {
                    i5 = i10 == 2 ? c0010a2.f612c[fVar.f638i] : c0010a2.f611b[fVar.f639j];
                }
                this.f604b.setColor(i5);
                this.f605c.drawRect(i7, i8, fVar.f632c + i7, fVar.f633d + i8, this.f604b);
            }
            arrayList.add(new M0.a.b().f(Bitmap.createBitmap(this.f609g, i7, i8, fVar.f632c, fVar.f633d)).k(i7 / bVar.f614a).l(0).h(i8 / bVar.f615b, 0).i(0).n(fVar.f632c / bVar.f614a).g(fVar.f633d / bVar.f615b).a());
            this.f605c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f605c.restore();
            i6++;
            sparseArray = sparseArray3;
        }
        return new B1.e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0010a q(u uVar, int i5) {
        int[] iArr;
        int iH;
        int i6;
        int iH2;
        int iH3;
        int iH4;
        int i7 = 8;
        int iH5 = uVar.h(8);
        uVar.r(8);
        int i8 = 2;
        int i9 = i5 - 2;
        int[] iArrB = b();
        int[] iArrH = h();
        int[] iArrI = i();
        while (i9 > 0) {
            int iH6 = uVar.h(i7);
            int iH7 = uVar.h(i7);
            if ((iH7 & 128) != 0) {
                iArr = iArrB;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrH : iArrI;
            }
            if ((iH7 & 1) != 0) {
                iH3 = uVar.h(i7);
                iH4 = uVar.h(i7);
                iH = uVar.h(i7);
                iH2 = uVar.h(i7);
                i6 = i9 - 6;
            } else {
                int iH8 = uVar.h(6) << i8;
                int iH9 = uVar.h(4) << 4;
                iH = uVar.h(4) << 4;
                i6 = i9 - 4;
                iH2 = uVar.h(i8) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d5 = iH3;
            double d6 = iH4 - 128;
            double d7 = iH - 128;
            iArr[iH6] = j((byte) (255 - (iH2 & 255)), G.o((int) (d5 + (1.402d * d6)), 0, 255), G.o((int) ((d5 - (0.34414d * d7)) - (d6 * 0.71414d)), 0, 255), G.o((int) (d5 + (d7 * 1.772d)), 0, 255));
            i9 = i6;
            iH5 = iH5;
            i7 = 8;
            i8 = 2;
        }
        return new C0010a(iH5, iArrB, iArrH, iArrI);
    }

    private static b r(u uVar) {
        int i5;
        int i6;
        int i7;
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
            i7 = iH5;
            i6 = iH6;
            i5 = iH4;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i5, i7, i6, iH);
    }

    private static c s(u uVar) {
        byte[] bArr;
        int iH = uVar.h(16);
        uVar.r(4);
        int iH2 = uVar.h(2);
        boolean zG = uVar.g();
        uVar.r(1);
        byte[] bArr2 = G.f3057f;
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

    private static d t(u uVar, int i5) {
        int iH = uVar.h(8);
        int iH2 = uVar.h(4);
        int iH3 = uVar.h(2);
        uVar.r(2);
        int i6 = i5 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int iH4 = uVar.h(8);
            uVar.r(8);
            i6 -= 6;
            sparseArray.put(iH4, new e(uVar.h(16), uVar.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f u(u uVar, int i5) {
        int i6;
        int iH;
        int iH2;
        char c5;
        int iH3 = uVar.h(8);
        int i7 = 4;
        uVar.r(4);
        boolean zG = uVar.g();
        uVar.r(3);
        int i8 = 16;
        int iH4 = uVar.h(16);
        int iH5 = uVar.h(16);
        int iH6 = uVar.h(3);
        int iH7 = uVar.h(3);
        int i9 = 2;
        uVar.r(2);
        int iH8 = uVar.h(8);
        int iH9 = uVar.h(8);
        int iH10 = uVar.h(4);
        int iH11 = uVar.h(2);
        uVar.r(2);
        int i10 = i5 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i10 > 0) {
            int iH12 = uVar.h(i8);
            int iH13 = uVar.h(i9);
            int iH14 = uVar.h(i9);
            int iH15 = uVar.h(12);
            uVar.r(i7);
            int iH16 = uVar.h(12);
            int i11 = i10 - 6;
            if (iH13 != 1) {
                i6 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i10 = i11;
                    c5 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i8 = 16;
                i9 = i6;
                i7 = 4;
            } else {
                i6 = 2;
            }
            c5 = '\b';
            i10 -= 8;
            iH2 = uVar.h(8);
            iH = uVar.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i8 = 16;
            i9 = i6;
            i7 = 4;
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
                if (iH2 == hVar.f647a) {
                    d dVar = hVar.f655i;
                    d dVarT = t(uVar, iH3);
                    if (dVarT.f626c != 0) {
                        hVar.f655i = dVarT;
                        hVar.f649c.clear();
                        hVar.f650d.clear();
                        hVar.f651e.clear();
                    } else if (dVar != null && dVar.f625b != dVarT.f625b) {
                        hVar.f655i = dVarT;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f655i;
                if (iH2 == hVar.f647a && dVar2 != null) {
                    f fVarU = u(uVar, iH3);
                    if (dVar2.f626c == 0 && (fVar = hVar.f649c.get(fVarU.f630a)) != null) {
                        fVarU.a(fVar);
                    }
                    hVar.f649c.put(fVarU.f630a, fVarU);
                }
                break;
            case 18:
                if (iH2 == hVar.f647a) {
                    C0010a c0010aQ = q(uVar, iH3);
                    hVar.f650d.put(c0010aQ.f610a, c0010aQ);
                } else if (iH2 == hVar.f648b) {
                    C0010a c0010aQ2 = q(uVar, iH3);
                    hVar.f652f.put(c0010aQ2.f610a, c0010aQ2);
                }
                break;
            case 19:
                if (iH2 == hVar.f647a) {
                    c cVarS = s(uVar);
                    hVar.f651e.put(cVarS.f620a, cVarS);
                } else if (iH2 == hVar.f648b) {
                    c cVarS2 = s(uVar);
                    hVar.f653g.put(cVarS2.f620a, cVarS2);
                }
                break;
            case 20:
                if (iH2 == hVar.f647a) {
                    hVar.f654h = r(uVar);
                }
                break;
        }
        uVar.s(iD - uVar.d());
    }

    @Override // B1.r
    public void c() {
        this.f608f.a();
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<B1.e> interfaceC0580g) {
        u uVar = new u(bArr, i6 + i5);
        uVar.p(i5);
        interfaceC0580g.accept(p(uVar));
    }

    @Override // B1.r
    public int g() {
        return 2;
    }
}
