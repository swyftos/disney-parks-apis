package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lg implements p4 {
    public final xm a;

    public lg(xm xmVar) {
        this.a = xmVar;
    }

    @Override // hk0.p4
    public final void b() {
        xm xmVar = this.a;
        xmVar.getClass();
        cb cbVar = cc.a;
        Throwable th = (Throwable) xmVar.get();
        cb cbVar2 = cc.a;
        if (th != cbVar2) {
            th = (Throwable) xmVar.getAndSet(cbVar2);
        }
        if (th == null || th == cbVar2) {
            return;
        }
        w.f(th);
    }
}
