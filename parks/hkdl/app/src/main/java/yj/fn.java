package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class fn implements xl {
    public final /* synthetic */ dj.e a;
    public final /* synthetic */ bj.d b;

    public fn(bj.d dVar, dj.e eVar) {
        this.a = eVar;
        this.b = dVar;
    }

    @Override // yj.xl
    public final boolean a() {
        return this.a.getBuildInformation().e() != this.b.e(bj.c.TELEMETRY_CUSTOMER_APP_CODE_VERSION, -1L);
    }

    @Override // yj.xl
    public final int getType() {
        return 2;
    }
}
