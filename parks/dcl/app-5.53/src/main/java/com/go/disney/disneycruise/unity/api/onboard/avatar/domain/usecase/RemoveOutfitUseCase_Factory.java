package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RemoveOutfitUseCase_Factory implements Factory<RemoveOutfitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private RemoveOutfitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoveOutfitUseCase m1674get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static RemoveOutfitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new RemoveOutfitUseCase_Factory(provider);
    }

    public static RemoveOutfitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new RemoveOutfitUseCase(avatarApiClient);
    }
}
