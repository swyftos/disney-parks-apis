package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AvatarInitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarInitRequestHandler_Factory implements Factory<OnboardAvatarInitRequestHandler> {
    private final Provider<AvatarInitUseCase> useCaseProvider;

    private OnboardAvatarInitRequestHandler_Factory(Provider<AvatarInitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarInitRequestHandler get() {
        return newInstance(this.useCaseProvider.get());
    }

    public static OnboardAvatarInitRequestHandler_Factory create(Provider<AvatarInitUseCase> provider) {
        return new OnboardAvatarInitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarInitRequestHandler newInstance(AvatarInitUseCase avatarInitUseCase) {
        return new OnboardAvatarInitRequestHandler(avatarInitUseCase);
    }
}
