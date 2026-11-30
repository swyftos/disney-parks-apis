package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideHorizontalGrayLineDAFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideHorizontalGrayLineDAFactory(AddOnModule addOnModule, j<HorizontalGrayLineDA> jVar) {
        this.module = addOnModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static AddOnModule_ProvideHorizontalGrayLineDAFactory create(AddOnModule addOnModule, j<HorizontalGrayLineDA> jVar) {
        return new AddOnModule_ProvideHorizontalGrayLineDAFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideHorizontalGrayLineDA(AddOnModule addOnModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(addOnModule.provideHorizontalGrayLineDA(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m128get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
