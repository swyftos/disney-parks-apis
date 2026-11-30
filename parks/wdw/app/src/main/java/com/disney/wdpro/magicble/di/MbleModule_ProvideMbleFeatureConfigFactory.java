package com.disney.wdpro.magicble.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.common.MbleFeatureConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleModule_ProvideMbleFeatureConfigFactory implements e<MbleCoreFeatureConfig> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MbleConfigProvider> configProvider;
    private final j<MbleFeatureConfig> mbleFeatureConfigProvider;
    private final MbleModule module;

    private MbleModule_ProvideMbleFeatureConfigFactory(MbleModule mbleModule, j<AuthenticationManager> jVar, j<MbleConfigProvider> jVar2, j<MbleFeatureConfig> jVar3) {
        this.module = mbleModule;
        this.authenticationManagerProvider = jVar;
        this.configProvider = jVar2;
        this.mbleFeatureConfigProvider = jVar3;
    }

    public static MbleModule_ProvideMbleFeatureConfigFactory create(MbleModule mbleModule, j<AuthenticationManager> jVar, j<MbleConfigProvider> jVar2, j<MbleFeatureConfig> jVar3) {
        return new MbleModule_ProvideMbleFeatureConfigFactory(mbleModule, jVar, jVar2, jVar3);
    }

    public static MbleCoreFeatureConfig provideMbleFeatureConfig(MbleModule mbleModule, AuthenticationManager authenticationManager, MbleConfigProvider mbleConfigProvider, MbleFeatureConfig mbleFeatureConfig) {
        return (MbleCoreFeatureConfig) i.e(mbleModule.provideMbleFeatureConfig(authenticationManager, mbleConfigProvider, mbleFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreFeatureConfig m24get() {
        return provideMbleFeatureConfig(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (MbleConfigProvider) this.configProvider.get(), (MbleFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
