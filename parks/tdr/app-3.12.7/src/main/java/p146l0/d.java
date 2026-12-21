package p146l0;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f47324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f47325b;

    public d(F f10, S s10) {
        this.f47324a = f10;
        this.f47325b = s10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f47324a, this.f47324a) && c.a(dVar.f47325b, this.f47325b);
    }

    public int hashCode() {
        F f10 = this.f47324a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f47325b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f47324a + " " + this.f47325b + "}";
    }
}
