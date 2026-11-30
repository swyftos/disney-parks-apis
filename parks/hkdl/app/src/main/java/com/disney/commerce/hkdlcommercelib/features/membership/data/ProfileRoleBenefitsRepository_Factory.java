package com.disney.commerce.hkdlcommercelib.features.membership.data;

import android.content.Context;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProfileRoleBenefitsRepository_Factory implements e<ProfileRoleBenefitsRepository> {
    private final j<Context> applicationContextProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<RemoteProfileRoleBenefitsDataSource> remoteProfileRoleBenefitsDataSourceProvider;

    private ProfileRoleBenefitsRepository_Factory(j<RemoteProfileRoleBenefitsDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.remoteProfileRoleBenefitsDataSourceProvider = jVar;
        this.loginTokenRepositoryProvider = jVar2;
        this.applicationContextProvider = jVar3;
    }

    public static ProfileRoleBenefitsRepository_Factory create(j<RemoteProfileRoleBenefitsDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new ProfileRoleBenefitsRepository_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileRoleBenefitsRepository newInstance(RemoteProfileRoleBenefitsDataSource remoteProfileRoleBenefitsDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        return new ProfileRoleBenefitsRepository(remoteProfileRoleBenefitsDataSource, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileRoleBenefitsRepository m171get() {
        return newInstance((RemoteProfileRoleBenefitsDataSource) this.remoteProfileRoleBenefitsDataSourceProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (Context) this.applicationContextProvider.get());
    }
}
