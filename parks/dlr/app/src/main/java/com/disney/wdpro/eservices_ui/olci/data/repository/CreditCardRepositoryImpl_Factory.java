package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CreditCardRepositoryImpl_Factory implements e<CreditCardRepositoryImpl> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<PaymentSessionLocalDataSource> paymentSessionLocalDataSourceProvider;
    private final j<PaymentSessionRemoteDataSource> paymentSessionRemoteDataSourceProvider;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<CheckInStaticCopiesLocalDataSource> staticCopiesLocalDataSourceProvider;

    private CreditCardRepositoryImpl_Factory(j<PaymentSessionRemoteDataSource> jVar, j<PaymentSessionLocalDataSource> jVar2, j<CheckInLocalDataSource> jVar3, j<CheckInStaticCopiesLocalDataSource> jVar4, j<ProfileLocalDataSource> jVar5, j<DateTimeUtils> jVar6, j<ProfileUserInfoManager> jVar7, j<OlciNewRelicUtils> jVar8) {
        this.paymentSessionRemoteDataSourceProvider = jVar;
        this.paymentSessionLocalDataSourceProvider = jVar2;
        this.checkInLocalDataSourceProvider = jVar3;
        this.staticCopiesLocalDataSourceProvider = jVar4;
        this.profileLocalDataSourceProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.profileUserInfoManagerProvider = jVar7;
        this.olciNewRelicUtilsProvider = jVar8;
    }

    public static CreditCardRepositoryImpl_Factory create(j<PaymentSessionRemoteDataSource> jVar, j<PaymentSessionLocalDataSource> jVar2, j<CheckInLocalDataSource> jVar3, j<CheckInStaticCopiesLocalDataSource> jVar4, j<ProfileLocalDataSource> jVar5, j<DateTimeUtils> jVar6, j<ProfileUserInfoManager> jVar7, j<OlciNewRelicUtils> jVar8) {
        return new CreditCardRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CreditCardRepositoryImpl newInstance(PaymentSessionRemoteDataSource paymentSessionRemoteDataSource, PaymentSessionLocalDataSource paymentSessionLocalDataSource, CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, ProfileLocalDataSource profileLocalDataSource, DateTimeUtils dateTimeUtils, ProfileUserInfoManager profileUserInfoManager, OlciNewRelicUtils olciNewRelicUtils) {
        return new CreditCardRepositoryImpl(paymentSessionRemoteDataSource, paymentSessionLocalDataSource, checkInLocalDataSource, checkInStaticCopiesLocalDataSource, profileLocalDataSource, dateTimeUtils, profileUserInfoManager, olciNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardRepositoryImpl m177get() {
        return newInstance((PaymentSessionRemoteDataSource) this.paymentSessionRemoteDataSourceProvider.get(), (PaymentSessionLocalDataSource) this.paymentSessionLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.staticCopiesLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get());
    }
}
