package p023e1;

import N0.C0577d;
import N0.v;
import O0.d;
import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f16963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f16972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f16974l;

    private C(List<byte[]> list, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f5, int i13, String str) {
        this.f16963a = list;
        this.f16964b = i5;
        this.f16965c = i6;
        this.f16966d = i7;
        this.f16967e = i8;
        this.f16968f = i9;
        this.f16969g = i10;
        this.f16970h = i11;
        this.f16971i = i12;
        this.f16972j = f5;
        this.f16973k = i13;
        this.f16974l = str;
    }

    public static C a(v vVar) throws ParserException {
        boolean z4;
        try {
            vVar.V(21);
            int iH = vVar.H() & 3;
            int iH2 = vVar.H();
            int iF = vVar.f();
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                z4 = true;
                if (i6 >= iH2) {
                    break;
                }
                vVar.V(1);
                int iN = vVar.N();
                for (int i8 = 0; i8 < iN; i8++) {
                    int iN2 = vVar.N();
                    i7 += iN2 + 4;
                    vVar.V(iN2);
                }
                i6++;
            }
            vVar.U(iF);
            byte[] bArr = new byte[i7];
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            float f5 = 1.0f;
            String strC = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 < iH2) {
                int iH3 = vVar.H() & 63;
                int iN3 = vVar.N();
                int i19 = i5;
                while (i19 < iN3) {
                    int iN4 = vVar.N();
                    boolean z5 = z4;
                    byte[] bArr2 = d.f3286a;
                    int i20 = iH;
                    System.arraycopy(bArr2, i5, bArr, i18, bArr2.length);
                    int length = i18 + bArr2.length;
                    System.arraycopy(vVar.e(), vVar.f(), bArr, length, iN4);
                    if (iH3 == 33 && i19 == 0) {
                        d.a aVarH = d.h(bArr, length, length + iN4);
                        i9 = aVarH.f3300k;
                        i10 = aVarH.f3301l;
                        i11 = aVarH.f3295f + 8;
                        i12 = aVarH.f3296g + 8;
                        int i21 = aVarH.f3304o;
                        int i22 = aVarH.f3305p;
                        int i23 = aVarH.f3306q;
                        float f6 = aVarH.f3302m;
                        int i24 = aVarH.f3303n;
                        strC = C0577d.c(aVarH.f3290a, aVarH.f3291b, aVarH.f3292c, aVarH.f3293d, aVarH.f3297h, aVarH.f3298i);
                        f5 = f6;
                        i16 = i24;
                        i14 = i22;
                        i15 = i23;
                        i13 = i21;
                    }
                    i18 = length + iN4;
                    vVar.V(iN4);
                    i19++;
                    z4 = z5;
                    iH = i20;
                    iH2 = iH2;
                    i5 = 0;
                }
                i17++;
                i5 = 0;
            }
            return new C(i7 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iH + 1, i9, i10, i11, i12, i13, i14, i15, f5, i16, strC);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw ParserException.a("Error parsing HEVC config", e5);
        }
    }
}
