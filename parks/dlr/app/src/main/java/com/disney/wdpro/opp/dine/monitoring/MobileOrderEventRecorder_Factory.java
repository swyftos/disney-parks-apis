package com.disney.wdpro.opp.dine.monitoring;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import gq.c;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderEventRecorder_Factory implements e<MobileOrderEventRecorder> {
    private final j<o> crashHelperProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<c> secretConfigWrapperProvider;

    private MobileOrderEventRecorder_Factory(j<o> jVar, j<MobileOrderLiveConfigurations> jVar2, j<c> jVar3) {
        this.crashHelperProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.secretConfigWrapperProvider = jVar3;
    }

    public static MobileOrderEventRecorder_Factory create(j<o> jVar, j<MobileOrderLiveConfigurations> jVar2, j<c> jVar3) {
        return new MobileOrderEventRecorder_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderEventRecorder newInstance(o oVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, c cVar) {
        return new MobileOrderEventRecorder(oVar, mobileOrderLiveConfigurations, cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderEventRecorder m1293get() {
        return newInstance((o) this.crashHelperProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get(), (c) this.secretConfigWrapperProvider.get());
    }
}
