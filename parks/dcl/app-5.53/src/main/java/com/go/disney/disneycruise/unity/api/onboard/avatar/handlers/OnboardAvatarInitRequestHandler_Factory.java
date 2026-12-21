package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AvatarInitUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarInitRequestHandler_Factory implements Factory<OnboardAvatarInitRequestHandler> {
    private final Provider<AvatarInitUseCase> useCaseProvider;

    private OnboardAvatarInitRequestHandler_Factory(Provider<AvatarInitUseCase> provider) {
        this.useCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarInitRequestHandler m1680get() {
        return newInstance((AvatarInitUseCase) this.useCaseProvider.get());
    }

    public static OnboardAvatarInitRequestHandler_Factory create(Provider<AvatarInitUseCase> provider) {
        return new OnboardAvatarInitRequestHandler_Factory(provider);
    }

    public static OnboardAvatarInitRequestHandler newInstance(AvatarInitUseCase avatarInitUseCase) {
        return new OnboardAvatarInitRequestHandler(avatarInitUseCase);
    }
}
