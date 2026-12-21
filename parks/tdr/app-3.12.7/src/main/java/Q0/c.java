package Q0;

import M0.C1466a;

/* JADX INFO: compiled from: DecoderReuseEvaluation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J0.r f10010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J0.r f10011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10013e;

    public c(String str, J0.r rVar, J0.r rVar2, int i10, int i11) {
        C1466a.a(i10 == 0 || i11 == 0);
        this.f10009a = C1466a.d(str);
        this.f10010b = (J0.r) C1466a.e(rVar);
        this.f10011c = (J0.r) C1466a.e(rVar2);
        this.f10012d = i10;
        this.f10013e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f10012d == cVar.f10012d && this.f10013e == cVar.f10013e && this.f10009a.equals(cVar.f10009a) && this.f10010b.equals(cVar.f10010b) && this.f10011c.equals(cVar.f10011c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f10012d) * 31) + this.f10013e) * 31) + this.f10009a.hashCode()) * 31) + this.f10010b.hashCode()) * 31) + this.f10011c.hashCode();
    }
}
