package com.disney.wdpro.ma.orion.ui.select_time;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$5 extends FunctionReferenceImpl implements Function1<LocalTime, Unit> {
    OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$5(Object obj) {
        super(1, obj, OrionSelectATimeViewModel.class, "onTimeSelectionChanged", "onTimeSelectionChanged(Ljava/time/LocalTime;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LocalTime) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(LocalTime localTime) {
        Intrinsics.checkNotNullParameter(localTime, "p0");
        ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).onTimeSelectionChanged(localTime);
    }
}
