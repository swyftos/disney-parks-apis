package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideMbleCoreLoggerFactory implements e<MbleCoreLogger> {
    private final j<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleCoreLoggerFactory(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        this.module = mbleCoreModule;
        this.mbleFeatureConfigProvider = jVar;
    }

    public static MbleCoreModule_ProvideMbleCoreLoggerFactory create(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        return new MbleCoreModule_ProvideMbleCoreLoggerFactory(mbleCoreModule, jVar);
    }

    public static MbleCoreLogger provideMbleCoreLogger(MbleCoreModule mbleCoreModule, MbleCoreFeatureConfig mbleCoreFeatureConfig) {
        return (MbleCoreLogger) i.e(mbleCoreModule.provideMbleCoreLogger(mbleCoreFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreLogger m48get() {
        return provideMbleCoreLogger(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
