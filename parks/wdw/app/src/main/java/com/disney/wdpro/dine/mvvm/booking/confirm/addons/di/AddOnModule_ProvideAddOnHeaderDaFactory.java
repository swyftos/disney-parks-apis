package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnHeaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideAddOnHeaderDaFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<AddOnHeaderViewBinder, AddOnHeaderViewBinder.Model>> addOnHeaderViewBinderProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnHeaderDaFactory(AddOnModule addOnModule, j<WiredDelegateAdapter<AddOnHeaderViewBinder, AddOnHeaderViewBinder.Model>> jVar) {
        this.module = addOnModule;
        this.addOnHeaderViewBinderProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnHeaderDaFactory create(AddOnModule addOnModule, j<WiredDelegateAdapter<AddOnHeaderViewBinder, AddOnHeaderViewBinder.Model>> jVar) {
        return new AddOnModule_ProvideAddOnHeaderDaFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideAddOnHeaderDa(AddOnModule addOnModule, WiredDelegateAdapter<AddOnHeaderViewBinder, AddOnHeaderViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(addOnModule.provideAddOnHeaderDa(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m156get() {
        return provideAddOnHeaderDa(this.module, (WiredDelegateAdapter) this.addOnHeaderViewBinderProvider.get());
    }
}
