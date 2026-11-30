package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideOlciTermsAndConditionsRepositoryFactory implements e<OlciTermsAndConditionsRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideOlciTermsAndConditionsRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        this.module = resortCheckInModule;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideOlciTermsAndConditionsRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        return new ResortCheckInModule_ProvideOlciTermsAndConditionsRepositoryFactory(resortCheckInModule, jVar, jVar2);
    }

    public static OlciTermsAndConditionsRepository provideOlciTermsAndConditionsRepository(ResortCheckInModule resortCheckInModule, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource) {
        return (OlciTermsAndConditionsRepository) i.e(resortCheckInModule.provideOlciTermsAndConditionsRepository(checkInStaticCopiesLocalDataSource, checkInLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciTermsAndConditionsRepository m114get() {
        return provideOlciTermsAndConditionsRepository(this.module, (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get());
    }
}
