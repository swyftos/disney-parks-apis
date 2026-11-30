package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class GetAvatarDataUseCase_Factory implements Factory<GetAvatarDataUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private GetAvatarDataUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public GetAvatarDataUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static GetAvatarDataUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new GetAvatarDataUseCase_Factory(provider);
    }

    public static GetAvatarDataUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new GetAvatarDataUseCase(avatarApiClient);
    }
}
