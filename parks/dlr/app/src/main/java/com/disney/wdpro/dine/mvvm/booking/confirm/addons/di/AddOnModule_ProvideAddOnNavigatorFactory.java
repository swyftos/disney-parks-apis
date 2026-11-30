package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnNavigatorFactory implements e<AddOnNavigator> {
    private final j<AddOnNavigatorImpl> implProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnNavigatorFactory(AddOnModule addOnModule, j<AddOnNavigatorImpl> jVar) {
        this.module = addOnModule;
        this.implProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnNavigatorFactory create(AddOnModule addOnModule, j<AddOnNavigatorImpl> jVar) {
        return new AddOnModule_ProvideAddOnNavigatorFactory(addOnModule, jVar);
    }

    public static AddOnNavigator provideAddOnNavigator(AddOnModule addOnModule, AddOnNavigatorImpl addOnNavigatorImpl) {
        return (AddOnNavigator) i.e(addOnModule.provideAddOnNavigator(addOnNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNavigator m119get() {
        return provideAddOnNavigator(this.module, (AddOnNavigatorImpl) this.implProvider.get());
    }
}
