package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarGetDataRequestHandler_Factory implements Factory<OnboardAvatarGetDataRequestHandler> {
    private final Provider<GetAvatarDataUseCase> getAvatarDataUseCaseProvider;

    private OnboardAvatarGetDataRequestHandler_Factory(Provider<GetAvatarDataUseCase> provider) {
        this.getAvatarDataUseCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarGetDataRequestHandler m1678get() {
        return newInstance((GetAvatarDataUseCase) this.getAvatarDataUseCaseProvider.get());
    }

    public static OnboardAvatarGetDataRequestHandler_Factory create(Provider<GetAvatarDataUseCase> provider) {
        return new OnboardAvatarGetDataRequestHandler_Factory(provider);
    }

    public static OnboardAvatarGetDataRequestHandler newInstance(GetAvatarDataUseCase getAvatarDataUseCase) {
        return new OnboardAvatarGetDataRequestHandler(getAvatarDataUseCase);
    }
}
