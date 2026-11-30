package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.WarningMessageAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.WarningMessageViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideWarningMessageViewBinderFactory implements e<c<?, ?>> {
    private final j<WarningMessageAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<WarningMessageViewBinder, WarningMessageViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideWarningMessageViewBinderFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<WarningMessageViewBinder, WarningMessageViewBinder.Model>> jVar, j<WarningMessageAccessibilityViewBinder> jVar2) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyReservationModule_ProvideWarningMessageViewBinderFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<WarningMessageViewBinder, WarningMessageViewBinder.Model>> jVar, j<WarningMessageAccessibilityViewBinder> jVar2) {
        return new ModifyReservationModule_ProvideWarningMessageViewBinderFactory(modifyReservationModule, jVar, jVar2);
    }

    public static c<?, ?> provideWarningMessageViewBinder(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<WarningMessageViewBinder, WarningMessageViewBinder.Model> wiredDelegateAdapter, WarningMessageAccessibilityViewBinder warningMessageAccessibilityViewBinder) {
        return (c) i.e(modifyReservationModule.provideWarningMessageViewBinder(wiredDelegateAdapter, warningMessageAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m436get() {
        return provideWarningMessageViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (WarningMessageAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
