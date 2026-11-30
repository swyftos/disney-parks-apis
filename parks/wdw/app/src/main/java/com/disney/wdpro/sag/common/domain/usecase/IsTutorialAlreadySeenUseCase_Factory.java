package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.util.SagSharedPreferencesManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class IsTutorialAlreadySeenUseCase_Factory implements e<IsTutorialAlreadySeenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<SagSharedPreferencesManager> preferencesManagerProvider;

    private IsTutorialAlreadySeenUseCase_Factory(j<AuthenticationManager> jVar, j<SagSharedPreferencesManager> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.preferencesManagerProvider = jVar2;
    }

    public static IsTutorialAlreadySeenUseCase_Factory create(j<AuthenticationManager> jVar, j<SagSharedPreferencesManager> jVar2) {
        return new IsTutorialAlreadySeenUseCase_Factory(jVar, jVar2);
    }

    public static IsTutorialAlreadySeenUseCase newInstance(AuthenticationManager authenticationManager, SagSharedPreferencesManager sagSharedPreferencesManager) {
        return new IsTutorialAlreadySeenUseCase(authenticationManager, sagSharedPreferencesManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IsTutorialAlreadySeenUseCase m56get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (SagSharedPreferencesManager) this.preferencesManagerProvider.get());
    }
}
