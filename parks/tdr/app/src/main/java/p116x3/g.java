package p116x3;

import R3.k;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f21387e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f21388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f21389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f21391d;

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(byte[] bArr, T t5, MessageDigest messageDigest);
    }

    private g(String str, T t5, b<T> bVar) {
        this.f21390c = k.b(str);
        this.f21388a = t5;
        this.f21389b = (b) k.d(bVar);
    }

    public static <T> g<T> a(String str, T t5, b<T> bVar) {
        return new g<>(str, t5, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f21387e;
    }

    private byte[] d() {
        if (this.f21391d == null) {
            this.f21391d = this.f21390c.getBytes(e.f21385a);
        }
        return this.f21391d;
    }

    public static <T> g<T> e(String str) {
        return new g<>(str, null, b());
    }

    public static <T> g<T> f(String str, T t5) {
        return new g<>(str, t5, b());
    }

    public T c() {
        return this.f21388a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f21390c.equals(((g) obj).f21390c);
        }
        return false;
    }

    public void g(T t5, MessageDigest messageDigest) {
        this.f21389b.a(d(), t5, messageDigest);
    }

    public int hashCode() {
        return this.f21390c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f21390c + "'}";
    }

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // x3.g.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
