package p059l2;

/* JADX INFO: compiled from: SystemIdInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18053b;

    public g(String str, int i5) {
        this.f18052a = str;
        this.f18053b = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f18053b != gVar.f18053b) {
            return false;
        }
        return this.f18052a.equals(gVar.f18052a);
    }

    public int hashCode() {
        return (this.f18052a.hashCode() * 31) + this.f18053b;
    }
}
