package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideAddOnSummaryItemHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductHeaderDA> addOnSummaryProductHeaderDAProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSummaryItemHeaderDAFactory(AddOnModule addOnModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        this.module = addOnModule;
        this.addOnSummaryProductHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnModule_ProvideAddOnSummaryItemHeaderDAFactory create(AddOnModule addOnModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        return new AddOnModule_ProvideAddOnSummaryItemHeaderDAFactory(addOnModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemHeaderDA(AddOnModule addOnModule, AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, AddOnSummaryProductHeaderAccessibilityDA addOnSummaryProductHeaderAccessibilityDA) {
        return (c) i.e(addOnModule.provideAddOnSummaryItemHeaderDA(addOnSummaryProductHeaderDA, addOnSummaryProductHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m163get() {
        return provideAddOnSummaryItemHeaderDA(this.module, (AddOnSummaryProductHeaderDA) this.addOnSummaryProductHeaderDAProvider.get(), (AddOnSummaryProductHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
