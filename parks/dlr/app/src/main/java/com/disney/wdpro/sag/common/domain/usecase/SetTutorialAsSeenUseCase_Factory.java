package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.util.SagSharedPreferencesManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SetTutorialAsSeenUseCase_Factory implements e<SetTutorialAsSeenUseCase> {
    private final j<f> authenticationManagerProvider;
    private final j<SagSharedPreferencesManager> preferencesManagerProvider;

    private SetTutorialAsSeenUseCase_Factory(j<f> jVar, j<SagSharedPreferencesManager> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.preferencesManagerProvider = jVar2;
    }

    public static SetTutorialAsSeenUseCase_Factory create(j<f> jVar, j<SagSharedPreferencesManager> jVar2) {
        return new SetTutorialAsSeenUseCase_Factory(jVar, jVar2);
    }

    public static SetTutorialAsSeenUseCase newInstance(f fVar, SagSharedPreferencesManager sagSharedPreferencesManager) {
        return new SetTutorialAsSeenUseCase(fVar, sagSharedPreferencesManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SetTutorialAsSeenUseCase m156get() {
        return newInstance((f) this.authenticationManagerProvider.get(), (SagSharedPreferencesManager) this.preferencesManagerProvider.get());
    }
}
