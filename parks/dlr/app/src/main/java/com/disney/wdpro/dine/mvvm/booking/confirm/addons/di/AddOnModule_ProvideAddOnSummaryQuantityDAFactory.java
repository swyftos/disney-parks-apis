package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnSummaryQuantityDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductQuantityDA> addOnSummaryProductQuantityDAProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSummaryQuantityDAFactory(AddOnModule addOnModule, j<AddOnSummaryProductQuantityDA> jVar) {
        this.module = addOnModule;
        this.addOnSummaryProductQuantityDAProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnSummaryQuantityDAFactory create(AddOnModule addOnModule, j<AddOnSummaryProductQuantityDA> jVar) {
        return new AddOnModule_ProvideAddOnSummaryQuantityDAFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideAddOnSummaryQuantityDA(AddOnModule addOnModule, AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        return (c) i.e(addOnModule.provideAddOnSummaryQuantityDA(addOnSummaryProductQuantityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m125get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
