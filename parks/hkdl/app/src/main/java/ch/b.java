package ch;

import ph.k;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b<T> implements v<T> {
    protected final T a;

    public b(T t) {
        this.a = (T) k.e(t);
    }

    @Override // wg.v
    public void a() {
    }

    @Override // wg.v
    public Class<T> b() {
        return (Class<T>) this.a.getClass();
    }

    @Override // wg.v
    public final T get() {
        return this.a;
    }

    @Override // wg.v
    public final int getSize() {
        return 1;
    }
}
