package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyAddGuestDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class UpdatePartyFragmentModule_ProvideAddGuestDAFactory implements e<c<?, ?>> {
    private final j<DiningPartyAddGuestDA> delegateProvider;
    private final UpdatePartyFragmentModule module;

    private UpdatePartyFragmentModule_ProvideAddGuestDAFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<DiningPartyAddGuestDA> jVar) {
        this.module = updatePartyFragmentModule;
        this.delegateProvider = jVar;
    }

    public static UpdatePartyFragmentModule_ProvideAddGuestDAFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<DiningPartyAddGuestDA> jVar) {
        return new UpdatePartyFragmentModule_ProvideAddGuestDAFactory(updatePartyFragmentModule, jVar);
    }

    public static c<?, ?> provideAddGuestDA(UpdatePartyFragmentModule updatePartyFragmentModule, DiningPartyAddGuestDA diningPartyAddGuestDA) {
        return (c) i.e(updatePartyFragmentModule.provideAddGuestDA(diningPartyAddGuestDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m412get() {
        return provideAddGuestDA(this.module, (DiningPartyAddGuestDA) this.delegateProvider.get());
    }
}
