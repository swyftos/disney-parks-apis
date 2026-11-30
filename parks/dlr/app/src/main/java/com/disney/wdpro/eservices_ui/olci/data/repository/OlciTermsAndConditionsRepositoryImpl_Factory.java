package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciTermsAndConditionsRepositoryImpl_Factory implements e<OlciTermsAndConditionsRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;

    private OlciTermsAndConditionsRepositoryImpl_Factory(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
    }

    public static OlciTermsAndConditionsRepositoryImpl_Factory create(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        return new OlciTermsAndConditionsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OlciTermsAndConditionsRepositoryImpl newInstance(CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource) {
        return new OlciTermsAndConditionsRepositoryImpl(checkInStaticCopiesLocalDataSource, checkInLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciTermsAndConditionsRepositoryImpl m179get() {
        return newInstance((CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get());
    }
}
