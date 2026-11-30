package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class UpdateAvatarDnaUseCase_Factory implements Factory<UpdateAvatarDnaUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private UpdateAvatarDnaUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    @Override // javax.inject.Provider
    public UpdateAvatarDnaUseCase get() {
        return newInstance(this.clientProvider.get());
    }

    public static UpdateAvatarDnaUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new UpdateAvatarDnaUseCase_Factory(provider);
    }

    public static UpdateAvatarDnaUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new UpdateAvatarDnaUseCase(avatarApiClient);
    }
}
