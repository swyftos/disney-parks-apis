package K0;

/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1967c = N0.G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1968d = N0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1970b;

    public t(String str, String str2) {
        this.f1969a = N0.G.N0(str);
        this.f1970b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            t tVar = (t) obj;
            if (N0.G.c(this.f1969a, tVar.f1969a) && N0.G.c(this.f1970b, tVar.f1970b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f1970b.hashCode() * 31;
        String str = this.f1969a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
