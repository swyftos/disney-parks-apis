package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCreditCardRepositoryFactory implements e<CreditCardRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final ResortCheckInModule module;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<PaymentSessionLocalDataSource> paymentSessionLocalDataSourceProvider;
    private final j<PaymentSessionRemoteDataSource> paymentSessionRemoteDataSourceProvider;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<CheckInStaticCopiesLocalDataSource> staticCopiesLocalDataSourceProvider;

    private ResortCheckInModule_ProvideCreditCardRepositoryFactory(ResortCheckInModule resortCheckInModule, j<PaymentSessionLocalDataSource> jVar, j<PaymentSessionRemoteDataSource> jVar2, j<CheckInLocalDataSource> jVar3, j<ProfileLocalDataSource> jVar4, j<CheckInStaticCopiesLocalDataSource> jVar5, j<DateTimeUtils> jVar6, j<ProfileUserInfoManager> jVar7, j<OlciNewRelicUtils> jVar8) {
        this.module = resortCheckInModule;
        this.paymentSessionLocalDataSourceProvider = jVar;
        this.paymentSessionRemoteDataSourceProvider = jVar2;
        this.checkInLocalDataSourceProvider = jVar3;
        this.profileLocalDataSourceProvider = jVar4;
        this.staticCopiesLocalDataSourceProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.profileUserInfoManagerProvider = jVar7;
        this.olciNewRelicUtilsProvider = jVar8;
    }

    public static ResortCheckInModule_ProvideCreditCardRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<PaymentSessionLocalDataSource> jVar, j<PaymentSessionRemoteDataSource> jVar2, j<CheckInLocalDataSource> jVar3, j<ProfileLocalDataSource> jVar4, j<CheckInStaticCopiesLocalDataSource> jVar5, j<DateTimeUtils> jVar6, j<ProfileUserInfoManager> jVar7, j<OlciNewRelicUtils> jVar8) {
        return new ResortCheckInModule_ProvideCreditCardRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CreditCardRepository provideCreditCardRepository(ResortCheckInModule resortCheckInModule, PaymentSessionLocalDataSource paymentSessionLocalDataSource, PaymentSessionRemoteDataSource paymentSessionRemoteDataSource, CheckInLocalDataSource checkInLocalDataSource, ProfileLocalDataSource profileLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, DateTimeUtils dateTimeUtils, ProfileUserInfoManager profileUserInfoManager, OlciNewRelicUtils olciNewRelicUtils) {
        return (CreditCardRepository) i.e(resortCheckInModule.provideCreditCardRepository(paymentSessionLocalDataSource, paymentSessionRemoteDataSource, checkInLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource, dateTimeUtils, profileUserInfoManager, olciNewRelicUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardRepository m110get() {
        return provideCreditCardRepository(this.module, (PaymentSessionLocalDataSource) this.paymentSessionLocalDataSourceProvider.get(), (PaymentSessionRemoteDataSource) this.paymentSessionRemoteDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.staticCopiesLocalDataSourceProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get());
    }
}
