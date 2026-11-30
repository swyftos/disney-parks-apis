package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fe implements Runnable {
    public final bf a;
    public final /* synthetic */ fk b;

    public fe(fk fkVar, bf bfVar) {
        this.b = fkVar;
        this.a = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bf bfVar = this.a;
        tl tlVar = bfVar.b;
        p4 p4VarA = this.b.a(bfVar);
        tlVar.getClass();
        d9.a((AtomicReference) tlVar, p4VarA);
    }
}
