package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class BuildNeedHelpSectionUseCase_Factory implements e<BuildNeedHelpSectionUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<StoreListUpliftRepository> repositoryProvider;

    private BuildNeedHelpSectionUseCase_Factory(j<ScanAndGoCopyProvider> jVar, j<StoreListUpliftRepository> jVar2) {
        this.copyProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static BuildNeedHelpSectionUseCase_Factory create(j<ScanAndGoCopyProvider> jVar, j<StoreListUpliftRepository> jVar2) {
        return new BuildNeedHelpSectionUseCase_Factory(jVar, jVar2);
    }

    public static BuildNeedHelpSectionUseCase newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider, StoreListUpliftRepository storeListUpliftRepository) {
        return new BuildNeedHelpSectionUseCase(scanAndGoCopyProvider, storeListUpliftRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildNeedHelpSectionUseCase m303get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get(), (StoreListUpliftRepository) this.repositoryProvider.get());
    }
}
