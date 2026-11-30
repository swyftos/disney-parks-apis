package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideEmptyViewBinderForAddonsMapFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> delegateAdapterProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideEmptyViewBinderForAddonsMapFactory(AddOnModule addOnModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        this.module = addOnModule;
        this.delegateAdapterProvider = jVar;
    }

    public static AddOnModule_ProvideEmptyViewBinderForAddonsMapFactory create(AddOnModule addOnModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        return new AddOnModule_ProvideEmptyViewBinderForAddonsMapFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideEmptyViewBinderForAddonsMap(AddOnModule addOnModule, WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(addOnModule.provideEmptyViewBinderForAddonsMap(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m166get() {
        return provideEmptyViewBinderForAddonsMap(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
