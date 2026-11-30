package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_Companion_ProvideGuestPoliciesDAActionsFactory implements e<GuestPoliciesDA.ActionsListener> {
    private final j<k<ModifyConfirmViewModel>> factoryProvider;
    private final j<ModifyConfirmFragment> fragmentProvider;

    private ModifyConfirmModule_Companion_ProvideGuestPoliciesDAActionsFactory(j<ModifyConfirmFragment> jVar, j<k<ModifyConfirmViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyConfirmModule_Companion_ProvideGuestPoliciesDAActionsFactory create(j<ModifyConfirmFragment> jVar, j<k<ModifyConfirmViewModel>> jVar2) {
        return new ModifyConfirmModule_Companion_ProvideGuestPoliciesDAActionsFactory(jVar, jVar2);
    }

    public static GuestPoliciesDA.ActionsListener provideGuestPoliciesDAActions(ModifyConfirmFragment modifyConfirmFragment, k<ModifyConfirmViewModel> kVar) {
        return (GuestPoliciesDA.ActionsListener) i.e(ModifyConfirmModule.INSTANCE.provideGuestPoliciesDAActions(modifyConfirmFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestPoliciesDA.ActionsListener m302get() {
        return provideGuestPoliciesDAActions((ModifyConfirmFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
