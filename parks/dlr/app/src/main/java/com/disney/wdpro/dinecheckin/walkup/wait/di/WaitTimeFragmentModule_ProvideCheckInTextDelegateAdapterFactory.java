package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideCheckInTextDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<CheckInTextAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideCheckInTextDelegateAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> jVar, j<CheckInTextAccessibilityViewBinder> jVar2) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static WaitTimeFragmentModule_ProvideCheckInTextDelegateAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> jVar, j<CheckInTextAccessibilityViewBinder> jVar2) {
        return new WaitTimeFragmentModule_ProvideCheckInTextDelegateAdapterFactory(waitTimeFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideCheckInTextDelegateAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model> wiredDelegateAdapter, CheckInTextAccessibilityViewBinder checkInTextAccessibilityViewBinder) {
        return (c) i.e(waitTimeFragmentModule.provideCheckInTextDelegateAdapter(wiredDelegateAdapter, checkInTextAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m245get() {
        return provideCheckInTextDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (CheckInTextAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
