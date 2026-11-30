package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsHeaderDescriptionDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsModule_ProvideAccessibilityRequestsHeaderDescriptionDAFactory implements e<c<?, ?>> {
    private final j<AccessibilityRequestsHeaderDescriptionDA> accessibilityRequestsHeaderDescriptionDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideAccessibilityRequestsHeaderDescriptionDAFactory(SpecialRequestsModule specialRequestsModule, j<AccessibilityRequestsHeaderDescriptionDA> jVar) {
        this.module = specialRequestsModule;
        this.accessibilityRequestsHeaderDescriptionDAProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideAccessibilityRequestsHeaderDescriptionDAFactory create(SpecialRequestsModule specialRequestsModule, j<AccessibilityRequestsHeaderDescriptionDA> jVar) {
        return new SpecialRequestsModule_ProvideAccessibilityRequestsHeaderDescriptionDAFactory(specialRequestsModule, jVar);
    }

    public static c<?, ?> provideAccessibilityRequestsHeaderDescriptionDA(SpecialRequestsModule specialRequestsModule, AccessibilityRequestsHeaderDescriptionDA accessibilityRequestsHeaderDescriptionDA) {
        return (c) i.e(specialRequestsModule.provideAccessibilityRequestsHeaderDescriptionDA(accessibilityRequestsHeaderDescriptionDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m457get() {
        return provideAccessibilityRequestsHeaderDescriptionDA(this.module, (AccessibilityRequestsHeaderDescriptionDA) this.accessibilityRequestsHeaderDescriptionDAProvider.get());
    }
}
