package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements xl {
    public final /* synthetic */ bj.d a;

    public f(bj.d dVar) {
        this.a = dVar;
    }

    @Override // yj.xl
    public final boolean a() {
        return (!xi.c.a(ni.a.INSTANCE.a(), "telemetry") || this.a.b(bj.c.FORGET_ME, false) || this.a.b(bj.c.IS_OPT_OUT, false)) ? false : true;
    }

    @Override // yj.xl
    public final int getType() {
        return 5;
    }
}
