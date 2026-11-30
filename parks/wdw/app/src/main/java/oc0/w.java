package oc0;

/* JADX INFO: loaded from: classes35.dex */
public class w<T> implements zc0.b<T> {
    private static final Object c = new Object();
    private volatile Object a = c;
    private volatile zc0.b<T> b;

    public w(zc0.b<T> bVar) {
        this.b = bVar;
    }

    @Override // zc0.b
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
