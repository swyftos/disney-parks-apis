package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragmentModule_ProvideHorizontalGrayLineDAFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final UpdatePartyFragmentModule module;

    private UpdatePartyFragmentModule_ProvideHorizontalGrayLineDAFactory(UpdatePartyFragmentModule updatePartyFragmentModule, j<HorizontalGrayLineDA> jVar) {
        this.module = updatePartyFragmentModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static UpdatePartyFragmentModule_ProvideHorizontalGrayLineDAFactory create(UpdatePartyFragmentModule updatePartyFragmentModule, j<HorizontalGrayLineDA> jVar) {
        return new UpdatePartyFragmentModule_ProvideHorizontalGrayLineDAFactory(updatePartyFragmentModule, jVar);
    }

    public static c<?, ?> provideHorizontalGrayLineDA(UpdatePartyFragmentModule updatePartyFragmentModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(updatePartyFragmentModule.provideHorizontalGrayLineDA(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m346get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
