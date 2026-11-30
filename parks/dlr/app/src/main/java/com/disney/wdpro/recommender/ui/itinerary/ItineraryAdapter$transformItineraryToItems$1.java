package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter", f = "ItineraryAdapter.kt", i = {0, 0, 0, 0}, l = {1236}, m = "transformItineraryToItems$recommender_lib_release", n = {"guests", "itinerary", "transformer", "uiRecommenderItems"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class ItineraryAdapter$transformItineraryToItems$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ItineraryAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ItineraryAdapter$transformItineraryToItems$1(ItineraryAdapter itineraryAdapter, Continuation<? super ItineraryAdapter$transformItineraryToItems$1> continuation) {
        super(continuation);
        this.this$0 = itineraryAdapter;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transformItineraryToItems$recommender_lib_release(this);
    }
}
