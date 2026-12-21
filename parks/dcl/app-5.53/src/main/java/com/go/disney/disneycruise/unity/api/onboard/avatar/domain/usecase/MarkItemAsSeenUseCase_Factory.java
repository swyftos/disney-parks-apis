package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MarkItemAsSeenUseCase_Factory implements Factory<MarkItemAsSeenUseCase> {
    private final Provider<AvatarApiClient> clientProvider;

    private MarkItemAsSeenUseCase_Factory(Provider<AvatarApiClient> provider) {
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MarkItemAsSeenUseCase m1673get() {
        return newInstance((AvatarApiClient) this.clientProvider.get());
    }

    public static MarkItemAsSeenUseCase_Factory create(Provider<AvatarApiClient> provider) {
        return new MarkItemAsSeenUseCase_Factory(provider);
    }

    public static MarkItemAsSeenUseCase newInstance(AvatarApiClient avatarApiClient) {
        return new MarkItemAsSeenUseCase(avatarApiClient);
    }
}
