package com.disney.wdpro.magicble.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.magicble.common.MbleFeatureConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleFeatureConfigFactory implements e<MbleCoreFeatureConfig> {
    private final j<f> authenticationManagerProvider;
    private final j<MbleConfigProvider> configProvider;
    private final j<MbleFeatureConfig> mbleFeatureConfigProvider;
    private final MbleModule module;

    private MbleModule_ProvideMbleFeatureConfigFactory(MbleModule mbleModule, j<f> jVar, j<MbleConfigProvider> jVar2, j<MbleFeatureConfig> jVar3) {
        this.module = mbleModule;
        this.authenticationManagerProvider = jVar;
        this.configProvider = jVar2;
        this.mbleFeatureConfigProvider = jVar3;
    }

    public static MbleModule_ProvideMbleFeatureConfigFactory create(MbleModule mbleModule, j<f> jVar, j<MbleConfigProvider> jVar2, j<MbleFeatureConfig> jVar3) {
        return new MbleModule_ProvideMbleFeatureConfigFactory(mbleModule, jVar, jVar2, jVar3);
    }

    public static MbleCoreFeatureConfig provideMbleFeatureConfig(MbleModule mbleModule, f fVar, MbleConfigProvider mbleConfigProvider, MbleFeatureConfig mbleFeatureConfig) {
        return (MbleCoreFeatureConfig) i.e(mbleModule.provideMbleFeatureConfig(fVar, mbleConfigProvider, mbleFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreFeatureConfig m24get() {
        return provideMbleFeatureConfig(this.module, (f) this.authenticationManagerProvider.get(), (MbleConfigProvider) this.configProvider.get(), (MbleFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
