package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.RemoveOutfitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarRemoveOutfitRequestHandler_Factory implements Factory<OnboardAvatarRemoveOutfitRequestHandler> {
    private final Provider<RemoveOutfitUseCase> useCaseProvider;

    private OnboardAvatarRemoveOutfitRequestHandler_Factory(Provider<RemoveOutfitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarRemoveOutfitRequestHandler m1683get() {
        return newInstance((RemoveOutfitUseCase) this.useCaseProvider.get());
    }

    public static OnboardAvatarRemoveOutfitRequestHandler_Factory create(Provider<RemoveOutfitUseCase> provider) {
        return new OnboardAvatarRemoveOutfitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarRemoveOutfitRequestHandler newInstance(RemoveOutfitUseCase removeOutfitUseCase) {
        return new OnboardAvatarRemoveOutfitRequestHandler(removeOutfitUseCase);
    }
}
