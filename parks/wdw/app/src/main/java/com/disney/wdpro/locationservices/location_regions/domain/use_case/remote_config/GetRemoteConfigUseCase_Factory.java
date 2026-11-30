package com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class GetRemoteConfigUseCase_Factory implements e<GetRemoteConfigUseCase> {
    private final j<RemoteConfigRepository> repoProvider;

    private GetRemoteConfigUseCase_Factory(j<RemoteConfigRepository> jVar) {
        this.repoProvider = jVar;
    }

    public static GetRemoteConfigUseCase_Factory create(j<RemoteConfigRepository> jVar) {
        return new GetRemoteConfigUseCase_Factory(jVar);
    }

    public static GetRemoteConfigUseCase newInstance(RemoteConfigRepository remoteConfigRepository) {
        return new GetRemoteConfigUseCase(remoteConfigRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetRemoteConfigUseCase m181get() {
        return newInstance((RemoteConfigRepository) this.repoProvider.get());
    }
}
