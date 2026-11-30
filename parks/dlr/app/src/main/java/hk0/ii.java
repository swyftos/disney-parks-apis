package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ii implements Runnable {
    public final tl a;
    public final Runnable b;
    public final /* synthetic */ gj c;

    public ii(gj gjVar, tl tlVar, Runnable runnable) {
        this.c = gjVar;
        this.a = tlVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tl tlVar = this.a;
        p4 p4VarB = this.c.b(this.b);
        tlVar.getClass();
        d9.a((AtomicReference) tlVar, p4VarB);
    }
}
