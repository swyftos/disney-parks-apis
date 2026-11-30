package com.disney.wdpro.eservices_ui.commons.checkout;

import androidx.lifecycle.u1;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckOutView_MembersInjector implements sk0.b<CheckOutView> {
    private final j<u1.c> viewModelFactoryProvider;

    private CheckOutView_MembersInjector(j<u1.c> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<CheckOutView> create(j<u1.c> jVar) {
        return new CheckOutView_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(CheckOutView checkOutView, u1.c cVar) {
        checkOutView.viewModelFactory = cVar;
    }

    public void injectMembers(CheckOutView checkOutView) {
        injectViewModelFactory(checkOutView, (u1.c) this.viewModelFactoryProvider.get());
    }
}
