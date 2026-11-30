package i8;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.collect.v0;
import g8.s;
import h6.b0;
import h6.c0;
import h6.k;
import h6.q0;
import h6.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements s {
    private static final byte[] h = {0, 7, 8, 15};
    private static final byte[] i = {0, 119, -120, -1};
    private static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint a;
    private final Paint b;
    private final Canvas c;
    private final b d;
    private final C0233a e;
    private final h f;
    private Bitmap g;

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    private static final class C0233a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public C0233a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    private static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i10) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
        }
    }

    private static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }

    private static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray<e> d;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = sparseArray;
        }
    }

    private static final class e {
        public final int a;
        public final int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, SparseArray<g> sparseArray) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i10;
            this.h = i11;
            this.i = i12;
            this.j = i13;
            this.k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    private static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i10) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
        }
    }

    private static final class h {
        public final int a;
        public final int b;
        public final SparseArray<f> c = new SparseArray<>();
        public final SparseArray<C0233a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<C0233a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();
        public b h;
        public d i;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public a(List<byte[]> list) {
        c0 c0Var = new c0(list.get(0));
        int iY = c0Var.Y();
        int iY2 = c0Var.Y();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new b(719, 575, 0, 719, 0, 575);
        this.e = new C0233a(0, e(), f(), g());
        this.f = new h(iY, iY2);
    }

    private static byte[] d(int i2, int i3, b0 b0Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) b0Var.h(i3);
        }
        return bArr;
    }

    private static int[] e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = h(ApduCommand.APDU_DATA_MAX_LENGTH, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                int i3 = i2 & 1;
                int i4 = SignalFilter.MAX_RSSI;
                int i5 = i3 != 0 ? 127 : 0;
                int i10 = (i2 & 2) != 0 ? 127 : 0;
                if ((i2 & 4) == 0) {
                    i4 = 0;
                }
                iArr[i2] = h(ApduCommand.APDU_DATA_MAX_LENGTH, i5, i10, i4);
            }
        }
        return iArr;
    }

    private static int[] g() {
        int[] iArr = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ApduCommand.APDU_DATA_MAX_LENGTH;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = h(63, i4, i5, i3);
            } else {
                int i10 = i2 & 136;
                if (i10 == 0) {
                    iArr[i2] = h(ApduCommand.APDU_DATA_MAX_LENGTH, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i10 == 8) {
                    iArr[i2] = h(SignalFilter.MAX_RSSI, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i10 == 128) {
                    iArr[i2] = h(ApduCommand.APDU_DATA_MAX_LENGTH, ((i2 & 1) != 0 ? 43 : 0) + SignalFilter.MAX_RSSI + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + SignalFilter.MAX_RSSI + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + SignalFilter.MAX_RSSI + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i10 == 136) {
                    iArr[i2] = h(ApduCommand.APDU_DATA_MAX_LENGTH, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int h(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    private static int i(b0 b0Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        int i4;
        int iH;
        int iH2;
        boolean z = false;
        while (true) {
            int iH3 = b0Var.h(2);
            if (iH3 != 0) {
                z = z;
                i4 = 1;
            } else {
                if (b0Var.g()) {
                    iH = b0Var.h(3) + 3;
                    iH2 = b0Var.h(2);
                } else {
                    if (b0Var.g()) {
                        i4 = 1;
                    } else {
                        int iH4 = b0Var.h(2);
                        if (iH4 == 0) {
                            z = true;
                        } else if (iH4 == 1) {
                            i4 = 2;
                        } else if (iH4 == 2) {
                            iH = b0Var.h(4) + 12;
                            iH2 = b0Var.h(2);
                        } else if (iH4 != 3) {
                            z = z;
                        } else {
                            iH = b0Var.h(8) + 29;
                            iH2 = b0Var.h(2);
                        }
                        iH3 = 0;
                        i4 = 0;
                    }
                    iH3 = 0;
                }
                z = z;
                i4 = iH;
                iH3 = iH2;
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i2, i3, i2 + i4, 1 + i3, paint);
            }
            i2 += i4;
            if (z) {
                return i2;
            }
            z = z;
        }
    }

    private static int j(b0 b0Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        int i4;
        int iH;
        int iH2;
        boolean z = false;
        while (true) {
            int iH3 = b0Var.h(4);
            if (iH3 != 0) {
                z = z;
                i4 = 1;
            } else if (b0Var.g()) {
                if (b0Var.g()) {
                    int iH4 = b0Var.h(2);
                    if (iH4 == 0) {
                        i4 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i4 = 2;
                        z = z;
                    } else if (iH4 == 2) {
                        iH = b0Var.h(4) + 9;
                        iH2 = b0Var.h(4);
                    } else if (iH4 != 3) {
                        z = z;
                        iH3 = 0;
                        i4 = 0;
                    } else {
                        iH = b0Var.h(8) + 25;
                        iH2 = b0Var.h(4);
                    }
                } else {
                    iH = b0Var.h(2) + 4;
                    iH2 = b0Var.h(4);
                }
                z = z;
                i4 = iH;
                iH3 = iH2;
            } else {
                int iH5 = b0Var.h(3);
                if (iH5 != 0) {
                    i4 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z = true;
                    iH3 = 0;
                    i4 = 0;
                }
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i2, i3, i2 + i4, 1 + i3, paint);
            }
            i2 += i4;
            if (z) {
                return i2;
            }
            z = z;
        }
    }

    private static int k(b0 b0Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int iH;
        boolean z2 = false;
        while (true) {
            int iH2 = b0Var.h(8);
            if (iH2 != 0) {
                z = z2;
                iH = 1;
            } else if (b0Var.g()) {
                z = z2;
                iH = b0Var.h(7);
                iH2 = b0Var.h(8);
            } else {
                int iH3 = b0Var.h(7);
                if (iH3 != 0) {
                    z = z2;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i2, i3, i2 + iH, 1 + i3, paint);
            }
            i2 += iH;
            if (z) {
                return i2;
            }
            z2 = z;
        }
    }

    private static void l(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        b0 b0Var = new b0(bArr);
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        int i5 = i3;
        int i10 = i4;
        byte[] bArrD3 = null;
        while (b0Var.b() != 0) {
            int iH = b0Var.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArrD2 == null ? h : bArrD2;
                            } else {
                                bArr2 = null;
                            }
                            i5 = i(b0Var, iArr2, bArr2, i5, i10, paint2, canvas2);
                            b0Var.c();
                        } else {
                            bArr3 = bArrD3 == null ? i : bArrD3;
                        }
                        bArr2 = bArr3;
                        i5 = i(b0Var, iArr2, bArr2, i5, i10, paint2, canvas2);
                        b0Var.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        i5 = j(b0Var, iArr2, i2 == 3 ? bArrD == null ? j : bArrD : null, i5, i10, paint2, canvas2);
                        b0Var.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        i5 = k(b0Var, iArr2, null, i5, i10, paint2, canvas2);
                        break;
                    default:
                        switch (iH) {
                            case 32:
                                bArrD2 = d(4, 4, b0Var);
                                break;
                            case 33:
                                bArrD3 = d(4, 8, b0Var);
                                break;
                            case 34:
                                bArrD = d(16, 8, b0Var);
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
                i10 += 2;
                i5 = i3;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void m(c cVar, C0233a c0233a, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = c0233a.d;
        } else {
            iArr = i2 == 2 ? c0233a.c : c0233a.b;
        }
        int[] iArr2 = iArr;
        l(cVar.c, iArr2, i2, i3, i4, paint, canvas);
        l(cVar.d, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    private g8.e n(b0 b0Var) {
        int i2;
        while (b0Var.b() >= 48 && b0Var.h(8) == 15) {
            t(b0Var, this.f);
        }
        h hVar = this.f;
        d dVar = hVar.i;
        if (dVar == null) {
            return new g8.e(v0.y(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.d;
        }
        Bitmap bitmap = this.g;
        if (bitmap == null || bVar.a + 1 != bitmap.getWidth() || bVar.b + 1 != this.g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.a + 1, bVar.b + 1, Bitmap.Config.ARGB_8888);
            this.g = bitmapCreateBitmap;
            this.c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.d;
        int i3 = 0;
        while (i3 < sparseArray.size()) {
            this.c.save();
            e eVarValueAt = sparseArray.valueAt(i3);
            f fVar = this.f.c.get(sparseArray.keyAt(i3));
            int i4 = eVarValueAt.a + bVar.c;
            int i5 = eVarValueAt.b + bVar.e;
            this.c.clipRect(i4, i5, Math.min(fVar.c + i4, bVar.d), Math.min(fVar.d + i5, bVar.f));
            C0233a c0233a = this.f.d.get(fVar.g);
            if (c0233a == null && (c0233a = this.f.f.get(fVar.g)) == null) {
                c0233a = this.e;
            }
            C0233a c0233a2 = c0233a;
            SparseArray<g> sparseArray2 = fVar.k;
            int i10 = 0;
            while (i10 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i10);
                g gVarValueAt = sparseArray2.valueAt(i10);
                c cVar = this.f.e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f.g.get(iKeyAt);
                }
                if (cVar != null) {
                    m(cVar, c0233a2, fVar.f, gVarValueAt.c + i4, gVarValueAt.d + i5, cVar.b ? null : this.a, this.c);
                }
                i10++;
                sparseArray = sparseArray;
            }
            SparseArray<e> sparseArray3 = sparseArray;
            if (fVar.b) {
                int i11 = fVar.f;
                if (i11 == 3) {
                    i2 = c0233a2.d[fVar.h];
                } else {
                    i2 = i11 == 2 ? c0233a2.c[fVar.i] : c0233a2.b[fVar.j];
                }
                this.b.setColor(i2);
                this.c.drawRect(i4, i5, fVar.c + i4, fVar.d + i5, this.b);
            }
            arrayList.add(new g6.a.b().f(Bitmap.createBitmap(this.g, i4, i5, fVar.c, fVar.d)).k(i4 / bVar.a).l(0).h(i5 / bVar.b, 0).i(0).n(fVar.c / bVar.a).g(fVar.d / bVar.b).a());
            this.c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.c.restore();
            i3++;
            sparseArray = sparseArray3;
        }
        return new g8.e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0233a o(b0 b0Var, int i2) {
        int[] iArr;
        int iH;
        int i3;
        int iH2;
        int iH3;
        int iH4;
        int i4 = 8;
        int iH5 = b0Var.h(8);
        b0Var.r(8);
        int i5 = 2;
        int i10 = i2 - 2;
        int[] iArrE = e();
        int[] iArrF = f();
        int[] iArrG = g();
        while (i10 > 0) {
            int iH6 = b0Var.h(i4);
            int iH7 = b0Var.h(i4);
            if ((iH7 & 128) != 0) {
                iArr = iArrE;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrF : iArrG;
            }
            if ((iH7 & 1) != 0) {
                iH3 = b0Var.h(i4);
                iH4 = b0Var.h(i4);
                iH = b0Var.h(i4);
                iH2 = b0Var.h(i4);
                i3 = i10 - 6;
            } else {
                int iH8 = b0Var.h(6) << i5;
                int iH9 = b0Var.h(4) << 4;
                iH = b0Var.h(4) << 4;
                i3 = i10 - 4;
                iH2 = b0Var.h(i5) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d2 = iH3;
            double d3 = iH4 - 128;
            double d4 = iH - 128;
            iArr[iH6] = h((byte) (255 - (iH2 & ApduCommand.APDU_DATA_MAX_LENGTH)), q0.o((int) (d2 + (1.402d * d3)), 0, ApduCommand.APDU_DATA_MAX_LENGTH), q0.o((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, ApduCommand.APDU_DATA_MAX_LENGTH), q0.o((int) (d2 + (d4 * 1.772d)), 0, ApduCommand.APDU_DATA_MAX_LENGTH));
            i10 = i3;
            iH5 = iH5;
            i4 = 8;
            i5 = 2;
        }
        return new C0233a(iH5, iArrE, iArrF, iArrG);
    }

    private static b p(b0 b0Var) {
        int i2;
        int i3;
        int i4;
        int iH;
        b0Var.r(4);
        boolean zG = b0Var.g();
        b0Var.r(3);
        int iH2 = b0Var.h(16);
        int iH3 = b0Var.h(16);
        if (zG) {
            int iH4 = b0Var.h(16);
            int iH5 = b0Var.h(16);
            int iH6 = b0Var.h(16);
            iH = b0Var.h(16);
            i4 = iH5;
            i3 = iH6;
            i2 = iH4;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i2, i4, i3, iH);
    }

    private static c q(b0 b0Var) {
        byte[] bArr;
        int iH = b0Var.h(16);
        b0Var.r(4);
        int iH2 = b0Var.h(2);
        boolean zG = b0Var.g();
        b0Var.r(1);
        byte[] bArr2 = q0.f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = b0Var.h(16);
                int iH4 = b0Var.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    b0Var.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    b0Var.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        b0Var.r(b0Var.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d r(b0 b0Var, int i2) {
        int iH = b0Var.h(8);
        int iH2 = b0Var.h(4);
        int iH3 = b0Var.h(2);
        b0Var.r(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int iH4 = b0Var.h(8);
            b0Var.r(8);
            i3 -= 6;
            sparseArray.put(iH4, new e(b0Var.h(16), b0Var.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f s(b0 b0Var, int i2) {
        int i3;
        int iH;
        int iH2;
        char c2;
        int iH3 = b0Var.h(8);
        int i4 = 4;
        b0Var.r(4);
        boolean zG = b0Var.g();
        b0Var.r(3);
        int i5 = 16;
        int iH4 = b0Var.h(16);
        int iH5 = b0Var.h(16);
        int iH6 = b0Var.h(3);
        int iH7 = b0Var.h(3);
        int i10 = 2;
        b0Var.r(2);
        int iH8 = b0Var.h(8);
        int iH9 = b0Var.h(8);
        int iH10 = b0Var.h(4);
        int iH11 = b0Var.h(2);
        b0Var.r(2);
        int i11 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH12 = b0Var.h(i5);
            int iH13 = b0Var.h(i10);
            int iH14 = b0Var.h(i10);
            int iH15 = b0Var.h(12);
            b0Var.r(i4);
            int iH16 = b0Var.h(12);
            int i12 = i11 - 6;
            if (iH13 != 1) {
                i3 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i11 = i12;
                    c2 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i5 = 16;
                i10 = i3;
                i4 = 4;
            } else {
                i3 = 2;
            }
            c2 = '\b';
            i11 -= 8;
            iH2 = b0Var.h(8);
            iH = b0Var.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i5 = 16;
            i10 = i3;
            i4 = 4;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void t(b0 b0Var, h hVar) {
        f fVar;
        int iH = b0Var.h(8);
        int iH2 = b0Var.h(16);
        int iH3 = b0Var.h(16);
        int iD = b0Var.d() + iH3;
        if (iH3 * 8 > b0Var.b()) {
            t.h("DvbParser", "Data field length exceeds limit");
            b0Var.r(b0Var.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.a) {
                    d dVar = hVar.i;
                    d dVarR = r(b0Var, iH3);
                    if (dVarR.c != 0) {
                        hVar.i = dVarR;
                        hVar.c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                    } else if (dVar != null && dVar.b != dVarR.b) {
                        hVar.i = dVarR;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (iH2 == hVar.a && dVar2 != null) {
                    f fVarS = s(b0Var, iH3);
                    if (dVar2.c == 0 && (fVar = hVar.c.get(fVarS.a)) != null) {
                        fVarS.a(fVar);
                    }
                    hVar.c.put(fVarS.a, fVarS);
                }
                break;
            case 18:
                if (iH2 == hVar.a) {
                    C0233a c0233aO = o(b0Var, iH3);
                    hVar.d.put(c0233aO.a, c0233aO);
                } else if (iH2 == hVar.b) {
                    C0233a c0233aO2 = o(b0Var, iH3);
                    hVar.f.put(c0233aO2.a, c0233aO2);
                }
                break;
            case 19:
                if (iH2 == hVar.a) {
                    c cVarQ = q(b0Var);
                    hVar.e.put(cVarQ.a, cVarQ);
                } else if (iH2 == hVar.b) {
                    c cVarQ2 = q(b0Var);
                    hVar.g.put(cVarQ2.a, cVarQ2);
                }
                break;
            case 20:
                if (iH2 == hVar.a) {
                    hVar.h = p(b0Var);
                }
                break;
        }
        b0Var.s(iD - b0Var.d());
    }

    @Override // g8.s
    public int a() {
        return 2;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i2, int i3, s.b bVar, k<g8.e> kVar) {
        b0 b0Var = new b0(bArr, i3 + i2);
        b0Var.p(i2);
        kVar.accept(n(b0Var));
    }

    @Override // g8.s
    public void reset() {
        this.f.a();
    }
}
