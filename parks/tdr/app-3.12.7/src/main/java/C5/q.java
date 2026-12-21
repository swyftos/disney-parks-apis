package C5;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A<?> f1059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1061c;

    private q(Class<?> cls, int i10, int i11) {
        this((A<?>) A.b(cls), i10, i11);
    }

    public static q a(Class<?> cls) {
        return new q(cls, 0, 2);
    }

    private static String b(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    @Deprecated
    public static q h(Class<?> cls) {
        return new q(cls, 0, 0);
    }

    public static q i(A<?> a10) {
        return new q(a10, 0, 1);
    }

    public static q j(Class<?> cls) {
        return new q(cls, 0, 1);
    }

    public static q k(A<?> a10) {
        return new q(a10, 1, 0);
    }

    public static q l(Class<?> cls) {
        return new q(cls, 1, 0);
    }

    public static q m(Class<?> cls) {
        return new q(cls, 1, 1);
    }

    public static q n(Class<?> cls) {
        return new q(cls, 2, 0);
    }

    public A<?> c() {
        return this.f1059a;
    }

    public boolean d() {
        return this.f1061c == 2;
    }

    public boolean e() {
        return this.f1061c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f1059a.equals(qVar.f1059a) && this.f1060b == qVar.f1060b && this.f1061c == qVar.f1061c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f1060b == 1;
    }

    public boolean g() {
        return this.f1060b == 2;
    }

    public int hashCode() {
        return this.f1061c ^ ((((this.f1059a.hashCode() ^ 1000003) * 1000003) ^ this.f1060b) * 1000003);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f1059a);
        sb2.append(", type=");
        int i10 = this.f1060b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(b(this.f1061c));
        sb2.append("}");
        return sb2.toString();
    }

    private q(A<?> a10, int i10, int i11) {
        this.f1059a = (A) z.c(a10, "Null dependency anInterface.");
        this.f1060b = i10;
        this.f1061c = i11;
    }
}
