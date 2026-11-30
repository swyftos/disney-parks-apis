package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AddOutfitUseCase_Factory implements Factory<AddOutfitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private AddOutfitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public AddOutfitUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static AddOutfitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new AddOutfitUseCase_Factory(provider);
    }

    public static AddOutfitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new AddOutfitUseCase(avatarApiClient);
    }
}
