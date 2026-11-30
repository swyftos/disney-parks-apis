package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnFooterViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideAddOnFooterDaFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<AddOnFooterViewBinder, AddOnFooterViewBinder.Model>> delegateAdapterProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnFooterDaFactory(AddOnModule addOnModule, j<WiredDelegateAdapter<AddOnFooterViewBinder, AddOnFooterViewBinder.Model>> jVar) {
        this.module = addOnModule;
        this.delegateAdapterProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnFooterDaFactory create(AddOnModule addOnModule, j<WiredDelegateAdapter<AddOnFooterViewBinder, AddOnFooterViewBinder.Model>> jVar) {
        return new AddOnModule_ProvideAddOnFooterDaFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideAddOnFooterDa(AddOnModule addOnModule, WiredDelegateAdapter<AddOnFooterViewBinder, AddOnFooterViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(addOnModule.provideAddOnFooterDa(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m155get() {
        return provideAddOnFooterDa(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
