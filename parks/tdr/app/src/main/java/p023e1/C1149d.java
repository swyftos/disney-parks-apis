package p023e1;

import N0.C0577d;
import N0.v;
import O0.d;
import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: e1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1149d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f17067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f17077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f17078l;

    private C1149d(List<byte[]> list, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f5, String str) {
        this.f17067a = list;
        this.f17068b = i5;
        this.f17069c = i6;
        this.f17070d = i7;
        this.f17071e = i8;
        this.f17072f = i9;
        this.f17073g = i10;
        this.f17074h = i11;
        this.f17075i = i12;
        this.f17076j = i13;
        this.f17077k = f5;
        this.f17078l = str;
    }

    private static byte[] a(v vVar) {
        int iN = vVar.N();
        int iF = vVar.f();
        vVar.V(iN);
        return C0577d.d(vVar.e(), iF, iN);
    }

    public static C1149d b(v vVar) throws ParserException {
        String strA;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f5;
        int i11;
        int i12;
        try {
            vVar.V(4);
            int iH = (vVar.H() & 3) + 1;
            if (iH == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iH2 = vVar.H() & 31;
            for (int i13 = 0; i13 < iH2; i13++) {
                arrayList.add(a(vVar));
            }
            int iH3 = vVar.H();
            for (int i14 = 0; i14 < iH3; i14++) {
                arrayList.add(a(vVar));
            }
            if (iH2 > 0) {
                d.c cVarL = d.l((byte[]) arrayList.get(0), iH, ((byte[]) arrayList.get(0)).length);
                int i15 = cVarL.f3315f;
                int i16 = cVarL.f3316g;
                int i17 = cVarL.f3318i + 8;
                int i18 = cVarL.f3319j + 8;
                int i19 = cVarL.f3326q;
                int i20 = cVarL.f3327r;
                int i21 = cVarL.f3328s;
                int i22 = cVarL.f3329t;
                float f6 = cVarL.f3317h;
                strA = C0577d.a(cVarL.f3310a, cVarL.f3311b, cVarL.f3312c);
                i9 = i21;
                i10 = i22;
                f5 = f6;
                i8 = i18;
                i11 = i19;
                i12 = i20;
                i5 = i15;
                i6 = i16;
                i7 = i17;
            } else {
                strA = null;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = -1;
                i10 = 16;
                f5 = 1.0f;
                i11 = -1;
                i12 = -1;
            }
            return new C1149d(arrayList, iH, i5, i6, i7, i8, i11, i12, i9, i10, f5, strA);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw ParserException.a("Error parsing AVC config", e5);
        }
    }
}
