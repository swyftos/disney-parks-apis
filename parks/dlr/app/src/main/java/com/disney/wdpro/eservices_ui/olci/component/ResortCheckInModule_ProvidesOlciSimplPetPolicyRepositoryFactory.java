package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesOlciSimplPetPolicyRepositoryFactory implements e<OlciSimplPetPolicyRepository> {
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesOlciSimplPetPolicyRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        this.module = resortCheckInModule;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
    }

    public static ResortCheckInModule_ProvidesOlciSimplPetPolicyRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2) {
        return new ResortCheckInModule_ProvidesOlciSimplPetPolicyRepositoryFactory(resortCheckInModule, jVar, jVar2);
    }

    public static OlciSimplPetPolicyRepository providesOlciSimplPetPolicyRepository(ResortCheckInModule resortCheckInModule, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource) {
        return (OlciSimplPetPolicyRepository) i.e(resortCheckInModule.providesOlciSimplPetPolicyRepository(checkInStaticCopiesLocalDataSource, checkInLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciSimplPetPolicyRepository m141get() {
        return providesOlciSimplPetPolicyRepository(this.module, (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get());
    }
}
