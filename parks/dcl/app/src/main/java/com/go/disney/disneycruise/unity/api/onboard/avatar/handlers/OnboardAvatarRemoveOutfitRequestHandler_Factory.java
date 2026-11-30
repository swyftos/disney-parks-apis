package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.RemoveOutfitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarRemoveOutfitRequestHandler_Factory implements Factory<OnboardAvatarRemoveOutfitRequestHandler> {
    private final Provider<RemoveOutfitUseCase> useCaseProvider;

    private OnboardAvatarRemoveOutfitRequestHandler_Factory(Provider<RemoveOutfitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarRemoveOutfitRequestHandler get() {
        return newInstance(this.useCaseProvider.get());
    }

    public static OnboardAvatarRemoveOutfitRequestHandler_Factory create(Provider<RemoveOutfitUseCase> provider) {
        return new OnboardAvatarRemoveOutfitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarRemoveOutfitRequestHandler newInstance(RemoveOutfitUseCase removeOutfitUseCase) {
        return new OnboardAvatarRemoveOutfitRequestHandler(removeOutfitUseCase);
    }
}
