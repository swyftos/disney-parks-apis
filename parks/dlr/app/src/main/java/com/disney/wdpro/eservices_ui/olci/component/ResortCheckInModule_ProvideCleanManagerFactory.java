package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.CleanManager;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCleanManagerFactory implements e<CleanManager> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final ResortCheckInModule module;
    private final j<PaymentSessionLocalDataSource> paymentSessionLocalDataSourceProvider;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;
    private final j<StaticContentLocalDataSource> staticContentLocalDataSourceProvider;

    private ResortCheckInModule_ProvideCleanManagerFactory(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<StaticContentLocalDataSource> jVar2, j<ProfileLocalDataSource> jVar3, j<PaymentSessionLocalDataSource> jVar4) {
        this.module = resortCheckInModule;
        this.checkInLocalDataSourceProvider = jVar;
        this.staticContentLocalDataSourceProvider = jVar2;
        this.profileLocalDataSourceProvider = jVar3;
        this.paymentSessionLocalDataSourceProvider = jVar4;
    }

    public static ResortCheckInModule_ProvideCleanManagerFactory create(ResortCheckInModule resortCheckInModule, j<CheckInLocalDataSource> jVar, j<StaticContentLocalDataSource> jVar2, j<ProfileLocalDataSource> jVar3, j<PaymentSessionLocalDataSource> jVar4) {
        return new ResortCheckInModule_ProvideCleanManagerFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CleanManager provideCleanManager(ResortCheckInModule resortCheckInModule, CheckInLocalDataSource checkInLocalDataSource, StaticContentLocalDataSource staticContentLocalDataSource, ProfileLocalDataSource profileLocalDataSource, PaymentSessionLocalDataSource paymentSessionLocalDataSource) {
        return (CleanManager) i.e(resortCheckInModule.provideCleanManager(checkInLocalDataSource, staticContentLocalDataSource, profileLocalDataSource, paymentSessionLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CleanManager m109get() {
        return provideCleanManager(this.module, (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (StaticContentLocalDataSource) this.staticContentLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (PaymentSessionLocalDataSource) this.paymentSessionLocalDataSourceProvider.get());
    }
}
