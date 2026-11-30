package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m374get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
