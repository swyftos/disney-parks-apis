package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideCheckInAccessibilityBoldTextViewBinderFactory implements e<c<?, ?>> {
    private final j<BoldTextAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<BoldTextViewBinder, BoldTextViewBinder.Model>> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideCheckInAccessibilityBoldTextViewBinderFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<BoldTextViewBinder, BoldTextViewBinder.Model>> jVar, j<BoldTextAccessibilityViewBinder> jVar2) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static WaitTimeFragmentModule_ProvideCheckInAccessibilityBoldTextViewBinderFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<BoldTextViewBinder, BoldTextViewBinder.Model>> jVar, j<BoldTextAccessibilityViewBinder> jVar2) {
        return new WaitTimeFragmentModule_ProvideCheckInAccessibilityBoldTextViewBinderFactory(waitTimeFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideCheckInAccessibilityBoldTextViewBinder(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<BoldTextViewBinder, BoldTextViewBinder.Model> wiredDelegateAdapter, BoldTextAccessibilityViewBinder boldTextAccessibilityViewBinder) {
        return (c) i.e(waitTimeFragmentModule.provideCheckInAccessibilityBoldTextViewBinder(wiredDelegateAdapter, boldTextAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m243get() {
        return provideCheckInAccessibilityBoldTextViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (BoldTextAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
