package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnNotSoFastModule_ProvideEmptyDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> delegateAdapterProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideEmptyDelegateAdapterFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        this.module = addOnNotSoFastModule;
        this.delegateAdapterProvider = jVar;
    }

    public static AddOnNotSoFastModule_ProvideEmptyDelegateAdapterFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        return new AddOnNotSoFastModule_ProvideEmptyDelegateAdapterFactory(addOnNotSoFastModule, jVar);
    }

    public static c<?, ?> provideEmptyDelegateAdapter(AddOnNotSoFastModule addOnNotSoFastModule, WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(addOnNotSoFastModule.provideEmptyDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m362get() {
        return provideEmptyDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
