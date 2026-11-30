package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvideGrayLineDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideGrayLineDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<HorizontalGrayLineDA> jVar) {
        this.module = modifyReservationModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static ModifyReservationModule_ProvideGrayLineDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<HorizontalGrayLineDA> jVar) {
        return new ModifyReservationModule_ProvideGrayLineDelegateAdapterFactory(modifyReservationModule, jVar);
    }

    public static c<?, ?> provideGrayLineDelegateAdapter(ModifyReservationModule modifyReservationModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(modifyReservationModule.provideGrayLineDelegateAdapter(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m362get() {
        return provideGrayLineDelegateAdapter(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
