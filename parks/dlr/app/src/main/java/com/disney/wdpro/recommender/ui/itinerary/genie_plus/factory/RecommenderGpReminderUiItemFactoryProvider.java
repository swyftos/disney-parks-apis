package com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory;

import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderDayOfGpPurchaseReminderSection;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPreArrivalGpPurchaseReminderSection;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "", "<init>", "()V", "provide", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseReminderUiItemFactory;", "reminderType", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "trackingInfo", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;", "ReminderCardTrackingInfo", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderGpReminderUiItemFactoryProvider {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;", "", "trackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "currentOrder", "", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;I)V", "getTrackingContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "getCurrentOrder", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ReminderCardTrackingInfo {
        public static final int $stable = 8;
        private final int currentOrder;

        @NotNull
        private final RecommenderTrackingContent.ReminderCardTrackingContent trackingContent;

        public ReminderCardTrackingInfo(@NotNull RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent, int i) {
            Intrinsics.checkNotNullParameter(reminderCardTrackingContent, "trackingContent");
            this.trackingContent = reminderCardTrackingContent;
            this.currentOrder = i;
        }

        public static /* synthetic */ ReminderCardTrackingInfo copy$default(ReminderCardTrackingInfo reminderCardTrackingInfo, RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reminderCardTrackingContent = reminderCardTrackingInfo.trackingContent;
            }
            if ((i2 & 2) != 0) {
                i = reminderCardTrackingInfo.currentOrder;
            }
            return reminderCardTrackingInfo.copy(reminderCardTrackingContent, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommenderTrackingContent.ReminderCardTrackingContent getTrackingContent() {
            return this.trackingContent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCurrentOrder() {
            return this.currentOrder;
        }

        @NotNull
        public final ReminderCardTrackingInfo copy(@NotNull RecommenderTrackingContent.ReminderCardTrackingContent trackingContent, int currentOrder) {
            Intrinsics.checkNotNullParameter(trackingContent, "trackingContent");
            return new ReminderCardTrackingInfo(trackingContent, currentOrder);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReminderCardTrackingInfo)) {
                return false;
            }
            ReminderCardTrackingInfo reminderCardTrackingInfo = (ReminderCardTrackingInfo) other;
            return Intrinsics.areEqual(this.trackingContent, reminderCardTrackingInfo.trackingContent) && this.currentOrder == reminderCardTrackingInfo.currentOrder;
        }

        public final int getCurrentOrder() {
            return this.currentOrder;
        }

        @NotNull
        public final RecommenderTrackingContent.ReminderCardTrackingContent getTrackingContent() {
            return this.trackingContent;
        }

        public int hashCode() {
            return (this.trackingContent.hashCode() * 31) + Integer.hashCode(this.currentOrder);
        }

        @NotNull
        public String toString() {
            return "ReminderCardTrackingInfo(trackingContent=" + this.trackingContent + ", currentOrder=" + this.currentOrder + ")";
        }
    }

    @Inject
    public RecommenderGpReminderUiItemFactoryProvider() {
    }

    public static /* synthetic */ RecommenderGpPurchaseReminderUiItemFactory provide$default(RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider, RecommenderGpPurchaseReminderSectionContent recommenderGpPurchaseReminderSectionContent, ReminderCardTrackingInfo reminderCardTrackingInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            reminderCardTrackingInfo = null;
        }
        return recommenderGpReminderUiItemFactoryProvider.provide(recommenderGpPurchaseReminderSectionContent, reminderCardTrackingInfo);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final RecommenderGpPurchaseReminderUiItemFactory provide(@NotNull RecommenderGpPurchaseReminderSectionContent reminderType, @Nullable ReminderCardTrackingInfo trackingInfo) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(reminderType, "reminderType");
        if (reminderType instanceof RecommenderDayOfGpPurchaseReminderSection) {
            return new RecommenderGpPurchaseDayOfReminderUiItemFactory((RecommenderDayOfGpPurchaseReminderSection) reminderType, trackingInfo);
        }
        if (reminderType instanceof RecommenderPreArrivalGpPurchaseReminderSection) {
            return new RecommenderGpPurchasePreArrivalReminderUiItemFactory((RecommenderPreArrivalGpPurchaseReminderSection) reminderType, trackingInfo);
        }
        throw new NoWhenBranchMatchedException();
    }
}
