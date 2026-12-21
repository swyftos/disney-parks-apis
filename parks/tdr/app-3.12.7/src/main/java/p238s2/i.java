package p238s2;

import p146l0.d;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f51332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f51333b;

    private static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void b(T t10, T t11) {
        this.f51332a = t10;
        this.f51333b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a(dVar.f47324a, this.f51332a) && a(dVar.f47325b, this.f51333b);
    }

    public int hashCode() {
        T t10 = this.f51332a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f51333b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f51332a) + " " + String.valueOf(this.f51333b) + "}";
    }
}
