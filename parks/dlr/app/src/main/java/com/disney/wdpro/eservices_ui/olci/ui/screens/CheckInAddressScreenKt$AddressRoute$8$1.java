package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.viewmodels.AddressViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CheckInAddressScreenKt$AddressRoute$8$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    CheckInAddressScreenKt$AddressRoute$8$1(Object obj) {
        super(1, obj, AddressViewModel.class, "onProvinceStateTerritoryChange", "onProvinceStateTerritoryChange(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((AddressViewModel) ((CallableReference) this).receiver).onProvinceStateTerritoryChange(str);
    }
}
