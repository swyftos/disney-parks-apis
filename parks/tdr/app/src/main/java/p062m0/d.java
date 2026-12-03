package p062m0;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f18202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f18203b;

    public d(F f5, S s5) {
        this.f18202a = f5;
        this.f18203b = s5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f18202a, this.f18202a) && c.a(dVar.f18203b, this.f18203b);
    }

    public int hashCode() {
        F f5 = this.f18202a;
        int iHashCode = f5 == null ? 0 : f5.hashCode();
        S s5 = this.f18203b;
        return iHashCode ^ (s5 != null ? s5.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f18202a + " " + this.f18203b + "}";
    }
}
