package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnNotSoFastAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnNotSoFastTitleViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastModule_ProvideAddOnNotSoFastTitleViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnNotSoFastAccessibilityDA> accessibilityDAProvider;
    private final j<WiredDelegateAdapter<AddOnNotSoFastTitleViewBinder, AddOnNotSoFastTitleViewBinder.Model>> delegateAdapterProvider;
    private final AddOnNotSoFastModule module;

    private AddOnNotSoFastModule_ProvideAddOnNotSoFastTitleViewBinderFactory(AddOnNotSoFastModule addOnNotSoFastModule, j<WiredDelegateAdapter<AddOnNotSoFastTitleViewBinder, AddOnNotSoFastTitleViewBinder.Model>> jVar, j<AddOnNotSoFastAccessibilityDA> jVar2) {
        this.module = addOnNotSoFastModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnNotSoFastModule_ProvideAddOnNotSoFastTitleViewBinderFactory create(AddOnNotSoFastModule addOnNotSoFastModule, j<WiredDelegateAdapter<AddOnNotSoFastTitleViewBinder, AddOnNotSoFastTitleViewBinder.Model>> jVar, j<AddOnNotSoFastAccessibilityDA> jVar2) {
        return new AddOnNotSoFastModule_ProvideAddOnNotSoFastTitleViewBinderFactory(addOnNotSoFastModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnNotSoFastTitleViewBinder(AddOnNotSoFastModule addOnNotSoFastModule, WiredDelegateAdapter<AddOnNotSoFastTitleViewBinder, AddOnNotSoFastTitleViewBinder.Model> wiredDelegateAdapter, AddOnNotSoFastAccessibilityDA addOnNotSoFastAccessibilityDA) {
        return (c) i.e(addOnNotSoFastModule.provideAddOnNotSoFastTitleViewBinder(wiredDelegateAdapter, addOnNotSoFastAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m291get() {
        return provideAddOnNotSoFastTitleViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (AddOnNotSoFastAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
