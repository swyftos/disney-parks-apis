package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class tm implements xl {
    public final /* synthetic */ bj.d a;

    public tm(bj.d dVar) {
        this.a = dVar;
    }

    @Override // yj.xl
    public final boolean a() {
        return !this.a.b(bj.c.TELEMETRY_IS_REPORT_SENT, false);
    }

    @Override // yj.xl
    public final int getType() {
        return 1;
    }
}
