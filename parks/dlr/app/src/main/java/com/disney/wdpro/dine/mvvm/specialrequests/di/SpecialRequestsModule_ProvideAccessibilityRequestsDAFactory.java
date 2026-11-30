package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsModule_ProvideAccessibilityRequestsDAFactory implements e<c<?, ?>> {
    private final j<AccessibilityRequestsDA> accessibilityRequestsDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideAccessibilityRequestsDAFactory(SpecialRequestsModule specialRequestsModule, j<AccessibilityRequestsDA> jVar) {
        this.module = specialRequestsModule;
        this.accessibilityRequestsDAProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideAccessibilityRequestsDAFactory create(SpecialRequestsModule specialRequestsModule, j<AccessibilityRequestsDA> jVar) {
        return new SpecialRequestsModule_ProvideAccessibilityRequestsDAFactory(specialRequestsModule, jVar);
    }

    public static c<?, ?> provideAccessibilityRequestsDA(SpecialRequestsModule specialRequestsModule, AccessibilityRequestsDA accessibilityRequestsDA) {
        return (c) i.e(specialRequestsModule.provideAccessibilityRequestsDA(accessibilityRequestsDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m456get() {
        return provideAccessibilityRequestsDA(this.module, (AccessibilityRequestsDA) this.accessibilityRequestsDAProvider.get());
    }
}
