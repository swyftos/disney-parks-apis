package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CheckOutRepository_Factory implements e<CheckOutRepository> {
    private final j<Context> applicationContextProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<RemoteCheckOutDataSource> remoteCheckOutDataSourceProvider;

    private CheckOutRepository_Factory(j<RemoteCheckOutDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.remoteCheckOutDataSourceProvider = jVar;
        this.loginTokenRepositoryProvider = jVar2;
        this.applicationContextProvider = jVar3;
    }

    public static CheckOutRepository_Factory create(j<RemoteCheckOutDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new CheckOutRepository_Factory(jVar, jVar2, jVar3);
    }

    public static CheckOutRepository newInstance(RemoteCheckOutDataSource remoteCheckOutDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        return new CheckOutRepository(remoteCheckOutDataSource, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckOutRepository m21get() {
        return newInstance((RemoteCheckOutDataSource) this.remoteCheckOutDataSourceProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (Context) this.applicationContextProvider.get());
    }
}
