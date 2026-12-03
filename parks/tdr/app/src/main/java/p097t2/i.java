package p097t2;

import p062m0.d;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f19891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f19892b;

    private static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void b(T t5, T t6) {
        this.f19891a = t5;
        this.f19892b = t6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a(dVar.f18202a, this.f19891a) && a(dVar.f18203b, this.f19892b);
    }

    public int hashCode() {
        T t5 = this.f19891a;
        int iHashCode = t5 == null ? 0 : t5.hashCode();
        T t6 = this.f19892b;
        return iHashCode ^ (t6 != null ? t6.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f19891a) + " " + String.valueOf(this.f19892b) + "}";
    }
}
