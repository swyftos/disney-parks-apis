package xt;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<b> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<v> facilityStatusRuleProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<r> mapConfigurationProvider;
    private final dl0.j<zt.a> tileProvider;

    private d(dl0.j<r> jVar, dl0.j<zt.a> jVar2, dl0.j<v> jVar3, dl0.j<qm.j> jVar4, dl0.j<Context> jVar5, dl0.j<LiveConfigurations> jVar6) {
        this.mapConfigurationProvider = jVar;
        this.tileProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.contextProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
    }

    public static d a(dl0.j<r> jVar, dl0.j<zt.a> jVar2, dl0.j<v> jVar3, dl0.j<qm.j> jVar4, dl0.j<Context> jVar5, dl0.j<LiveConfigurations> jVar6) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static b c(r rVar, zt.a aVar, v vVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations) {
        return new b(rVar, aVar, vVar, jVar, context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((r) this.mapConfigurationProvider.get(), (zt.a) this.tileProvider.get(), (v) this.facilityStatusRuleProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
