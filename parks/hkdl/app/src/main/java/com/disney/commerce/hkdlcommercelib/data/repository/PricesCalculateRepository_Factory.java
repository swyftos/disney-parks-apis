package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemotePricesCalculateDataSource;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PricesCalculateRepository_Factory implements e<PricesCalculateRepository> {
    private final j<Context> applicationContextProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<RemotePricesCalculateDataSource> remotePricesCalculateDataSourceProvider;

    private PricesCalculateRepository_Factory(j<RemotePricesCalculateDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.remotePricesCalculateDataSourceProvider = jVar;
        this.loginTokenRepositoryProvider = jVar2;
        this.applicationContextProvider = jVar3;
    }

    public static PricesCalculateRepository_Factory create(j<RemotePricesCalculateDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new PricesCalculateRepository_Factory(jVar, jVar2, jVar3);
    }

    public static PricesCalculateRepository newInstance(RemotePricesCalculateDataSource remotePricesCalculateDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        return new PricesCalculateRepository(remotePricesCalculateDataSource, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PricesCalculateRepository m24get() {
        return newInstance((RemotePricesCalculateDataSource) this.remotePricesCalculateDataSourceProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (Context) this.applicationContextProvider.get());
    }
}
