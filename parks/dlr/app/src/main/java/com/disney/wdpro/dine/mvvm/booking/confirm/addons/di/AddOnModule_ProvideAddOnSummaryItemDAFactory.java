package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnSummaryItemDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductDA> addOnSummaryProductDAProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSummaryItemDAFactory(AddOnModule addOnModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        this.module = addOnModule;
        this.addOnSummaryProductDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnModule_ProvideAddOnSummaryItemDAFactory create(AddOnModule addOnModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        return new AddOnModule_ProvideAddOnSummaryItemDAFactory(addOnModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemDA(AddOnModule addOnModule, AddOnSummaryProductDA addOnSummaryProductDA, AddOnSummaryProductAccessibilityDA addOnSummaryProductAccessibilityDA) {
        return (c) i.e(addOnModule.provideAddOnSummaryItemDA(addOnSummaryProductDA, addOnSummaryProductAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m123get() {
        return provideAddOnSummaryItemDA(this.module, (AddOnSummaryProductDA) this.addOnSummaryProductDAProvider.get(), (AddOnSummaryProductAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
