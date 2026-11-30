package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AddOutfitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarAddOutfitRequestHandler_Factory implements Factory<OnboardAvatarAddOutfitRequestHandler> {
    private final Provider<AddOutfitUseCase> useCaseProvider;

    private OnboardAvatarAddOutfitRequestHandler_Factory(Provider<AddOutfitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarAddOutfitRequestHandler get() {
        return newInstance(this.useCaseProvider.get());
    }

    public static OnboardAvatarAddOutfitRequestHandler_Factory create(Provider<AddOutfitUseCase> provider) {
        return new OnboardAvatarAddOutfitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarAddOutfitRequestHandler newInstance(AddOutfitUseCase addOutfitUseCase) {
        return new OnboardAvatarAddOutfitRequestHandler(addOutfitUseCase);
    }
}
