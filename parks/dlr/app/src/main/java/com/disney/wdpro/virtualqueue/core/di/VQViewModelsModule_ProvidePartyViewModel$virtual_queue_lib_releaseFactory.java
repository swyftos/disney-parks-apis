package com.disney.wdpro.virtualqueue.core.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQViewModelsModule_ProvidePartyViewModel$virtual_queue_lib_releaseFactory implements tk0.e<r1> {
    private final j<PartyViewModel> modelProvider;
    private final VQViewModelsModule module;

    private VQViewModelsModule_ProvidePartyViewModel$virtual_queue_lib_releaseFactory(VQViewModelsModule vQViewModelsModule, j<PartyViewModel> jVar) {
        this.module = vQViewModelsModule;
        this.modelProvider = jVar;
    }

    public static VQViewModelsModule_ProvidePartyViewModel$virtual_queue_lib_releaseFactory create(VQViewModelsModule vQViewModelsModule, j<PartyViewModel> jVar) {
        return new VQViewModelsModule_ProvidePartyViewModel$virtual_queue_lib_releaseFactory(vQViewModelsModule, jVar);
    }

    public static r1 providePartyViewModel$virtual_queue_lib_release(VQViewModelsModule vQViewModelsModule, PartyViewModel partyViewModel) {
        return (r1) i.e(vQViewModelsModule.providePartyViewModel$virtual_queue_lib_release(partyViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m114get() {
        return providePartyViewModel$virtual_queue_lib_release(this.module, (PartyViewModel) this.modelProvider.get());
    }
}
