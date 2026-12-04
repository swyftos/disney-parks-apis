package R0;

import N0.C0574a;

/* JADX INFO: compiled from: DecoderReuseEvaluation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K0.r f3797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K0.r f3798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3800e;

    public c(String str, K0.r rVar, K0.r rVar2, int i5, int i6) {
        C0574a.a(i5 == 0 || i6 == 0);
        this.f3796a = C0574a.d(str);
        this.f3797b = (K0.r) C0574a.e(rVar);
        this.f3798c = (K0.r) C0574a.e(rVar2);
        this.f3799d = i5;
        this.f3800e = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f3799d == cVar.f3799d && this.f3800e == cVar.f3800e && this.f3796a.equals(cVar.f3796a) && this.f3797b.equals(cVar.f3797b) && this.f3798c.equals(cVar.f3798c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f3799d) * 31) + this.f3800e) * 31) + this.f3796a.hashCode()) * 31) + this.f3797b.hashCode()) * 31) + this.f3798c.hashCode();
    }
}
