package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class RecommenderMyDayViewModel$getItinerary$1$1$6 extends FunctionReferenceImpl implements Function1<String, Unit> {
    RecommenderMyDayViewModel$getItinerary$1$1$6(Object obj) {
        super(1, obj, RecommenderMyDayViewModel.class, "onRACardRemoveTapped", "onRACardRemoveTapped(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        ((RecommenderMyDayViewModel) ((CallableReference) this).receiver).onRACardRemoveTapped(str);
    }
}
