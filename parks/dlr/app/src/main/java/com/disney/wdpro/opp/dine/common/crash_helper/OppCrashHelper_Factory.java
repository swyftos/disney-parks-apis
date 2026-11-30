package com.disney.wdpro.opp.dine.common.crash_helper;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class OppCrashHelper_Factory implements e<OppCrashHelper> {
    private final j<f> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppCrashHelperResourceWrapper> resourceWrapperProvider;
    private final j<OppCrashHelperSecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private OppCrashHelper_Factory(j<o> jVar, j<MobileOrderLiveConfigurations> jVar2, j<Context> jVar3, j<OppCrashHelperResourceWrapper> jVar4, j<x> jVar5, j<OppCrashHelperSecretConfig> jVar6, j<f> jVar7) {
        this.crashHelperProvider = jVar;
        this.mobileOrderLiveConfigurationsProvider = jVar2;
        this.contextProvider = jVar3;
        this.resourceWrapperProvider = jVar4;
        this.timeProvider = jVar5;
        this.secretConfigProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
    }

    public static OppCrashHelper_Factory create(j<o> jVar, j<MobileOrderLiveConfigurations> jVar2, j<Context> jVar3, j<OppCrashHelperResourceWrapper> jVar4, j<x> jVar5, j<OppCrashHelperSecretConfig> jVar6, j<f> jVar7) {
        return new OppCrashHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OppCrashHelper newInstance(o oVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, Context context, OppCrashHelperResourceWrapper oppCrashHelperResourceWrapper, x xVar, OppCrashHelperSecretConfig oppCrashHelperSecretConfig, f fVar) {
        return new OppCrashHelper(oVar, mobileOrderLiveConfigurations, context, oppCrashHelperResourceWrapper, xVar, oppCrashHelperSecretConfig, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppCrashHelper m47get() {
        return newInstance((o) this.crashHelperProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (Context) this.contextProvider.get(), (OppCrashHelperResourceWrapper) this.resourceWrapperProvider.get(), (x) this.timeProvider.get(), (OppCrashHelperSecretConfig) this.secretConfigProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
