package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.payments.models.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AddressListCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddressListCompactFragment$onActivityCreated$1$1$addressAdapter$1 extends FunctionReferenceImpl implements Function1<Address, Unit> {
    AddressListCompactFragment$onActivityCreated$1$1$addressAdapter$1(Object obj) {
        super(1, obj, AddressListCompactFragment.AddressListCompactNavigationListener.class, "navigateToAddEditAddress", "navigateToAddEditAddress(Lcom/disney/wdpro/payments/models/Address;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Address address) {
        invoke2(address);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Address address) {
        ((AddressListCompactFragment.AddressListCompactNavigationListener) this.receiver).navigateToAddEditAddress(address);
    }
}
