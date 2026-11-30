package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvidesAvatarRemoteDataSourceFactory implements e<AvatarRemoteDataSource> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesAvatarRemoteDataSourceFactory(ResortCheckInModule resortCheckInModule, j<AvatarApiClient> jVar) {
        this.module = resortCheckInModule;
        this.avatarApiClientProvider = jVar;
    }

    public static ResortCheckInModule_ProvidesAvatarRemoteDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<AvatarApiClient> jVar) {
        return new ResortCheckInModule_ProvidesAvatarRemoteDataSourceFactory(resortCheckInModule, jVar);
    }

    public static AvatarRemoteDataSource providesAvatarRemoteDataSource(ResortCheckInModule resortCheckInModule, AvatarApiClient avatarApiClient) {
        return (AvatarRemoteDataSource) i.e(resortCheckInModule.providesAvatarRemoteDataSource(avatarApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarRemoteDataSource m39get() {
        return providesAvatarRemoteDataSource(this.module, (AvatarApiClient) this.avatarApiClientProvider.get());
    }
}
