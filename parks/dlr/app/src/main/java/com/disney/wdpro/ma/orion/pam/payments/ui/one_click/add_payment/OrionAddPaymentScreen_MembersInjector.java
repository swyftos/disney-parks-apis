package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionAddPaymentScreen_MembersInjector implements sk0.b<OrionAddPaymentScreen> {
    private final j<MAViewModelFactory<OrionAddPaymentViewModel>> addPaymentModelFactoryProvider;

    private OrionAddPaymentScreen_MembersInjector(j<MAViewModelFactory<OrionAddPaymentViewModel>> jVar) {
        this.addPaymentModelFactoryProvider = jVar;
    }

    public static sk0.b<OrionAddPaymentScreen> create(j<MAViewModelFactory<OrionAddPaymentViewModel>> jVar) {
        return new OrionAddPaymentScreen_MembersInjector(jVar);
    }

    public static void injectAddPaymentModelFactory(OrionAddPaymentScreen orionAddPaymentScreen, MAViewModelFactory<OrionAddPaymentViewModel> mAViewModelFactory) {
        orionAddPaymentScreen.addPaymentModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionAddPaymentScreen orionAddPaymentScreen) {
        injectAddPaymentModelFactory(orionAddPaymentScreen, (MAViewModelFactory) this.addPaymentModelFactoryProvider.get());
    }
}
