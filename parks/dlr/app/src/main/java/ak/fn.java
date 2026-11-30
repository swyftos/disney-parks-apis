package ak;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class fn implements xl {
    public final /* synthetic */ fj.e a;
    public final /* synthetic */ dj.d b;

    public fn(dj.d dVar, fj.e eVar) {
        this.a = eVar;
        this.b = dVar;
    }

    @Override // ak.xl
    public final boolean a() {
        return this.a.getBuildInformation().e() != this.b.e(dj.c.TELEMETRY_CUSTOMER_APP_CODE_VERSION, -1L);
    }

    @Override // ak.xl
    @NotNull
    public final int getType() {
        return 2;
    }
}
