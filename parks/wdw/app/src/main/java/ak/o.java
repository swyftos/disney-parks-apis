package ak;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class o implements xl {
    public final /* synthetic */ dj.d a;

    public o(dj.d dVar) {
        this.a = dVar;
    }

    @Override // ak.xl
    public final boolean a() {
        return System.currentTimeMillis() - this.a.e(dj.c.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, 0L) > 1209600000;
    }

    @Override // ak.xl
    @NotNull
    public final int getType() {
        return 3;
    }
}
