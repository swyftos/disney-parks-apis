package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideCheckInTextDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<CheckInTextAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> delegateAdapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideCheckInTextDelegateAdapterFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> jVar, j<CheckInTextAccessibilityViewBinder> jVar2) {
        this.module = walkUpListFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static WalkUpListFragmentModule_ProvideCheckInTextDelegateAdapterFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model>> jVar, j<CheckInTextAccessibilityViewBinder> jVar2) {
        return new WalkUpListFragmentModule_ProvideCheckInTextDelegateAdapterFactory(walkUpListFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideCheckInTextDelegateAdapter(WalkUpListFragmentModule walkUpListFragmentModule, WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model> wiredDelegateAdapter, CheckInTextAccessibilityViewBinder checkInTextAccessibilityViewBinder) {
        return (c) i.e(walkUpListFragmentModule.provideCheckInTextDelegateAdapter(wiredDelegateAdapter, checkInTextAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m193get() {
        return provideCheckInTextDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (CheckInTextAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
