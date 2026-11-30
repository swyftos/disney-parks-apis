package t4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f21970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f21971b;

    public e(F f6, S s6) {
        this.f21970a = f6;
        this.f21971b = s6;
    }

    public static <A, B> e<A, B> a(A a7, B b7) {
        return new e<>(a7, b7);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return d.a(eVar.f21970a, this.f21970a) && d.a(eVar.f21971b, this.f21971b);
    }

    public int hashCode() {
        F f6 = this.f21970a;
        int iHashCode = f6 == null ? 0 : f6.hashCode();
        S s6 = this.f21971b;
        return iHashCode ^ (s6 != null ? s6.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f21970a + " " + this.f21971b + "}";
    }
}
