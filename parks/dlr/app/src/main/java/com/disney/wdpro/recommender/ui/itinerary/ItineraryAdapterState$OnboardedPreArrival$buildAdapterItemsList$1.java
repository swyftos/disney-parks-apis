package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival", f = "ItineraryAdapterState.kt", i = {0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {132, 161}, m = "buildAdapterItemsList", n = {"itineraryAdapter", "$this$buildAdapterItemsList_u24lambda_u240", "$i$a$-with-ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$2", "itineraryAdapter", "$this$buildAdapterItemsList_u24lambda_u240", "transformedItems", "existingItemDecorator", "mustDoItemDecorator", "recommendedItemDecorator", "uiRecommenderItems", ScanAndGoApiPathConstants.PATH_LOCATIONS, "mustDoIds", "existing", "recommendations", "mustDos", "notMustDoRecommendations", "$i$a$-with-ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$2"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ItineraryAdapterState.OnboardedPreArrival this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1(ItineraryAdapterState.OnboardedPreArrival onboardedPreArrival, Continuation<? super ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1> continuation) {
        super(continuation);
        this.this$0 = onboardedPreArrival;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.buildAdapterItemsList(null, this);
    }
}
