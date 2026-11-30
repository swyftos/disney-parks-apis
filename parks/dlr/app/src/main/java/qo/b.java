package qo;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<r> mapConfigurationProvider;

    private b(j<r> jVar, j<LiveConfigurations> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.mapConfigurationProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static b a(j<r> jVar, j<LiveConfigurations> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(r rVar, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.a aVar) {
        return new a(rVar, liveConfigurations, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((r) this.mapConfigurationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
