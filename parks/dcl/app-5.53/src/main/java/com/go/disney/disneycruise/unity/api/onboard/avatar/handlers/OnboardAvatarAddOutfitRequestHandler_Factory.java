package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AddOutfitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarAddOutfitRequestHandler_Factory implements Factory<OnboardAvatarAddOutfitRequestHandler> {
    private final Provider<AddOutfitUseCase> useCaseProvider;

    private OnboardAvatarAddOutfitRequestHandler_Factory(Provider<AddOutfitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarAddOutfitRequestHandler m1676get() {
        return newInstance((AddOutfitUseCase) this.useCaseProvider.get());
    }

    public static OnboardAvatarAddOutfitRequestHandler_Factory create(Provider<AddOutfitUseCase> provider) {
        return new OnboardAvatarAddOutfitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarAddOutfitRequestHandler newInstance(AddOutfitUseCase addOutfitUseCase) {
        return new OnboardAvatarAddOutfitRequestHandler(addOutfitUseCase);
    }
}
