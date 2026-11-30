package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l6 extends o0 implements rm {
    public final ee d;

    /* JADX WARN: Illegal instructions before constructor call */
    public l6(j2 j2Var) {
        s4 s4Var = ec.b;
        q5 q5Var = ec.c;
        super(j2Var, s4Var, ec.d);
        this.d = q5Var;
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        if (get() != d9.DISPOSED) {
            try {
                this.d.accept(obj);
            } catch (Throwable th) {
                gd.a(th);
                ((p4) get()).b();
                onError(th);
            }
        }
    }
}
