package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class RecommenderMyDayViewModel$getItinerary$1$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    RecommenderMyDayViewModel$getItinerary$1$1$3(Object obj) {
        super(0, obj, RecommenderMyDayViewModel.class, "removeGpReminder", "removeGpReminder()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m51invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m51invoke() {
        ((RecommenderMyDayViewModel) ((CallableReference) this).receiver).removeGpReminder();
    }
}
