package x4;

/* JADX INFO: loaded from: classes.dex */
public class e<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f22117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f22118b;

    public e(F f6, S s5) {
        this.f22117a = f6;
        this.f22118b = s5;
    }

    public static <A, B> e<A, B> a(A a6, B b6) {
        return new e<>(a6, b6);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return d.a(eVar.f22117a, this.f22117a) && d.a(eVar.f22118b, this.f22118b);
    }

    public int hashCode() {
        F f6 = this.f22117a;
        int iHashCode = f6 == null ? 0 : f6.hashCode();
        S s5 = this.f22118b;
        return iHashCode ^ (s5 != null ? s5.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f22117a + " " + this.f22118b + "}";
    }
}
