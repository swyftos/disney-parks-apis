package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideMbleCoreTogglesFactory implements e<MbleCoreToggles> {
    private final j<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleCoreTogglesFactory(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        this.module = mbleCoreModule;
        this.mbleFeatureConfigProvider = jVar;
    }

    public static MbleCoreModule_ProvideMbleCoreTogglesFactory create(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        return new MbleCoreModule_ProvideMbleCoreTogglesFactory(mbleCoreModule, jVar);
    }

    public static MbleCoreToggles provideMbleCoreToggles(MbleCoreModule mbleCoreModule, MbleCoreFeatureConfig mbleCoreFeatureConfig) {
        return (MbleCoreToggles) i.e(mbleCoreModule.provideMbleCoreToggles(mbleCoreFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreToggles m49get() {
        return provideMbleCoreToggles(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
