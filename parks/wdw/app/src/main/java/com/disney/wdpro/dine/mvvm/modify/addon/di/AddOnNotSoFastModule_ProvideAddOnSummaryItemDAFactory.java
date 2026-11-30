package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnNotSoFastModule_ProvideAddOnSummaryItemDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductDA> addOnSummaryProductDAProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideAddOnSummaryItemDAFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        this.module = addOnNotSoFastModule;
        this.addOnSummaryProductDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnNotSoFastModule_ProvideAddOnSummaryItemDAFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        return new AddOnNotSoFastModule_ProvideAddOnSummaryItemDAFactory(addOnNotSoFastModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemDA(AddOnNotSoFastModule addOnNotSoFastModule, AddOnSummaryProductDA addOnSummaryProductDA, AddOnSummaryProductAccessibilityDA addOnSummaryProductAccessibilityDA) {
        return (c) i.e(addOnNotSoFastModule.provideAddOnSummaryItemDA(addOnSummaryProductDA, addOnSummaryProductAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m359get() {
        return provideAddOnSummaryItemDA(this.module, (AddOnSummaryProductDA) this.addOnSummaryProductDAProvider.get(), (AddOnSummaryProductAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
