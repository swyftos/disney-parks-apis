package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class GetHomeListTogglesUseCase_Factory implements e<GetHomeListTogglesUseCase> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<MobileOrderCopyRepository> remoteCopyProvider;

    private GetHomeListTogglesUseCase_Factory(j<MobileOrderCopyRepository> jVar, j<MobileOrderFiltersRepository> jVar2) {
        this.remoteCopyProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
    }

    public static GetHomeListTogglesUseCase_Factory create(j<MobileOrderCopyRepository> jVar, j<MobileOrderFiltersRepository> jVar2) {
        return new GetHomeListTogglesUseCase_Factory(jVar, jVar2);
    }

    public static GetHomeListTogglesUseCase newInstance(MobileOrderCopyRepository mobileOrderCopyRepository, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new GetHomeListTogglesUseCase(mobileOrderCopyRepository, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetHomeListTogglesUseCase m153get() {
        return newInstance((MobileOrderCopyRepository) this.remoteCopyProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
