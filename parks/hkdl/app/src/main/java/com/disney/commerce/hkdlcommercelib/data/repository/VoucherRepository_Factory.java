package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteVoucherDataSource;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class VoucherRepository_Factory implements e<VoucherRepository> {
    private final j<Context> applicationContextProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<RemoteVoucherDataSource> remoteVoucherDataSourceProvider;

    private VoucherRepository_Factory(j<RemoteVoucherDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        this.remoteVoucherDataSourceProvider = jVar;
        this.loginTokenRepositoryProvider = jVar2;
        this.applicationContextProvider = jVar3;
    }

    public static VoucherRepository_Factory create(j<RemoteVoucherDataSource> jVar, j<LoginTokenRepository> jVar2, j<Context> jVar3) {
        return new VoucherRepository_Factory(jVar, jVar2, jVar3);
    }

    public static VoucherRepository newInstance(RemoteVoucherDataSource remoteVoucherDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        return new VoucherRepository(remoteVoucherDataSource, loginTokenRepository, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoucherRepository m32get() {
        return newInstance((RemoteVoucherDataSource) this.remoteVoucherDataSourceProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (Context) this.applicationContextProvider.get());
    }
}
