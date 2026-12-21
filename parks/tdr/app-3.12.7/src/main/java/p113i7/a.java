package p113i7;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f34436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f34437b;

    public a(F f10, S s10) {
        this.f34436a = f10;
        this.f34437b = s10;
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a(aVar.f34436a, this.f34436a) && a(aVar.f34437b, this.f34437b);
    }

    public int hashCode() {
        F f10 = this.f34436a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f34437b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f34436a) + " " + String.valueOf(this.f34437b) + "}";
    }
}
