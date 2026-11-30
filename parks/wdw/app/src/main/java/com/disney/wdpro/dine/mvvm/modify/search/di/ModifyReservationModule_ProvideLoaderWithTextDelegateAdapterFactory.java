package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.LoaderWithTextAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.LoaderWithTextViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideLoaderWithTextDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<LoaderWithTextAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<LoaderWithTextViewBinder, LoaderWithTextViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideLoaderWithTextDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<LoaderWithTextViewBinder, LoaderWithTextViewBinder.Model>> jVar, j<LoaderWithTextAccessibilityViewBinder> jVar2) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyReservationModule_ProvideLoaderWithTextDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<LoaderWithTextViewBinder, LoaderWithTextViewBinder.Model>> jVar, j<LoaderWithTextAccessibilityViewBinder> jVar2) {
        return new ModifyReservationModule_ProvideLoaderWithTextDelegateAdapterFactory(modifyReservationModule, jVar, jVar2);
    }

    public static c<?, ?> provideLoaderWithTextDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<LoaderWithTextViewBinder, LoaderWithTextViewBinder.Model> wiredDelegateAdapter, LoaderWithTextAccessibilityViewBinder loaderWithTextAccessibilityViewBinder) {
        return (c) i.e(modifyReservationModule.provideLoaderWithTextDelegateAdapter(wiredDelegateAdapter, loaderWithTextAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m430get() {
        return provideLoaderWithTextDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (LoaderWithTextAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
