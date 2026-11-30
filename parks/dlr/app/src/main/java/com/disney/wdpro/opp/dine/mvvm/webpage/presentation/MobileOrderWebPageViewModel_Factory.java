package com.disney.wdpro.opp.dine.mvvm.webpage.presentation;

import com.disney.wdpro.opp.dine.mvvm.webpage.domain.use_case.GetTermsAndConditionsUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderWebPageViewModel_Factory implements e<MobileOrderWebPageViewModel> {
    private final j<GetTermsAndConditionsUseCase> termsAndConditionsUseCaseProvider;

    private MobileOrderWebPageViewModel_Factory(j<GetTermsAndConditionsUseCase> jVar) {
        this.termsAndConditionsUseCaseProvider = jVar;
    }

    public static MobileOrderWebPageViewModel_Factory create(j<GetTermsAndConditionsUseCase> jVar) {
        return new MobileOrderWebPageViewModel_Factory(jVar);
    }

    public static MobileOrderWebPageViewModel newInstance(GetTermsAndConditionsUseCase getTermsAndConditionsUseCase) {
        return new MobileOrderWebPageViewModel(getTermsAndConditionsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderWebPageViewModel m359get() {
        return newInstance((GetTermsAndConditionsUseCase) this.termsAndConditionsUseCaseProvider.get());
    }
}
