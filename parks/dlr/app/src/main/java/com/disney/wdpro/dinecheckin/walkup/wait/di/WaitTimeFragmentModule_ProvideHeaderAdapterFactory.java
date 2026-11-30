package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideHeaderAdapterFactory implements e<c<?, ?>> {
    private final j<WaitTimeHeaderAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<WaitTimeHeaderViewBinder, WaitTimeHeaderViewBinder.Model>> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideHeaderAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeHeaderViewBinder, WaitTimeHeaderViewBinder.Model>> jVar, j<WaitTimeHeaderAccessibilityViewBinder> jVar2) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static WaitTimeFragmentModule_ProvideHeaderAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeHeaderViewBinder, WaitTimeHeaderViewBinder.Model>> jVar, j<WaitTimeHeaderAccessibilityViewBinder> jVar2) {
        return new WaitTimeFragmentModule_ProvideHeaderAdapterFactory(waitTimeFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideHeaderAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<WaitTimeHeaderViewBinder, WaitTimeHeaderViewBinder.Model> wiredDelegateAdapter, WaitTimeHeaderAccessibilityViewBinder waitTimeHeaderAccessibilityViewBinder) {
        return (c) i.e(waitTimeFragmentModule.provideHeaderAdapter(wiredDelegateAdapter, waitTimeHeaderAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m251get() {
        return provideHeaderAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (WaitTimeHeaderAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
