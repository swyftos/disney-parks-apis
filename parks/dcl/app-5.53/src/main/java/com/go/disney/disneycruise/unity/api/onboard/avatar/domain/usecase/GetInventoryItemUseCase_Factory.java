package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class GetInventoryItemUseCase_Factory implements Factory<GetInventoryItemUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private GetInventoryItemUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetInventoryItemUseCase m1672get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static GetInventoryItemUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new GetInventoryItemUseCase_Factory(provider);
    }

    public static GetInventoryItemUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new GetInventoryItemUseCase(avatarApiClient);
    }
}
