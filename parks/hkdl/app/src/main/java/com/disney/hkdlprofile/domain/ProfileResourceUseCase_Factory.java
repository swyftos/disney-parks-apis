package com.disney.hkdlprofile.domain;

import com.disney.hkdlprofile.data.datasource.RemoteQrCodeDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ProfileResourceUseCase_Factory implements e<ProfileResourceUseCase> {
    private final j<RemoteQrCodeDataSource> remoteQrCodeDataSourceProvider;

    private ProfileResourceUseCase_Factory(j<RemoteQrCodeDataSource> jVar) {
        this.remoteQrCodeDataSourceProvider = jVar;
    }

    public static ProfileResourceUseCase_Factory create(j<RemoteQrCodeDataSource> jVar) {
        return new ProfileResourceUseCase_Factory(jVar);
    }

    public static ProfileResourceUseCase newInstance(RemoteQrCodeDataSource remoteQrCodeDataSource) {
        return new ProfileResourceUseCase(remoteQrCodeDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileResourceUseCase m39get() {
        return newInstance((RemoteQrCodeDataSource) this.remoteQrCodeDataSourceProvider.get());
    }
}
