package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionGeniePlusParkSelectViewModel$initialize$1$1$state$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    OrionGeniePlusParkSelectViewModel$initialize$1$1$state$1(Object obj) {
        super(1, obj, OrionGeniePlusParkSelectViewModel.class, "onParkSelectedPressed", "onParkSelectedPressed(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((OrionGeniePlusParkSelectViewModel) ((CallableReference) this).receiver).onParkSelectedPressed(str);
    }
}
