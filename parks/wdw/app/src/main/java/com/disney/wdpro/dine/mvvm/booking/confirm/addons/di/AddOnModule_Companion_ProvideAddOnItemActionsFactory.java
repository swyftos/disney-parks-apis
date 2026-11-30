package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_Companion_ProvideAddOnItemActionsFactory implements e<AddOnItemDA.ActionsListener> {
    private final j<k<AddOnViewModel>> factoryProvider;
    private final j<AddOnFragment> fragmentProvider;

    private AddOnModule_Companion_ProvideAddOnItemActionsFactory(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static AddOnModule_Companion_ProvideAddOnItemActionsFactory create(j<AddOnFragment> jVar, j<k<AddOnViewModel>> jVar2) {
        return new AddOnModule_Companion_ProvideAddOnItemActionsFactory(jVar, jVar2);
    }

    public static AddOnItemDA.ActionsListener provideAddOnItemActions(AddOnFragment addOnFragment, k<AddOnViewModel> kVar) {
        return (AddOnItemDA.ActionsListener) i.e(AddOnModule.INSTANCE.provideAddOnItemActions(addOnFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnItemDA.ActionsListener m151get() {
        return provideAddOnItemActions((AddOnFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
