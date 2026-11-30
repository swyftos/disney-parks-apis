package com.disney.hkdlprofile.domain;

import android.content.Context;
import com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteDashboardDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import com.disney.hkdlprofile.data.repository.MagicAccessesRepository;
import com.disney.hkdlprofile.data.repository.MeRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ProfileUseCase_Factory implements e<ProfileUseCase> {
    private final j<Context> applicationContextProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<MagicAccessesRepository> magicAccessesRepositoryProvider;
    private final j<MeRepository> meRepositoryProvider;
    private final j<RemoteCollectableDataSource> remoteCollectableDataSourceProvider;
    private final j<RemoteDashboardDataSource> remoteDashboardDataSourceProvider;
    private final j<RemoteLoginDataSource> remoteLoginDataSourceProvider;

    private ProfileUseCase_Factory(j<Context> jVar, j<MeRepository> jVar2, j<MagicAccessesRepository> jVar3, j<LoginTokenRepository> jVar4, j<RemoteLoginDataSource> jVar5, j<RemoteDashboardDataSource> jVar6, j<RemoteCollectableDataSource> jVar7) {
        this.applicationContextProvider = jVar;
        this.meRepositoryProvider = jVar2;
        this.magicAccessesRepositoryProvider = jVar3;
        this.loginTokenRepositoryProvider = jVar4;
        this.remoteLoginDataSourceProvider = jVar5;
        this.remoteDashboardDataSourceProvider = jVar6;
        this.remoteCollectableDataSourceProvider = jVar7;
    }

    public static ProfileUseCase_Factory create(j<Context> jVar, j<MeRepository> jVar2, j<MagicAccessesRepository> jVar3, j<LoginTokenRepository> jVar4, j<RemoteLoginDataSource> jVar5, j<RemoteDashboardDataSource> jVar6, j<RemoteCollectableDataSource> jVar7) {
        return new ProfileUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ProfileUseCase newInstance(Context context, MeRepository meRepository, MagicAccessesRepository magicAccessesRepository, LoginTokenRepository loginTokenRepository, RemoteLoginDataSource remoteLoginDataSource, RemoteDashboardDataSource remoteDashboardDataSource, RemoteCollectableDataSource remoteCollectableDataSource) {
        return new ProfileUseCase(context, meRepository, magicAccessesRepository, loginTokenRepository, remoteLoginDataSource, remoteDashboardDataSource, remoteCollectableDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileUseCase m40get() {
        return newInstance((Context) this.applicationContextProvider.get(), (MeRepository) this.meRepositoryProvider.get(), (MagicAccessesRepository) this.magicAccessesRepositoryProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (RemoteLoginDataSource) this.remoteLoginDataSourceProvider.get(), (RemoteDashboardDataSource) this.remoteDashboardDataSourceProvider.get(), (RemoteCollectableDataSource) this.remoteCollectableDataSourceProvider.get());
    }
}
