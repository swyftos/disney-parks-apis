package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_Companion_ProvideAddOnSelectionOptionListenerFactory implements e<AddOnSelectionViewBinder.AddOnSelectionOptionListener> {
    private final j<k<AddOnViewModel>> factoryProvider;
    private final j<AddOnFragment> fragmentProvider;

    private AddOnModule_Companion_ProvideAddOnSelectionOptionListenerFactory(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static AddOnModule_Companion_ProvideAddOnSelectionOptionListenerFactory create(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        return new AddOnModule_Companion_ProvideAddOnSelectionOptionListenerFactory(jVar, jVar2);
    }

    public static AddOnSelectionViewBinder.AddOnSelectionOptionListener provideAddOnSelectionOptionListener(AddOnFragment addOnFragment, k<AddOnViewModel> kVar) {
        return (AddOnSelectionViewBinder.AddOnSelectionOptionListener) i.e(AddOnModule.INSTANCE.provideAddOnSelectionOptionListener(addOnFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSelectionViewBinder.AddOnSelectionOptionListener m113get() {
        return provideAddOnSelectionOptionListener((AddOnFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
