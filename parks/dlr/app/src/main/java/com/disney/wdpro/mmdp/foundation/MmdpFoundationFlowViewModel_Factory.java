package com.disney.wdpro.mmdp.foundation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpFoundationFlowViewModel_Factory implements e<MmdpFoundationFlowViewModel> {
    private final j<f> authenticationManagerProvider;
    private final j<MmdpCheckEligibilityAndPassesUseCase> checkEligibilityAndPassesUseCaseProvider;
    private final j<MmdpDynamicData<MmdpCMSDocument>> cmsDynamicDataProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpIsDigitalPassEnabledForAppVersionUseCase> getDigitalPassEnabledForAppVersionProvider;

    private MmdpFoundationFlowViewModel_Factory(j<f> jVar, j<MmdpCheckEligibilityAndPassesUseCase> jVar2, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar3, j<o> jVar4, j<MmdpDynamicData<MmdpCMSDocument>> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.checkEligibilityAndPassesUseCaseProvider = jVar2;
        this.getDigitalPassEnabledForAppVersionProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.cmsDynamicDataProvider = jVar5;
    }

    public static MmdpFoundationFlowViewModel_Factory create(j<f> jVar, j<MmdpCheckEligibilityAndPassesUseCase> jVar2, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar3, j<o> jVar4, j<MmdpDynamicData<MmdpCMSDocument>> jVar5) {
        return new MmdpFoundationFlowViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MmdpFoundationFlowViewModel newInstance(f fVar, MmdpCheckEligibilityAndPassesUseCase mmdpCheckEligibilityAndPassesUseCase, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, o oVar, MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        return new MmdpFoundationFlowViewModel(fVar, mmdpCheckEligibilityAndPassesUseCase, mmdpIsDigitalPassEnabledForAppVersionUseCase, oVar, mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpFoundationFlowViewModel m185get() {
        return newInstance((f) this.authenticationManagerProvider.get(), (MmdpCheckEligibilityAndPassesUseCase) this.checkEligibilityAndPassesUseCaseProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.getDigitalPassEnabledForAppVersionProvider.get(), (o) this.crashHelperProvider.get(), (MmdpDynamicData) this.cmsDynamicDataProvider.get());
    }
}
