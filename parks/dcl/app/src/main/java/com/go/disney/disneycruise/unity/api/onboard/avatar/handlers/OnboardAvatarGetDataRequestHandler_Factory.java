package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarGetDataRequestHandler_Factory implements Factory<OnboardAvatarGetDataRequestHandler> {
    private final Provider<GetAvatarDataUseCase> getAvatarDataUseCaseProvider;

    private OnboardAvatarGetDataRequestHandler_Factory(Provider<GetAvatarDataUseCase> provider) {
        this.getAvatarDataUseCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarGetDataRequestHandler get() {
        return newInstance(this.getAvatarDataUseCaseProvider.get());
    }

    public static OnboardAvatarGetDataRequestHandler_Factory create(Provider<GetAvatarDataUseCase> provider) {
        return new OnboardAvatarGetDataRequestHandler_Factory(provider);
    }

    public static OnboardAvatarGetDataRequestHandler newInstance(GetAvatarDataUseCase getAvatarDataUseCase) {
        return new OnboardAvatarGetDataRequestHandler(getAvatarDataUseCase);
    }
}
