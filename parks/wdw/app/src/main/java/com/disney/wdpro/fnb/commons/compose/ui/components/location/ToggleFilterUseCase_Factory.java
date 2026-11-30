package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class ToggleFilterUseCase_Factory implements e<ToggleFilterUseCase> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;

    private ToggleFilterUseCase_Factory(j<MobileOrderFiltersRepository> jVar) {
        this.filtersRepositoryProvider = jVar;
    }

    public static ToggleFilterUseCase_Factory create(j<MobileOrderFiltersRepository> jVar) {
        return new ToggleFilterUseCase_Factory(jVar);
    }

    public static ToggleFilterUseCase newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new ToggleFilterUseCase(mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ToggleFilterUseCase m157get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
