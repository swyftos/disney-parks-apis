package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnViewModel;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_Companion_ProvideAddOnSummaryItemHeaderDAListenerFactory implements e<AddOnSummaryProductHeaderDA.Listener> {
    private final j<k<AddOnViewModel>> factoryProvider;
    private final j<AddOnFragment> fragmentProvider;

    private AddOnModule_Companion_ProvideAddOnSummaryItemHeaderDAListenerFactory(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static AddOnModule_Companion_ProvideAddOnSummaryItemHeaderDAListenerFactory create(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        return new AddOnModule_Companion_ProvideAddOnSummaryItemHeaderDAListenerFactory(jVar, jVar2);
    }

    public static AddOnSummaryProductHeaderDA.Listener provideAddOnSummaryItemHeaderDAListener(AddOnFragment addOnFragment, k<AddOnViewModel> kVar) {
        return (AddOnSummaryProductHeaderDA.Listener) i.e(AddOnModule.INSTANCE.provideAddOnSummaryItemHeaderDAListener(addOnFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductHeaderDA.Listener m114get() {
        return provideAddOnSummaryItemHeaderDAListener((AddOnFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
