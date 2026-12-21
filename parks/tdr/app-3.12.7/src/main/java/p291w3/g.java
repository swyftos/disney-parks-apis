package p291w3;

import Q3.k;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f57963e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f57964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f57965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f57966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f57967d;

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(byte[] bArr, T t10, MessageDigest messageDigest);
    }

    private g(String str, T t10, b<T> bVar) {
        this.f57966c = k.b(str);
        this.f57964a = t10;
        this.f57965b = (b) k.d(bVar);
    }

    public static <T> g<T> a(String str, T t10, b<T> bVar) {
        return new g<>(str, t10, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f57963e;
    }

    private byte[] d() {
        if (this.f57967d == null) {
            this.f57967d = this.f57966c.getBytes(e.f57961a);
        }
        return this.f57967d;
    }

    public static <T> g<T> e(String str) {
        return new g<>(str, null, b());
    }

    public static <T> g<T> f(String str, T t10) {
        return new g<>(str, t10, b());
    }

    public T c() {
        return this.f57964a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f57966c.equals(((g) obj).f57966c);
        }
        return false;
    }

    public void g(T t10, MessageDigest messageDigest) {
        this.f57965b.a(d(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f57966c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f57966c + "'}";
    }

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // w3.g.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
