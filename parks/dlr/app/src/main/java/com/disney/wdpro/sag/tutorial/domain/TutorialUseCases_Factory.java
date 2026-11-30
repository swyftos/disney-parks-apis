package com.disney.wdpro.sag.tutorial.domain;

import com.disney.wdpro.sag.common.domain.usecase.IsTutorialAlreadySeenUseCase;
import com.disney.wdpro.sag.common.domain.usecase.SetTutorialAsSeenUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class TutorialUseCases_Factory implements e<TutorialUseCases> {
    private final j<IsTutorialAlreadySeenUseCase> isTutorialAlreadySeenProvider;
    private final j<SetTutorialAsSeenUseCase> setTutorialAsSeenProvider;

    private TutorialUseCases_Factory(j<IsTutorialAlreadySeenUseCase> jVar, j<SetTutorialAsSeenUseCase> jVar2) {
        this.isTutorialAlreadySeenProvider = jVar;
        this.setTutorialAsSeenProvider = jVar2;
    }

    public static TutorialUseCases_Factory create(j<IsTutorialAlreadySeenUseCase> jVar, j<SetTutorialAsSeenUseCase> jVar2) {
        return new TutorialUseCases_Factory(jVar, jVar2);
    }

    public static TutorialUseCases newInstance(IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase, SetTutorialAsSeenUseCase setTutorialAsSeenUseCase) {
        return new TutorialUseCases(isTutorialAlreadySeenUseCase, setTutorialAsSeenUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TutorialUseCases m328get() {
        return newInstance((IsTutorialAlreadySeenUseCase) this.isTutorialAlreadySeenProvider.get(), (SetTutorialAsSeenUseCase) this.setTutorialAsSeenProvider.get());
    }
}
