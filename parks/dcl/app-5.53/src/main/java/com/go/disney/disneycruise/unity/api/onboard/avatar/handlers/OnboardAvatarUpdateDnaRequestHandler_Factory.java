package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.UpdateAvatarDnaUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarUpdateDnaRequestHandler_Factory implements Factory<OnboardAvatarUpdateDnaRequestHandler> {
    private final Provider<UpdateAvatarDnaUseCase> updateAvatarDnaUseCaseProvider;

    private OnboardAvatarUpdateDnaRequestHandler_Factory(Provider<UpdateAvatarDnaUseCase> provider) {
        this.updateAvatarDnaUseCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarUpdateDnaRequestHandler m1684get() {
        return newInstance((UpdateAvatarDnaUseCase) this.updateAvatarDnaUseCaseProvider.get());
    }

    public static OnboardAvatarUpdateDnaRequestHandler_Factory create(Provider<UpdateAvatarDnaUseCase> provider) {
        return new OnboardAvatarUpdateDnaRequestHandler_Factory(provider);
    }

    public static OnboardAvatarUpdateDnaRequestHandler newInstance(UpdateAvatarDnaUseCase updateAvatarDnaUseCase) {
        return new OnboardAvatarUpdateDnaRequestHandler(updateAvatarDnaUseCase);
    }
}
