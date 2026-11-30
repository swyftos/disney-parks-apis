package fh;

import sh.k;
import zg.v;

/* JADX INFO: loaded from: classes13.dex */
public class b<T> implements v<T> {
    protected final T a;

    public b(T t) {
        this.a = (T) k.d(t);
    }

    @Override // zg.v
    public Class<T> a() {
        return (Class<T>) this.a.getClass();
    }

    @Override // zg.v
    public void c() {
    }

    @Override // zg.v
    public final T get() {
        return this.a;
    }

    @Override // zg.v
    public final int getSize() {
        return 1;
    }
}
