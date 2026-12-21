package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarMarkItemAsSeenRequestHandler_Factory implements Factory<OnboardAvatarMarkItemAsSeenRequestHandler> {
    private final Provider<MarkItemAsSeenUseCase> useCaseProvider;

    private OnboardAvatarMarkItemAsSeenRequestHandler_Factory(Provider<MarkItemAsSeenUseCase> provider) {
        this.useCaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarMarkItemAsSeenRequestHandler m1681get() {
        return newInstance((MarkItemAsSeenUseCase) this.useCaseProvider.get());
    }

    public static OnboardAvatarMarkItemAsSeenRequestHandler_Factory create(Provider<MarkItemAsSeenUseCase> provider) {
        return new OnboardAvatarMarkItemAsSeenRequestHandler_Factory(provider);
    }

    public static OnboardAvatarMarkItemAsSeenRequestHandler newInstance(MarkItemAsSeenUseCase markItemAsSeenUseCase) {
        return new OnboardAvatarMarkItemAsSeenRequestHandler(markItemAsSeenUseCase);
    }
}
