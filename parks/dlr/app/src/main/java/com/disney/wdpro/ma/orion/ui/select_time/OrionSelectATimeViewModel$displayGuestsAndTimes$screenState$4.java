package com.disney.wdpro.ma.orion.ui.select_time;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$4(Object obj) {
        super(1, obj, OrionSelectATimeViewModel.class, "onHourSelectionChanged", "onHourSelectionChanged(Ljava/lang/String;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).onHourSelectionChanged(str);
    }
}
