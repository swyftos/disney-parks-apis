package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AddOutfitUseCase_Factory implements Factory<AddOutfitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private AddOutfitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOutfitUseCase m1669get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static AddOutfitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new AddOutfitUseCase_Factory(provider);
    }

    public static AddOutfitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new AddOutfitUseCase(avatarApiClient);
    }
}
