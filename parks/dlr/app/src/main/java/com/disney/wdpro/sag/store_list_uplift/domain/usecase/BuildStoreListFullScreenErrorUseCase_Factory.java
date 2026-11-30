package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class BuildStoreListFullScreenErrorUseCase_Factory implements e<BuildStoreListFullScreenErrorUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private BuildStoreListFullScreenErrorUseCase_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static BuildStoreListFullScreenErrorUseCase_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new BuildStoreListFullScreenErrorUseCase_Factory(jVar);
    }

    public static BuildStoreListFullScreenErrorUseCase newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new BuildStoreListFullScreenErrorUseCase(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildStoreListFullScreenErrorUseCase m304get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
