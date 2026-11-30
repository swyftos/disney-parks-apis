package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideAddOnSummaryHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryHeaderDA> addOnSummaryHeaderDAProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideAddOnSummaryHeaderDAFactory(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        this.module = modifyConfirmModule;
        this.addOnSummaryHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvideAddOnSummaryHeaderDAFactory create(ModifyConfirmModule modifyConfirmModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        return new ModifyConfirmModule_ProvideAddOnSummaryHeaderDAFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryHeaderDA(ModifyConfirmModule modifyConfirmModule, AddOnSummaryHeaderDA addOnSummaryHeaderDA, AddOnSummaryHeaderAccessibilityDA addOnSummaryHeaderAccessibilityDA) {
        return (c) i.e(modifyConfirmModule.provideAddOnSummaryHeaderDA(addOnSummaryHeaderDA, addOnSummaryHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m305get() {
        return provideAddOnSummaryHeaderDA(this.module, (AddOnSummaryHeaderDA) this.addOnSummaryHeaderDAProvider.get(), (AddOnSummaryHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
