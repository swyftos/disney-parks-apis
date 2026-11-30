package com.disney.wdpro.dinecheckin.monitoring;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.common.config.DineCheckInLiveConfigurations;
import gq.c;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInEventRecorder_Factory implements e<DineCheckInEventRecorder> {
    private final j<o> crashHelperProvider;
    private final j<DineCheckInLiveConfigurations> dineCheckInLiveConfigurationsProvider;
    private final j<c> secretConfigWrapperProvider;

    private DineCheckInEventRecorder_Factory(j<o> jVar, j<DineCheckInLiveConfigurations> jVar2, j<c> jVar3) {
        this.crashHelperProvider = jVar;
        this.dineCheckInLiveConfigurationsProvider = jVar2;
        this.secretConfigWrapperProvider = jVar3;
    }

    public static DineCheckInEventRecorder_Factory create(j<o> jVar, j<DineCheckInLiveConfigurations> jVar2, j<c> jVar3) {
        return new DineCheckInEventRecorder_Factory(jVar, jVar2, jVar3);
    }

    public static DineCheckInEventRecorder newInstance(o oVar, DineCheckInLiveConfigurations dineCheckInLiveConfigurations, c cVar) {
        return new DineCheckInEventRecorder(oVar, dineCheckInLiveConfigurations, cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInEventRecorder m142get() {
        return newInstance((o) this.crashHelperProvider.get(), (DineCheckInLiveConfigurations) this.dineCheckInLiveConfigurationsProvider.get(), (c) this.secretConfigWrapperProvider.get());
    }
}
