package com.disney.wdpro.recommender.ui.itinerary.recommended_activities;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIItemFactory;", "", "getRecommendedActivities", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommendedActivitiesContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "rACardTrackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "(Ljava/util/List;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderRAUIItemFactory {
    @Nullable
    Object getRecommendedActivities(@NotNull List<RecommenderRAContent> list, @NotNull RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent, @NotNull Continuation<? super List<? extends UIRecommenderItem>> continuation);
}
