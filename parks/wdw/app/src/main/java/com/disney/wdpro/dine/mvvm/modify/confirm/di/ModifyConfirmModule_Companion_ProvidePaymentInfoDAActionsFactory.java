package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory implements e<PaymentInfoDA.ActionsListener> {
    private final j<k<ModifyConfirmViewModel>> factoryProvider;
    private final j<ModifyConfirmFragment> fragmentProvider;

    private ModifyConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory(j<ModifyConfirmFragment> jVar, j<k<ModifyConfirmViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory create(j<ModifyConfirmFragment> jVar, j<k<ModifyConfirmViewModel>> jVar2) {
        return new ModifyConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory(jVar, jVar2);
    }

    public static PaymentInfoDA.ActionsListener providePaymentInfoDAActions(ModifyConfirmFragment modifyConfirmFragment, k<ModifyConfirmViewModel> kVar) {
        return (PaymentInfoDA.ActionsListener) i.e(ModifyConfirmModule.INSTANCE.providePaymentInfoDAActions(modifyConfirmFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentInfoDA.ActionsListener m369get() {
        return providePaymentInfoDAActions((ModifyConfirmFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
