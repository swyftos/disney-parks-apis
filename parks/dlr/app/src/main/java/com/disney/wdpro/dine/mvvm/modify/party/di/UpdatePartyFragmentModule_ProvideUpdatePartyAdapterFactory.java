package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_ProvideUpdatePartyAdapterFactory implements e<UpdatePartyAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final UpdatePartyFragmentModule module;
    private final j<c<?, ?>> stickyHeaderDelegateAdapterProvider;

    private UpdatePartyFragmentModule_ProvideUpdatePartyAdapterFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<Map<Integer, c<?, ?>>> jVar, j<c<?, ?>> jVar2) {
        this.module = updatePartyFragmentModule;
        this.mapProvider = jVar;
        this.stickyHeaderDelegateAdapterProvider = jVar2;
    }

    public static UpdatePartyFragmentModule_ProvideUpdatePartyAdapterFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<Map<Integer, c<?, ?>>> jVar, j<c<?, ?>> jVar2) {
        return new UpdatePartyFragmentModule_ProvideUpdatePartyAdapterFactory(updatePartyFragmentModule, jVar, jVar2);
    }

    public static UpdatePartyAdapter provideUpdatePartyAdapter(UpdatePartyFragmentModule updatePartyFragmentModule, Map<Integer, c<?, ?>> map, c<?, ?> cVar) {
        return (UpdatePartyAdapter) i.e(updatePartyFragmentModule.provideUpdatePartyAdapter(map, cVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyAdapter m350get() {
        return provideUpdatePartyAdapter(this.module, (Map) this.mapProvider.get(), (c) this.stickyHeaderDelegateAdapterProvider.get());
    }
}
