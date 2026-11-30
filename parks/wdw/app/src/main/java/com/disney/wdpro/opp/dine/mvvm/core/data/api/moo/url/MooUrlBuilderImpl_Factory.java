package com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url;

import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MooUrlBuilderImpl_Factory implements e<MooUrlBuilderImpl> {
    private final j<MobileOrderOrchestrationEnvironment> mooEnvironmentProvider;

    private MooUrlBuilderImpl_Factory(j<MobileOrderOrchestrationEnvironment> jVar) {
        this.mooEnvironmentProvider = jVar;
    }

    public static MooUrlBuilderImpl_Factory create(j<MobileOrderOrchestrationEnvironment> jVar) {
        return new MooUrlBuilderImpl_Factory(jVar);
    }

    public static MooUrlBuilderImpl newInstance(MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment) {
        return new MooUrlBuilderImpl(mobileOrderOrchestrationEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MooUrlBuilderImpl m89get() {
        return newInstance((MobileOrderOrchestrationEnvironment) this.mooEnvironmentProvider.get());
    }
}
