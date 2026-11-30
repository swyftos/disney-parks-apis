package com.disney.wdpro.virtualqueue.core.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQViewModelsModule_ProvideHubLandingViewModel$virtual_queue_lib_releaseFactory implements jm0.e<r1> {
    private final j<HubLandingViewModel> modelProvider;
    private final VQViewModelsModule module;

    private VQViewModelsModule_ProvideHubLandingViewModel$virtual_queue_lib_releaseFactory(VQViewModelsModule vQViewModelsModule, j<HubLandingViewModel> jVar) {
        this.module = vQViewModelsModule;
        this.modelProvider = jVar;
    }

    public static VQViewModelsModule_ProvideHubLandingViewModel$virtual_queue_lib_releaseFactory create(VQViewModelsModule vQViewModelsModule, j<HubLandingViewModel> jVar) {
        return new VQViewModelsModule_ProvideHubLandingViewModel$virtual_queue_lib_releaseFactory(vQViewModelsModule, jVar);
    }

    public static r1 provideHubLandingViewModel$virtual_queue_lib_release(VQViewModelsModule vQViewModelsModule, HubLandingViewModel hubLandingViewModel) {
        return (r1) i.e(vQViewModelsModule.provideHubLandingViewModel$virtual_queue_lib_release(hubLandingViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m16get() {
        return provideHubLandingViewModel$virtual_queue_lib_release(this.module, (HubLandingViewModel) this.modelProvider.get());
    }
}
