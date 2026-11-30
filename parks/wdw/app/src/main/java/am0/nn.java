package am0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class nn extends AtomicReference {
    public Object a;

    public nn() {
    }

    public final void a(nn nnVar) {
        lazySet(nnVar);
    }

    public final void b(Object obj) {
        this.a = obj;
    }

    public nn(Object obj) {
        b(obj);
    }
}
