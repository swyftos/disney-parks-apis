package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class BuildStoreListToolbarUseCase_Factory implements e<BuildStoreListToolbarUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private BuildStoreListToolbarUseCase_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static BuildStoreListToolbarUseCase_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new BuildStoreListToolbarUseCase_Factory(jVar);
    }

    public static BuildStoreListToolbarUseCase newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new BuildStoreListToolbarUseCase(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildStoreListToolbarUseCase m305get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
