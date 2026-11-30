package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideAddOnSummaryQuantityDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductQuantityDA> addOnSummaryProductQuantityDAProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideAddOnSummaryQuantityDAFactory(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryProductQuantityDA> jVar) {
        this.module = modifyConfirmModule;
        this.addOnSummaryProductQuantityDAProvider = jVar;
    }

    public static ModifyConfirmModule_ProvideAddOnSummaryQuantityDAFactory create(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryProductQuantityDA> jVar) {
        return new ModifyConfirmModule_ProvideAddOnSummaryQuantityDAFactory(modifyConfirmModule, jVar);
    }

    public static c<?, ?> provideAddOnSummaryQuantityDA(ModifyConfirmModule modifyConfirmModule, AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        return (c) i.e(modifyConfirmModule.provideAddOnSummaryQuantityDA(addOnSummaryProductQuantityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m308get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
