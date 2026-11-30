package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderEllipsisButtonAccessibilityProvider;", "", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "getEllipsesMenuButtonAccessibilityLabel", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderEllipsisButtonAccessibilityProvider {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    public RecommenderEllipsisButtonAccessibilityProvider(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public final String getEllipsesMenuButtonAccessibilityLabel() {
        return this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", this.recommenderThemer.getString(MerlinStringType.ItineraryAccessibilityMoreOptions))));
    }
}
