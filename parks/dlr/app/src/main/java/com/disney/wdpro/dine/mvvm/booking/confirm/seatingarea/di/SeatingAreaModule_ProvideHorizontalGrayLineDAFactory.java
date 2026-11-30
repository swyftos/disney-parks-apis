package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaModule_ProvideHorizontalGrayLineDAFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideHorizontalGrayLineDAFactory(SeatingAreaModule seatingAreaModule, j<HorizontalGrayLineDA> jVar) {
        this.module = seatingAreaModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static SeatingAreaModule_ProvideHorizontalGrayLineDAFactory create(SeatingAreaModule seatingAreaModule, j<HorizontalGrayLineDA> jVar) {
        return new SeatingAreaModule_ProvideHorizontalGrayLineDAFactory(seatingAreaModule, jVar);
    }

    public static c<?, ?> provideHorizontalGrayLineDA(SeatingAreaModule seatingAreaModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(seatingAreaModule.provideHorizontalGrayLineDA(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m184get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
