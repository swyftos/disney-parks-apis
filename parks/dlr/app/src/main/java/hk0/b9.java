package hk0;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b9 implements fp, p4 {
    public final ck a;
    public fq0.c b;

    public b9(ck ckVar) {
        this.a = ckVar;
    }

    public final void a(fq0.c cVar) {
        fq0.c cVar2 = this.b;
        if (cVar == null) {
            w.f(new NullPointerException("next is null"));
            return;
        }
        if (cVar2 != null) {
            cVar.cancel();
            w.f(new b5("Subscription already set!"));
        } else {
            this.b = cVar;
            this.a.a(this);
            cVar.request(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // hk0.p4
    public final void b() {
        this.b.cancel();
        this.b = up.CANCELLED;
    }

    public final void onComplete() {
        this.a.onComplete();
    }

    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
