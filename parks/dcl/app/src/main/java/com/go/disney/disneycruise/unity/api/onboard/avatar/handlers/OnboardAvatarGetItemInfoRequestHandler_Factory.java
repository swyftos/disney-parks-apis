package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetInventoryItemUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarGetItemInfoRequestHandler_Factory implements Factory<OnboardAvatarGetItemInfoRequestHandler> {
    private final Provider<GetInventoryItemUseCase> useCaseProvider;

    private OnboardAvatarGetItemInfoRequestHandler_Factory(Provider<GetInventoryItemUseCase> provider) {
        this.useCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarGetItemInfoRequestHandler get() {
        return newInstance(this.useCaseProvider.get());
    }

    public static OnboardAvatarGetItemInfoRequestHandler_Factory create(Provider<GetInventoryItemUseCase> provider) {
        return new OnboardAvatarGetItemInfoRequestHandler_Factory(provider);
    }

    public static OnboardAvatarGetItemInfoRequestHandler newInstance(GetInventoryItemUseCase getInventoryItemUseCase) {
        return new OnboardAvatarGetItemInfoRequestHandler(getInventoryItemUseCase);
    }
}
