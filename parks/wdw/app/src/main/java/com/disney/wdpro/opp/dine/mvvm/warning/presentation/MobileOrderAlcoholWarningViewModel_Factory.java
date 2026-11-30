package com.disney.wdpro.opp.dine.mvvm.warning.presentation;

import com.disney.wdpro.opp.dine.mvvm.warning.domain.GetAlcoholWarningCopyUseCase;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderAlcoholWarningViewModel_Factory implements e<MobileOrderAlcoholWarningViewModel> {
    private final j<GetAlcoholWarningCopyUseCase> getAlcoholWarningCopyUseCaseProvider;

    private MobileOrderAlcoholWarningViewModel_Factory(j<GetAlcoholWarningCopyUseCase> jVar) {
        this.getAlcoholWarningCopyUseCaseProvider = jVar;
    }

    public static MobileOrderAlcoholWarningViewModel_Factory create(j<GetAlcoholWarningCopyUseCase> jVar) {
        return new MobileOrderAlcoholWarningViewModel_Factory(jVar);
    }

    public static MobileOrderAlcoholWarningViewModel newInstance(GetAlcoholWarningCopyUseCase getAlcoholWarningCopyUseCase) {
        return new MobileOrderAlcoholWarningViewModel(getAlcoholWarningCopyUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderAlcoholWarningViewModel m326get() {
        return newInstance((GetAlcoholWarningCopyUseCase) this.getAlcoholWarningCopyUseCaseProvider.get());
    }
}
