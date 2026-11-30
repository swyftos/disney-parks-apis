package com.disney.wdpro.mmdp.foundation;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpFoundationFlowViewModel_Factory implements e<MmdpFoundationFlowViewModel> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MmdpCheckEligibilityAndPassesUseCase> checkEligibilityAndPassesUseCaseProvider;
    private final j<MmdpDynamicData<MmdpCMSDocument>> cmsDynamicDataProvider;
    private final j<n> crashHelperProvider;
    private final j<MmdpIsDigitalPassEnabledForAppVersionUseCase> getDigitalPassEnabledForAppVersionProvider;

    private MmdpFoundationFlowViewModel_Factory(j<AuthenticationManager> jVar, j<MmdpCheckEligibilityAndPassesUseCase> jVar2, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar3, j<n> jVar4, j<MmdpDynamicData<MmdpCMSDocument>> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.checkEligibilityAndPassesUseCaseProvider = jVar2;
        this.getDigitalPassEnabledForAppVersionProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.cmsDynamicDataProvider = jVar5;
    }

    public static MmdpFoundationFlowViewModel_Factory create(j<AuthenticationManager> jVar, j<MmdpCheckEligibilityAndPassesUseCase> jVar2, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar3, j<n> jVar4, j<MmdpDynamicData<MmdpCMSDocument>> jVar5) {
        return new MmdpFoundationFlowViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MmdpFoundationFlowViewModel newInstance(AuthenticationManager authenticationManager, MmdpCheckEligibilityAndPassesUseCase mmdpCheckEligibilityAndPassesUseCase, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, n nVar, MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        return new MmdpFoundationFlowViewModel(authenticationManager, mmdpCheckEligibilityAndPassesUseCase, mmdpIsDigitalPassEnabledForAppVersionUseCase, nVar, mmdpDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpFoundationFlowViewModel m185get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (MmdpCheckEligibilityAndPassesUseCase) this.checkEligibilityAndPassesUseCaseProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.getDigitalPassEnabledForAppVersionProvider.get(), (n) this.crashHelperProvider.get(), (MmdpDynamicData) this.cmsDynamicDataProvider.get());
    }
}
