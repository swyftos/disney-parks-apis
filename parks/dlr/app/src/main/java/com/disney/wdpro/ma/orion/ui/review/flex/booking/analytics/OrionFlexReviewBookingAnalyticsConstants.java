package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsConstants;", "", "<init>", "()V", "VALUE_GENIE_PLUS_STORE", "", "VALUE_GENIE_PLUS_REVIEW_PAGE_NAME", "VALUE_GENIE_PLUS_SOLD_OUT_STATE", "ACTION_REVIEW_IMPORTANT_DETAILS", "ACTION_REVIEW_CHANGE_PARTY", "ACTION_REVIEW_PLANS_DURING_THIS_TIME_CLOSE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexReviewBookingAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_REVIEW_CHANGE_PARTY = "Review_ChangeParty";

    @NotNull
    public static final String ACTION_REVIEW_IMPORTANT_DETAILS = "Review_ImportantDetails";

    @NotNull
    public static final String ACTION_REVIEW_PLANS_DURING_THIS_TIME_CLOSE = "Review_PlansDuringThisTimeClose";

    @NotNull
    public static final OrionFlexReviewBookingAnalyticsConstants INSTANCE = new OrionFlexReviewBookingAnalyticsConstants();

    @NotNull
    public static final String VALUE_GENIE_PLUS_REVIEW_PAGE_NAME = "tools/experience/genieplus/reserve/review";

    @NotNull
    public static final String VALUE_GENIE_PLUS_SOLD_OUT_STATE = "commerce/experience/genieplus/reserve/reviewdetails/soldout";

    @NotNull
    public static final String VALUE_GENIE_PLUS_STORE = "Experience";

    private OrionFlexReviewBookingAnalyticsConstants() {
    }
}
