package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.CenteredTextAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.CenteredTextViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideCenteredTextDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<CenteredTextAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<CenteredTextViewBinder, CenteredTextViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideCenteredTextDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<CenteredTextViewBinder, CenteredTextViewBinder.Model>> jVar, j<CenteredTextAccessibilityViewBinder> jVar2) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyReservationModule_ProvideCenteredTextDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<CenteredTextViewBinder, CenteredTextViewBinder.Model>> jVar, j<CenteredTextAccessibilityViewBinder> jVar2) {
        return new ModifyReservationModule_ProvideCenteredTextDelegateAdapterFactory(modifyReservationModule, jVar, jVar2);
    }

    public static c<?, ?> provideCenteredTextDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<CenteredTextViewBinder, CenteredTextViewBinder.Model> wiredDelegateAdapter, CenteredTextAccessibilityViewBinder centeredTextAccessibilityViewBinder) {
        return (c) i.e(modifyReservationModule.provideCenteredTextDelegateAdapter(wiredDelegateAdapter, centeredTextAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m427get() {
        return provideCenteredTextDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (CenteredTextAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
