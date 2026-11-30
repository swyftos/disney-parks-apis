package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RemoveOutfitUseCase_Factory implements Factory<RemoveOutfitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private RemoveOutfitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public RemoveOutfitUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static RemoveOutfitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new RemoveOutfitUseCase_Factory(provider);
    }

    public static RemoveOutfitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new RemoveOutfitUseCase(avatarApiClient);
    }
}
