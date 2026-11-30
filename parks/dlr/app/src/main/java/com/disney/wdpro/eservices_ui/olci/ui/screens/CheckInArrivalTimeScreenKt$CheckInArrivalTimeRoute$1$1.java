package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ArrivalTimeViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CheckInArrivalTimeScreenKt$CheckInArrivalTimeRoute$1$1 extends FunctionReferenceImpl implements Function1<ArrivalTimeRange, Unit> {
    CheckInArrivalTimeScreenKt$CheckInArrivalTimeRoute$1$1(Object obj) {
        super(1, obj, ArrivalTimeViewModel.class, "onTimeSlotSelected", "onTimeSlotSelected(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ArrivalTimeRange) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(ArrivalTimeRange arrivalTimeRange) {
        Intrinsics.checkNotNullParameter(arrivalTimeRange, "p0");
        ((ArrivalTimeViewModel) ((CallableReference) this).receiver).onTimeSlotSelected(arrivalTimeRange);
    }
}
