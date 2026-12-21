package J0;

/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3522c = M0.G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3523d = M0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3525b;

    public t(String str, String str2) {
        this.f3524a = M0.G.N0(str);
        this.f3525b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            t tVar = (t) obj;
            if (M0.G.c(this.f3524a, tVar.f3524a) && M0.G.c(this.f3525b, tVar.f3525b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f3525b.hashCode() * 31;
        String str = this.f3524a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
