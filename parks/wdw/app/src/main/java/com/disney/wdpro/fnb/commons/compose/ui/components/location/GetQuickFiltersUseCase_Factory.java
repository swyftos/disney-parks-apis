package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class GetQuickFiltersUseCase_Factory implements e<GetQuickFiltersUseCase> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<MobileOrderHomeResourceWrapper> localCopyProvider;
    private final j<MobileOrderCopyRepository> remoteCopyProvider;

    private GetQuickFiltersUseCase_Factory(j<MobileOrderFiltersRepository> jVar, j<MobileOrderCopyRepository> jVar2, j<MobileOrderHomeResourceWrapper> jVar3) {
        this.filtersRepositoryProvider = jVar;
        this.remoteCopyProvider = jVar2;
        this.localCopyProvider = jVar3;
    }

    public static GetQuickFiltersUseCase_Factory create(j<MobileOrderFiltersRepository> jVar, j<MobileOrderCopyRepository> jVar2, j<MobileOrderHomeResourceWrapper> jVar3) {
        return new GetQuickFiltersUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static GetQuickFiltersUseCase newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository, MobileOrderCopyRepository mobileOrderCopyRepository, MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper) {
        return new GetQuickFiltersUseCase(mobileOrderFiltersRepository, mobileOrderCopyRepository, mobileOrderHomeResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetQuickFiltersUseCase m154get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (MobileOrderCopyRepository) this.remoteCopyProvider.get(), (MobileOrderHomeResourceWrapper) this.localCopyProvider.get());
    }
}
