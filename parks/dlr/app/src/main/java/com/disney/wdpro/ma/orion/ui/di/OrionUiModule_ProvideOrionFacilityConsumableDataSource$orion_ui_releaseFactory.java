package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSourceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionFacilityConsumableDataSource$orion_ui_releaseFactory implements tk0.e<OrionFacilityConsumableDataSource> {
    private final tk0.j<OrionFacilityConsumableDataSourceImpl> implProvider;
    private final OrionUiModule module;

    private OrionUiModule_ProvideOrionFacilityConsumableDataSource$orion_ui_releaseFactory(OrionUiModule orionUiModule, tk0.j<OrionFacilityConsumableDataSourceImpl> jVar) {
        this.module = orionUiModule;
        this.implProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionFacilityConsumableDataSource$orion_ui_releaseFactory create(OrionUiModule orionUiModule, tk0.j<OrionFacilityConsumableDataSourceImpl> jVar) {
        return new OrionUiModule_ProvideOrionFacilityConsumableDataSource$orion_ui_releaseFactory(orionUiModule, jVar);
    }

    public static OrionFacilityConsumableDataSource provideOrionFacilityConsumableDataSource$orion_ui_release(OrionUiModule orionUiModule, OrionFacilityConsumableDataSourceImpl orionFacilityConsumableDataSourceImpl) {
        return (OrionFacilityConsumableDataSource) tk0.i.e(orionUiModule.provideOrionFacilityConsumableDataSource$orion_ui_release(orionFacilityConsumableDataSourceImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFacilityConsumableDataSource m211get() {
        return provideOrionFacilityConsumableDataSource$orion_ui_release(this.module, (OrionFacilityConsumableDataSourceImpl) this.implProvider.get());
    }
}
