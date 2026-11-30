package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.FeatureFlagEvaluator;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s0 implements e<FeatureFlagEvaluator> {
    private final j<a> appVersionUtilsProvider;
    private final r0 module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private s0(r0 r0Var, j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.module = r0Var;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static s0 a(r0 r0Var, j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new s0(r0Var, jVar, jVar2);
    }

    public static FeatureFlagEvaluator c(r0 r0Var, RemoteConfiguration remoteConfiguration, a aVar) {
        return (FeatureFlagEvaluator) i.e(r0Var.a(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FeatureFlagEvaluator get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
