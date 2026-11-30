package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastModule_ProvideGrayLineDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideGrayLineDelegateAdapterFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<HorizontalGrayLineDA> jVar) {
        this.module = addOnNotSoFastModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static AddOnNotSoFastModule_ProvideGrayLineDelegateAdapterFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<HorizontalGrayLineDA> jVar) {
        return new AddOnNotSoFastModule_ProvideGrayLineDelegateAdapterFactory(addOnNotSoFastModule, jVar);
    }

    public static c<?, ?> provideGrayLineDelegateAdapter(AddOnNotSoFastModule addOnNotSoFastModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(addOnNotSoFastModule.provideGrayLineDelegateAdapter(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m297get() {
        return provideGrayLineDelegateAdapter(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
