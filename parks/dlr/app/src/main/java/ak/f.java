package ak;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements xl {
    public final /* synthetic */ dj.d a;

    public f(dj.d dVar) {
        this.a = dVar;
    }

    @Override // ak.xl
    public final boolean a() {
        return (!zi.c.a(pi.a.INSTANCE.a(), "telemetry") || this.a.b(dj.c.FORGET_ME, false) || this.a.b(dj.c.IS_OPT_OUT, false)) ? false : true;
    }

    @Override // ak.xl
    @NotNull
    public final int getType() {
        return 5;
    }
}
