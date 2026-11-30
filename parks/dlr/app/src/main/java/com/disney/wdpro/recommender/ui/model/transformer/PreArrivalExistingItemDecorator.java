package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/PreArrivalExistingItemDecorator;", "Lcom/disney/wdpro/recommender/ui/model/transformer/UIRecommenderItemDecorator;", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;)V", "transformerUtils", "Lcom/disney/wdpro/recommender/ui/model/transformer/UIRecommenderItemTransformerUtils;", "decorate", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PreArrivalExistingItemDecorator implements UIRecommenderItemDecorator {
    public static final int $stable = 8;

    @NotNull
    private final ItineraryAdapter itineraryAdapter;

    @NotNull
    private final UIRecommenderItemTransformerUtils transformerUtils;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr[ItineraryItem.ItemType.TSR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItineraryItem.ItemType.EEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PreArrivalExistingItemDecorator(@NotNull ItineraryAdapter itineraryAdapter) {
        Intrinsics.checkNotNullParameter(itineraryAdapter, "itineraryAdapter");
        this.itineraryAdapter = itineraryAdapter;
        this.transformerUtils = new UIRecommenderItemTransformerUtils(itineraryAdapter);
    }

    @Override // com.disney.wdpro.recommender.ui.model.transformer.UIRecommenderItemDecorator
    public void decorate(@NotNull UIRecommenderItem item) {
        String experienceId;
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = item.getItineraryItem();
        ItineraryItem.ItemType itemType = itineraryItem != null ? itineraryItem.getItemType() : null;
        if ((itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType.ordinal()]) == 1 && (experienceId = itineraryItem.getExperienceId()) != null) {
            String string = itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.DinePlanWalkUpDinePrimaryCta);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("facilityId", experienceId));
            item.setPrimaryCTALabel(string);
            item.setPrimaryCTAAction(new Action.DeepLink(itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.DinePlanWalkUpDinePrimaryCtaDeepLink, mapMapOf), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null));
        }
    }
}
