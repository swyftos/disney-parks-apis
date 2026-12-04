package p023e1;

import N0.v;

/* JADX INFO: renamed from: e1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1159n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17147c;

    private C1159n(int i5, int i6, String str) {
        this.f17145a = i5;
        this.f17146b = i6;
        this.f17147c = str;
    }

    public static C1159n a(v vVar) {
        String str;
        vVar.V(2);
        int iH = vVar.H();
        int i5 = iH >> 1;
        int iH2 = ((vVar.H() >> 3) & 31) | ((iH & 1) << 5);
        if (i5 == 4 || i5 == 5 || i5 == 7) {
            str = "dvhe";
        } else if (i5 == 8) {
            str = "hev1";
        } else {
            if (i5 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i5);
        sb.append(iH2 >= 10 ? "." : ".0");
        sb.append(iH2);
        return new C1159n(i5, iH2, sb.toString());
    }
}
