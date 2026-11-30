package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AvatarInitUseCase_Factory implements Factory<AvatarInitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private AvatarInitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public AvatarInitUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static AvatarInitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new AvatarInitUseCase_Factory(provider);
    }

    public static AvatarInitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new AvatarInitUseCase(avatarApiClient);
    }
}
