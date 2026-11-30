package com.disney.hkdlcore.views.maintenance;

import com.disney.hkdlcore.domain.MaintenanceUseCase;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class MaintenanceViewModel_Factory implements dl0.e<MaintenanceViewModel> {
    private final dl0.j<Map<String, String>> localizationsProvider;
    private final dl0.j<MaintenanceUseCase> maintenanceUseCaseProvider;

    private MaintenanceViewModel_Factory(dl0.j<MaintenanceUseCase> jVar, dl0.j<Map<String, String>> jVar2) {
        this.maintenanceUseCaseProvider = jVar;
        this.localizationsProvider = jVar2;
    }

    public static MaintenanceViewModel_Factory create(dl0.j<MaintenanceUseCase> jVar, dl0.j<Map<String, String>> jVar2) {
        return new MaintenanceViewModel_Factory(jVar, jVar2);
    }

    public static MaintenanceViewModel newInstance(MaintenanceUseCase maintenanceUseCase, Map<String, String> map) {
        return new MaintenanceViewModel(maintenanceUseCase, map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaintenanceViewModel m336get() {
        return newInstance((MaintenanceUseCase) this.maintenanceUseCaseProvider.get(), (Map) this.localizationsProvider.get());
    }
}
