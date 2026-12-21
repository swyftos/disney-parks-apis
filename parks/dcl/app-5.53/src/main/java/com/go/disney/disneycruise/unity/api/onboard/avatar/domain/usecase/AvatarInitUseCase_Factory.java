package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AvatarInitUseCase_Factory implements Factory<AvatarInitUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private AvatarInitUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarInitUseCase m1670get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static AvatarInitUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new AvatarInitUseCase_Factory(provider);
    }

    public static AvatarInitUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new AvatarInitUseCase(avatarApiClient);
    }
}
