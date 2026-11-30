package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderDayOfGpPurchaseReminderSection;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "reminders", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard;", "<init>", "(Ljava/util/List;)V", "getReminders", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderDayOfGpPurchaseReminderSection extends RecommenderGpPurchaseReminderSectionContent {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderDayOfGpPurchaseReminderSection(@NotNull List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> list) {
        super(null);
        Intrinsics.checkNotNullParameter(list, "reminders");
        this.reminders = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderDayOfGpPurchaseReminderSection copy$default(RecommenderDayOfGpPurchaseReminderSection recommenderDayOfGpPurchaseReminderSection, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommenderDayOfGpPurchaseReminderSection.reminders;
        }
        return recommenderDayOfGpPurchaseReminderSection.copy(list);
    }

    @NotNull
    public final List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> component1() {
        return this.reminders;
    }

    @NotNull
    public final RecommenderDayOfGpPurchaseReminderSection copy(@NotNull List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        return new RecommenderDayOfGpPurchaseReminderSection(reminders);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecommenderDayOfGpPurchaseReminderSection) && Intrinsics.areEqual(this.reminders, ((RecommenderDayOfGpPurchaseReminderSection) other).reminders);
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent
    @NotNull
    public List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> getReminders() {
        return this.reminders;
    }

    public int hashCode() {
        return this.reminders.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderDayOfGpPurchaseReminderSection(reminders=" + this.reminders + ")";
    }
}
