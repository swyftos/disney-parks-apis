package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fb {
    public final Object a;
    public final AtomicReference b;

    public fb(Object obj) {
        this.a = obj;
        this.b = new AtomicReference(obj);
    }
}
