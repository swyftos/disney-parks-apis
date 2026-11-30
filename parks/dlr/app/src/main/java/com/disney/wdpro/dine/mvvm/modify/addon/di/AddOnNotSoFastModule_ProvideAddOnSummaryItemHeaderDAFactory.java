package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastModule_ProvideAddOnSummaryItemHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductHeaderDA> addOnSummaryProductHeaderDAProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideAddOnSummaryItemHeaderDAFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        this.module = addOnNotSoFastModule;
        this.addOnSummaryProductHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnNotSoFastModule_ProvideAddOnSummaryItemHeaderDAFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        return new AddOnNotSoFastModule_ProvideAddOnSummaryItemHeaderDAFactory(addOnNotSoFastModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemHeaderDA(AddOnNotSoFastModule addOnNotSoFastModule, AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, AddOnSummaryProductHeaderAccessibilityDA addOnSummaryProductHeaderAccessibilityDA) {
        return (c) i.e(addOnNotSoFastModule.provideAddOnSummaryItemHeaderDA(addOnSummaryProductHeaderDA, addOnSummaryProductHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m294get() {
        return provideAddOnSummaryItemHeaderDA(this.module, (AddOnSummaryProductHeaderDA) this.addOnSummaryProductHeaderDAProvider.get(), (AddOnSummaryProductHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
