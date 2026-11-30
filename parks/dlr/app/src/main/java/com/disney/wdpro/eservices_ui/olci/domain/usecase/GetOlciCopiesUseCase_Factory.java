package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class GetOlciCopiesUseCase_Factory implements e<GetOlciCopiesUseCase> {
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final j<CheckInStaticCopiesRepository> checkInStaticCopiesRepositoryProvider;

    private GetOlciCopiesUseCase_Factory(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInStaticCopiesRepository> jVar2) {
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesRepositoryProvider = jVar2;
    }

    public static GetOlciCopiesUseCase_Factory create(j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInStaticCopiesRepository> jVar2) {
        return new GetOlciCopiesUseCase_Factory(jVar, jVar2);
    }

    public static GetOlciCopiesUseCase newInstance(CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInStaticCopiesRepository checkInStaticCopiesRepository) {
        return new GetOlciCopiesUseCase(checkInStaticCopiesLocalDataSource, checkInStaticCopiesRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetOlciCopiesUseCase m242get() {
        return newInstance((CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInStaticCopiesRepository) this.checkInStaticCopiesRepositoryProvider.get());
    }
}
