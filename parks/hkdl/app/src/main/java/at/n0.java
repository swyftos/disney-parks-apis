package at;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n0 implements dl0.e<m0> {
    private final dl0.j<ps.c> analyticsTrackerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private n0(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<bp.l> jVar4) {
        this.contextProvider = jVar;
        this.analyticsTrackerProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static n0 a(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<bp.l> jVar4) {
        return new n0(jVar, jVar2, jVar3, jVar4);
    }

    public static m0 c(Context context, ps.c cVar, LiveConfigurations liveConfigurations, bp.l lVar) {
        return new m0(context, cVar, liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c((Context) this.contextProvider.get(), (ps.c) this.analyticsTrackerProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
