package am0;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes31.dex */
public final class i9 implements Callable, y, k3 {
    public final Object a;

    public i9(wj wjVar) {
        this.a = wjVar;
    }

    @Override // am0.k3
    public final Object apply(Object obj) {
        return this.a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a;
    }

    @Override // am0.y
    public final Object get() {
        return this.a;
    }
}
