package e20;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<o20.j> networkSpeedMonitorProvider;

    private o(dl0.j<qm.j> jVar, dl0.j<qm.n> jVar2, dl0.j<o20.j> jVar3, dl0.j<Context> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.networkSpeedMonitorProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static o a(dl0.j<qm.j> jVar, dl0.j<qm.n> jVar2, dl0.j<o20.j> jVar3, dl0.j<Context> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static n c(qm.j jVar, qm.n nVar, o20.j jVar2, Context context) {
        return new n(jVar, nVar, jVar2, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((qm.j) this.analyticsHelperProvider.get(), (qm.n) this.crashHelperProvider.get(), (o20.j) this.networkSpeedMonitorProvider.get(), (Context) this.contextProvider.get());
    }
}
