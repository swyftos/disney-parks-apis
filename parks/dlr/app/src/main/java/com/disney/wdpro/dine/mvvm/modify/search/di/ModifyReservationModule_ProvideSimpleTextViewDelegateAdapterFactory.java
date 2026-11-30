package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.SimpleTextViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvideSimpleTextViewDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<SimpleTextViewBinder, SimpleTextViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideSimpleTextViewDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<SimpleTextViewBinder, SimpleTextViewBinder.Model>> jVar) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ModifyReservationModule_ProvideSimpleTextViewDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<SimpleTextViewBinder, SimpleTextViewBinder.Model>> jVar) {
        return new ModifyReservationModule_ProvideSimpleTextViewDelegateAdapterFactory(modifyReservationModule, jVar);
    }

    public static c<?, ?> provideSimpleTextViewDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<SimpleTextViewBinder, SimpleTextViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(modifyReservationModule.provideSimpleTextViewDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m365get() {
        return provideSimpleTextViewDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
