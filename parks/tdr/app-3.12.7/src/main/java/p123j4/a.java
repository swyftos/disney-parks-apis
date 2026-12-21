package p123j4;

import p139k7.b;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a<T> implements b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f37591c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile b<T> f37592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f37593b = f37591c;

    private a(b<T> bVar) {
        this.f37592a = bVar;
    }

    public static <P extends b<T>, T> b<T> a(P p10) {
        d.b(p10);
        return p10 instanceof a ? p10 : new a(p10);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f37591c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p139k7.b
    public T get() {
        T t10;
        T t11 = (T) this.f37593b;
        Object obj = f37591c;
        if (t11 != obj) {
            return t11;
        }
        synchronized (this) {
            try {
                t10 = (T) this.f37593b;
                if (t10 == obj) {
                    t10 = this.f37592a.get();
                    this.f37593b = b(this.f37593b, t10);
                    this.f37592a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }
}
