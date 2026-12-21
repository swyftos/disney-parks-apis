package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetInventoryItemUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarGetItemInfoRequestHandler_Factory implements Factory<OnboardAvatarGetItemInfoRequestHandler> {
    private final Provider<GetInventoryItemUseCase> useCaseProvider;

    private OnboardAvatarGetItemInfoRequestHandler_Factory(Provider<GetInventoryItemUseCase> provider) {
        this.useCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarGetItemInfoRequestHandler m1679get() {
        return newInstance((GetInventoryItemUseCase) this.useCaseProvider.get());
    }

    public static OnboardAvatarGetItemInfoRequestHandler_Factory create(Provider<GetInventoryItemUseCase> provider) {
        return new OnboardAvatarGetItemInfoRequestHandler_Factory(provider);
    }

    public static OnboardAvatarGetItemInfoRequestHandler newInstance(GetInventoryItemUseCase getInventoryItemUseCase) {
        return new OnboardAvatarGetItemInfoRequestHandler(getInventoryItemUseCase);
    }
}
