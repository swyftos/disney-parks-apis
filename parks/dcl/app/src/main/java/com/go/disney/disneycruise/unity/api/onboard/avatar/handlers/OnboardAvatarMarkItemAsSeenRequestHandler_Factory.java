package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarMarkItemAsSeenRequestHandler_Factory implements Factory<OnboardAvatarMarkItemAsSeenRequestHandler> {
    private final Provider<MarkItemAsSeenUseCase> useCaseProvider;

    private OnboardAvatarMarkItemAsSeenRequestHandler_Factory(Provider<MarkItemAsSeenUseCase> provider) {
        this.useCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnboardAvatarMarkItemAsSeenRequestHandler get() {
        return newInstance(this.useCaseProvider.get());
    }

    public static OnboardAvatarMarkItemAsSeenRequestHandler_Factory create(Provider<MarkItemAsSeenUseCase> provider) {
        return new OnboardAvatarMarkItemAsSeenRequestHandler_Factory(provider);
    }

    public static OnboardAvatarMarkItemAsSeenRequestHandler newInstance(MarkItemAsSeenUseCase markItemAsSeenUseCase) {
        return new OnboardAvatarMarkItemAsSeenRequestHandler(markItemAsSeenUseCase);
    }
}
