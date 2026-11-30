package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyStickyHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_ProvideStickyHeaderAdapterFactory implements e<c<?, ?>> {
    private final j<DiningPartyStickyHeaderDA> delegateProvider;
    private final UpdatePartyFragmentModule module;

    private UpdatePartyFragmentModule_ProvideStickyHeaderAdapterFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<DiningPartyStickyHeaderDA> jVar) {
        this.module = updatePartyFragmentModule;
        this.delegateProvider = jVar;
    }

    public static UpdatePartyFragmentModule_ProvideStickyHeaderAdapterFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<DiningPartyStickyHeaderDA> jVar) {
        return new UpdatePartyFragmentModule_ProvideStickyHeaderAdapterFactory(updatePartyFragmentModule, jVar);
    }

    public static c<?, ?> provideStickyHeaderAdapter(UpdatePartyFragmentModule updatePartyFragmentModule, DiningPartyStickyHeaderDA diningPartyStickyHeaderDA) {
        return (c) i.e(updatePartyFragmentModule.provideStickyHeaderAdapter(diningPartyStickyHeaderDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m349get() {
        return provideStickyHeaderAdapter(this.module, (DiningPartyStickyHeaderDA) this.delegateProvider.get());
    }
}
