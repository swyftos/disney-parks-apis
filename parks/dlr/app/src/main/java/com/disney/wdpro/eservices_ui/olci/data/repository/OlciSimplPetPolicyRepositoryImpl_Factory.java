package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciSimplPetPolicyRepositoryImpl_Factory implements e<OlciSimplPetPolicyRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesRepositoryProvider;

    private OlciSimplPetPolicyRepositoryImpl_Factory(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        this.checkInStaticCopiesRepositoryProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
    }

    public static OlciSimplPetPolicyRepositoryImpl_Factory create(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        return new OlciSimplPetPolicyRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OlciSimplPetPolicyRepositoryImpl newInstance(CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource) {
        return new OlciSimplPetPolicyRepositoryImpl(checkInStaticCopiesLocalDataSource, checkInLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciSimplPetPolicyRepositoryImpl m178get() {
        return newInstance((CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesRepositoryProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get());
    }
}
