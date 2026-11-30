package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class UpdatePartyFragmentModule_ProvideResourceWrapperFactory implements e<UpdatePartyResourceWrapper> {
    private final j<UpdatePartyResourceWrapperImpl> implProvider;
    private final UpdatePartyFragmentModule module;

    private UpdatePartyFragmentModule_ProvideResourceWrapperFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<UpdatePartyResourceWrapperImpl> jVar) {
        this.module = updatePartyFragmentModule;
        this.implProvider = jVar;
    }

    public static UpdatePartyFragmentModule_ProvideResourceWrapperFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<UpdatePartyResourceWrapperImpl> jVar) {
        return new UpdatePartyFragmentModule_ProvideResourceWrapperFactory(updatePartyFragmentModule, jVar);
    }

    public static UpdatePartyResourceWrapper provideResourceWrapper(UpdatePartyFragmentModule updatePartyFragmentModule, UpdatePartyResourceWrapperImpl updatePartyResourceWrapperImpl) {
        return (UpdatePartyResourceWrapper) i.e(updatePartyFragmentModule.provideResourceWrapper(updatePartyResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyResourceWrapper m415get() {
        return provideResourceWrapper(this.module, (UpdatePartyResourceWrapperImpl) this.implProvider.get());
    }
}
