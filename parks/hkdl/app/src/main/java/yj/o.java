package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o implements xl {
    public final /* synthetic */ bj.d a;

    public o(bj.d dVar) {
        this.a = dVar;
    }

    @Override // yj.xl
    public final boolean a() {
        return System.currentTimeMillis() - this.a.e(bj.c.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, 0L) > 1209600000;
    }

    @Override // yj.xl
    public final int getType() {
        return 3;
    }
}
