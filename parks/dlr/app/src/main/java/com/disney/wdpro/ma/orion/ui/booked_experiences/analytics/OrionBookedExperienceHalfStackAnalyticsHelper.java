package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics;

import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackAnalyticsHelper;", "", "<init>", "(Ljava/lang/String;I)V", OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_GET_DETAILS, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_CANCEL_PLAN, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_BOOK_ANOTHER, "Modify", OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_VIEW_MY_DAY, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_PURCHASE_ANOTHER, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_JOIN_ANOTHER, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_REDEEM, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LEAVE_QUEUE, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionBookedExperienceHalfStackAnalyticsHelper {
    GetDetails,
    CancelPlan,
    BookAnother,
    Modify,
    ViewMyDay,
    PurchaseAnother,
    JoinAnother,
    Redeem,
    LeaveQueue;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<OrionBookedExperienceHalfStackAnalyticsHelper> getEntries() {
        return $ENTRIES;
    }
}
