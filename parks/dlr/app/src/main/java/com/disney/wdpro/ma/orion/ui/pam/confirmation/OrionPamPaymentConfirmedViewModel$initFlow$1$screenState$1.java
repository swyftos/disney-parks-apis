package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$1 extends FunctionReferenceImpl implements Function3<String, String, String, Unit> {
    OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$1(Object obj) {
        super(3, obj, OrionPamPaymentConfirmedViewModel.class, "onSeeImportantDetailsClicked", "onSeeImportantDetailsClicked(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (String) obj2, (String) obj3);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "p0");
        Intrinsics.checkNotNullParameter(str2, "p1");
        Intrinsics.checkNotNullParameter(str3, "p2");
        ((OrionPamPaymentConfirmedViewModel) ((CallableReference) this).receiver).onSeeImportantDetailsClicked(str, str2, str3);
    }
}
