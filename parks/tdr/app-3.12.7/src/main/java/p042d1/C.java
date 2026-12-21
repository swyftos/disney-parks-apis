package p042d1;

import M0.C1469d;
import M0.v;
import N0.d;
import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f32470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f32479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f32480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f32481l;

    private C(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, int i18, String str) {
        this.f32470a = list;
        this.f32471b = i10;
        this.f32472c = i11;
        this.f32473d = i12;
        this.f32474e = i13;
        this.f32475f = i14;
        this.f32476g = i15;
        this.f32477h = i16;
        this.f32478i = i17;
        this.f32479j = f10;
        this.f32480k = i18;
        this.f32481l = str;
    }

    public static C a(v vVar) throws ParserException {
        boolean z10;
        try {
            vVar.V(21);
            int iH = vVar.H() & 3;
            int iH2 = vVar.H();
            int iF = vVar.f();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                z10 = true;
                if (i11 >= iH2) {
                    break;
                }
                vVar.V(1);
                int iN = vVar.N();
                for (int i13 = 0; i13 < iN; i13++) {
                    int iN2 = vVar.N();
                    i12 += iN2 + 4;
                    vVar.V(iN2);
                }
                i11++;
            }
            vVar.U(iF);
            byte[] bArr = new byte[i12];
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            float f10 = 1.0f;
            String strC = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < iH2) {
                int iH3 = vVar.H() & 63;
                int iN3 = vVar.N();
                int i24 = i10;
                while (i24 < iN3) {
                    int iN4 = vVar.N();
                    boolean z11 = z10;
                    byte[] bArr2 = d.f8924a;
                    int i25 = iH;
                    System.arraycopy(bArr2, i10, bArr, i23, bArr2.length);
                    int length = i23 + bArr2.length;
                    System.arraycopy(vVar.e(), vVar.f(), bArr, length, iN4);
                    if (iH3 == 33 && i24 == 0) {
                        d.a aVarH = d.h(bArr, length, length + iN4);
                        i14 = aVarH.f8938k;
                        i15 = aVarH.f8939l;
                        i16 = aVarH.f8933f + 8;
                        i17 = aVarH.f8934g + 8;
                        int i26 = aVarH.f8942o;
                        int i27 = aVarH.f8943p;
                        int i28 = aVarH.f8944q;
                        float f11 = aVarH.f8940m;
                        int i29 = aVarH.f8941n;
                        strC = C1469d.c(aVarH.f8928a, aVarH.f8929b, aVarH.f8930c, aVarH.f8931d, aVarH.f8935h, aVarH.f8936i);
                        f10 = f11;
                        i21 = i29;
                        i19 = i27;
                        i20 = i28;
                        i18 = i26;
                    }
                    i23 = length + iN4;
                    vVar.V(iN4);
                    i24++;
                    z10 = z11;
                    iH = i25;
                    iH2 = iH2;
                    i10 = 0;
                }
                i22++;
                i10 = 0;
            }
            return new C(i12 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iH + 1, i14, i15, i16, i17, i18, i19, i20, f10, i21, strC);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing HEVC config", e10);
        }
    }
}
