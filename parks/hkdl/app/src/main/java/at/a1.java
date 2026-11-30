package at;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a1 implements dl0.e<z0> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private a1(dl0.j<Context> jVar, dl0.j<LiveConfigurations> jVar2, dl0.j<qm.j> jVar3, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4) {
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.facilityConfigProvider = jVar4;
    }

    public static a1 a(dl0.j<Context> jVar, dl0.j<LiveConfigurations> jVar2, dl0.j<qm.j> jVar3, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4) {
        return new a1(jVar, jVar2, jVar3, jVar4);
    }

    public static z0 c(Context context, LiveConfigurations liveConfigurations, qm.j jVar, com.disney.wdpro.facilityui.fragments.y0 y0Var) {
        return new z0(context, liveConfigurations, jVar, y0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z0 get() {
        return c((Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get());
    }
}
