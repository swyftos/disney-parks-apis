package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastModule_ProvideAddOnSummaryQuantityDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductQuantityDA> addOnSummaryProductQuantityDAProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideAddOnSummaryQuantityDAFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductQuantityDA> jVar) {
        this.module = addOnNotSoFastModule;
        this.addOnSummaryProductQuantityDAProvider = jVar;
    }

    public static AddOnNotSoFastModule_ProvideAddOnSummaryQuantityDAFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductQuantityDA> jVar) {
        return new AddOnNotSoFastModule_ProvideAddOnSummaryQuantityDAFactory(addOnNotSoFastModule, jVar);
    }

    public static c<?, ?> provideAddOnSummaryQuantityDA(AddOnNotSoFastModule addOnNotSoFastModule, AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        return (c) i.e(addOnNotSoFastModule.provideAddOnSummaryQuantityDA(addOnSummaryProductQuantityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m295get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
