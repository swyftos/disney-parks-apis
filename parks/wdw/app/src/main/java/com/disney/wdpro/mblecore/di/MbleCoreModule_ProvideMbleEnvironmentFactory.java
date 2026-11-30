package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleCoreModule_ProvideMbleEnvironmentFactory implements e<MbleCoreEnvironment> {
    private final j<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleEnvironmentFactory(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        this.module = mbleCoreModule;
        this.mbleFeatureConfigProvider = jVar;
    }

    public static MbleCoreModule_ProvideMbleEnvironmentFactory create(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        return new MbleCoreModule_ProvideMbleEnvironmentFactory(mbleCoreModule, jVar);
    }

    public static MbleCoreEnvironment provideMbleEnvironment(MbleCoreModule mbleCoreModule, MbleCoreFeatureConfig mbleCoreFeatureConfig) {
        return (MbleCoreEnvironment) i.e(mbleCoreModule.provideMbleEnvironment(mbleCoreFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreEnvironment m51get() {
        return provideMbleEnvironment(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
