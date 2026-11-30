package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideMbleUserInfoFactory implements e<MbleUserInfo> {
    private final j<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleUserInfoFactory(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        this.module = mbleCoreModule;
        this.mbleFeatureConfigProvider = jVar;
    }

    public static MbleCoreModule_ProvideMbleUserInfoFactory create(MbleCoreModule mbleCoreModule, j<MbleCoreFeatureConfig> jVar) {
        return new MbleCoreModule_ProvideMbleUserInfoFactory(mbleCoreModule, jVar);
    }

    public static MbleUserInfo provideMbleUserInfo(MbleCoreModule mbleCoreModule, MbleCoreFeatureConfig mbleCoreFeatureConfig) {
        return (MbleUserInfo) i.e(mbleCoreModule.provideMbleUserInfo(mbleCoreFeatureConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleUserInfo m52get() {
        return provideMbleUserInfo(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }
}
