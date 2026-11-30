package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MarkItemAsSeenUseCase_Factory implements Factory<MarkItemAsSeenUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private MarkItemAsSeenUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public MarkItemAsSeenUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static MarkItemAsSeenUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new MarkItemAsSeenUseCase_Factory(provider);
    }

    public static MarkItemAsSeenUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new MarkItemAsSeenUseCase(avatarApiClient);
    }
}
