package p042d1;

import M0.C1469d;
import M0.v;
import N0.d;
import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: d1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f32574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f32584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f32585l;

    private C3269d(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f32574a = list;
        this.f32575b = i10;
        this.f32576c = i11;
        this.f32577d = i12;
        this.f32578e = i13;
        this.f32579f = i14;
        this.f32580g = i15;
        this.f32581h = i16;
        this.f32582i = i17;
        this.f32583j = i18;
        this.f32584k = f10;
        this.f32585l = str;
    }

    private static byte[] a(v vVar) {
        int iN = vVar.N();
        int iF = vVar.f();
        vVar.V(iN);
        return C1469d.d(vVar.e(), iF, iN);
    }

    public static C3269d b(v vVar) throws ParserException {
        String strA;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            vVar.V(4);
            int iH = (vVar.H() & 3) + 1;
            if (iH == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iH2 = vVar.H() & 31;
            for (int i18 = 0; i18 < iH2; i18++) {
                arrayList.add(a(vVar));
            }
            int iH3 = vVar.H();
            for (int i19 = 0; i19 < iH3; i19++) {
                arrayList.add(a(vVar));
            }
            if (iH2 > 0) {
                d.c cVarL = d.l((byte[]) arrayList.get(0), iH, ((byte[]) arrayList.get(0)).length);
                int i20 = cVarL.f8953f;
                int i21 = cVarL.f8954g;
                int i22 = cVarL.f8956i + 8;
                int i23 = cVarL.f8957j + 8;
                int i24 = cVarL.f8964q;
                int i25 = cVarL.f8965r;
                int i26 = cVarL.f8966s;
                int i27 = cVarL.f8967t;
                float f11 = cVarL.f8955h;
                strA = C1469d.a(cVarL.f8948a, cVarL.f8949b, cVarL.f8950c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strA = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C3269d(arrayList, iH, i10, i11, i12, i13, i16, i17, i14, i15, f10, strA);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing AVC config", e10);
        }
    }
}
