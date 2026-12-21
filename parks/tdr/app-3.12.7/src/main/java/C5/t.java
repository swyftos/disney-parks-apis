package C5;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class t<T> implements p007a6.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1067c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f1068a = f1067c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile p007a6.b<T> f1069b;

    public t(p007a6.b<T> bVar) {
        this.f1069b = bVar;
    }

    @Override // p007a6.b
    public T get() {
        T t10;
        T t11 = (T) this.f1068a;
        Object obj = f1067c;
        if (t11 != obj) {
            return t11;
        }
        synchronized (this) {
            try {
                t10 = (T) this.f1068a;
                if (t10 == obj) {
                    t10 = this.f1069b.get();
                    this.f1068a = t10;
                    this.f1069b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }
}
