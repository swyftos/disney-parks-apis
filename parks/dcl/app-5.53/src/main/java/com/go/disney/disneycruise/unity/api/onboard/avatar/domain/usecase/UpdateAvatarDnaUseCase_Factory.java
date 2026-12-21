package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class UpdateAvatarDnaUseCase_Factory implements Factory<UpdateAvatarDnaUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private UpdateAvatarDnaUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateAvatarDnaUseCase m1675get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static UpdateAvatarDnaUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new UpdateAvatarDnaUseCase_Factory(provider);
    }

    public static UpdateAvatarDnaUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new UpdateAvatarDnaUseCase(avatarApiClient);
    }
}
