package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.util.SagSharedPreferencesManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class SetTutorialAsSeenUseCase_Factory implements e<SetTutorialAsSeenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<SagSharedPreferencesManager> preferencesManagerProvider;

    private SetTutorialAsSeenUseCase_Factory(j<AuthenticationManager> jVar, j<SagSharedPreferencesManager> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.preferencesManagerProvider = jVar2;
    }

    public static SetTutorialAsSeenUseCase_Factory create(j<AuthenticationManager> jVar, j<SagSharedPreferencesManager> jVar2) {
        return new SetTutorialAsSeenUseCase_Factory(jVar, jVar2);
    }

    public static SetTutorialAsSeenUseCase newInstance(AuthenticationManager authenticationManager, SagSharedPreferencesManager sagSharedPreferencesManager) {
        return new SetTutorialAsSeenUseCase(authenticationManager, sagSharedPreferencesManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SetTutorialAsSeenUseCase m57get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (SagSharedPreferencesManager) this.preferencesManagerProvider.get());
    }
}
