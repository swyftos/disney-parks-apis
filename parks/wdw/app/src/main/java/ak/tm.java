package ak;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class tm implements xl {
    public final /* synthetic */ dj.d a;

    public tm(dj.d dVar) {
        this.a = dVar;
    }

    @Override // ak.xl
    public final boolean a() {
        return !this.a.b(dj.c.TELEMETRY_IS_REPORT_SENT, false);
    }

    @Override // ak.xl
    @NotNull
    public final int getType() {
        return 1;
    }
}
