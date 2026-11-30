package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastModule_ProvideAddOnSummaryHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryHeaderDA> addOnSummaryHeaderDAProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideAddOnSummaryHeaderDAFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        this.module = addOnNotSoFastModule;
        this.addOnSummaryHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnNotSoFastModule_ProvideAddOnSummaryHeaderDAFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        return new AddOnNotSoFastModule_ProvideAddOnSummaryHeaderDAFactory(addOnNotSoFastModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryHeaderDA(AddOnNotSoFastModule addOnNotSoFastModule, AddOnSummaryHeaderDA addOnSummaryHeaderDA, AddOnSummaryHeaderAccessibilityDA addOnSummaryHeaderAccessibilityDA) {
        return (c) i.e(addOnNotSoFastModule.provideAddOnSummaryHeaderDA(addOnSummaryHeaderDA, addOnSummaryHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m292get() {
        return provideAddOnSummaryHeaderDA(this.module, (AddOnSummaryHeaderDA) this.addOnSummaryHeaderDAProvider.get(), (AddOnSummaryHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
