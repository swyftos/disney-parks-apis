package am0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class fb {
    public final Object a;
    public final AtomicReference b;

    public fb(Object obj) {
        this.a = obj;
        this.b = new AtomicReference(obj);
    }
}
