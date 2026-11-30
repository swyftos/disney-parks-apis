package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    GeniePlusV2PaymentConfirmedViewModel$initFlow$1$screenState$1(Object obj) {
        super(2, obj, GeniePlusV2PaymentConfirmedViewModel.class, "onSeeImportantDetailsClicked", "onSeeImportantDetailsClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "p0");
        Intrinsics.checkNotNullParameter(str2, "p1");
        ((GeniePlusV2PaymentConfirmedViewModel) ((CallableReference) this).receiver).onSeeImportantDetailsClicked(str, str2);
    }
}
