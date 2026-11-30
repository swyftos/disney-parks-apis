package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.UpdateAvatarDnaUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarUpdateDnaRequestHandler_Factory implements Factory<OnboardAvatarUpdateDnaRequestHandler> {
    private final Provider<UpdateAvatarDnaUseCase> updateAvatarDnaUseCaseProvider;

    private OnboardAvatarUpdateDnaRequestHandler_Factory(Provider<UpdateAvatarDnaUseCase> provider) {
        this.updateAvatarDnaUseCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarUpdateDnaRequestHandler get() {
        return newInstance(this.updateAvatarDnaUseCaseProvider.get());
    }

    public static OnboardAvatarUpdateDnaRequestHandler_Factory create(Provider<UpdateAvatarDnaUseCase> provider) {
        return new OnboardAvatarUpdateDnaRequestHandler_Factory(provider);
    }

    public static OnboardAvatarUpdateDnaRequestHandler newInstance(UpdateAvatarDnaUseCase updateAvatarDnaUseCase) {
        return new OnboardAvatarUpdateDnaRequestHandler(updateAvatarDnaUseCase);
    }
}
