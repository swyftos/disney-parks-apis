package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import dl0.i;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory implements dl0.e<PerformanceTracking> {
    private final j<n> crashHelperProvider;
    private final VQCommonModules module;

    private VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<n> jVar) {
        this.module = vQCommonModules;
        this.crashHelperProvider = jVar;
    }

    public static VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<n> jVar) {
        return new VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory(vQCommonModules, jVar);
    }

    public static PerformanceTracking providePerformanceTracking$virtual_queue_lib_release(VQCommonModules vQCommonModules, n nVar) {
        return (PerformanceTracking) i.e(vQCommonModules.providePerformanceTracking$virtual_queue_lib_release(nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PerformanceTracking m116get() {
        return providePerformanceTracking$virtual_queue_lib_release(this.module, (n) this.crashHelperProvider.get());
    }
}
