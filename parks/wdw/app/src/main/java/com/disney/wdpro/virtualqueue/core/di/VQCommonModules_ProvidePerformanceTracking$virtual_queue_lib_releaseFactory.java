package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory implements jm0.e<PerformanceTracking> {
    private final j<o> crashHelperProvider;
    private final VQCommonModules module;

    private VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<o> jVar) {
        this.module = vQCommonModules;
        this.crashHelperProvider = jVar;
    }

    public static VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<o> jVar) {
        return new VQCommonModules_ProvidePerformanceTracking$virtual_queue_lib_releaseFactory(vQCommonModules, jVar);
    }

    public static PerformanceTracking providePerformanceTracking$virtual_queue_lib_release(VQCommonModules vQCommonModules, o oVar) {
        return (PerformanceTracking) i.e(vQCommonModules.providePerformanceTracking$virtual_queue_lib_release(oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PerformanceTracking m2get() {
        return providePerformanceTracking$virtual_queue_lib_release(this.module, (o) this.crashHelperProvider.get());
    }
}
