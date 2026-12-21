package p042d1;

import M0.v;

/* JADX INFO: renamed from: d1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3279n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32654c;

    private C3279n(int i10, int i11, String str) {
        this.f32652a = i10;
        this.f32653b = i11;
        this.f32654c = str;
    }

    public static C3279n a(v vVar) {
        String str;
        vVar.V(2);
        int iH = vVar.H();
        int i10 = iH >> 1;
        int iH2 = ((vVar.H() >> 3) & 31) | ((iH & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(iH2 >= 10 ? "." : ".0");
        sb2.append(iH2);
        return new C3279n(i10, iH2, sb2.toString());
    }
}
