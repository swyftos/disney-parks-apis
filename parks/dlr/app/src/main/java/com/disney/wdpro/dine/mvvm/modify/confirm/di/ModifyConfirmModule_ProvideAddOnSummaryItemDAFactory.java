package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideAddOnSummaryItemDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductDA> addOnSummaryProductDAProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideAddOnSummaryItemDAFactory(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        this.module = modifyConfirmModule;
        this.addOnSummaryProductDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvideAddOnSummaryItemDAFactory create(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        return new ModifyConfirmModule_ProvideAddOnSummaryItemDAFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemDA(ModifyConfirmModule modifyConfirmModule, AddOnSummaryProductDA addOnSummaryProductDA, AddOnSummaryProductAccessibilityDA addOnSummaryProductAccessibilityDA) {
        return (c) i.e(modifyConfirmModule.provideAddOnSummaryItemDA(addOnSummaryProductDA, addOnSummaryProductAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m306get() {
        return provideAddOnSummaryItemDA(this.module, (AddOnSummaryProductDA) this.addOnSummaryProductDAProvider.get(), (AddOnSummaryProductAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
