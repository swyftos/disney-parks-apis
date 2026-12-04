package F5;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class t<T> implements p008d6.b<T> {
    private static final Object c = new Object();
    private volatile Object a = c;
    private volatile p008d6.b<T> b;

    public t(p008d6.b<T> bVar) {
        this.b = bVar;
    }

    @Override // p008d6.b
    public T get() {
        T t;
        T t2 = (T) this.a;
        Object obj = c;
        if (t2 != obj) {
            return t2;
        }
        synchronized (this) {
            try {
                t = (T) this.a;
                if (t == obj) {
                    t = this.b.get();
                    this.a = t;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
