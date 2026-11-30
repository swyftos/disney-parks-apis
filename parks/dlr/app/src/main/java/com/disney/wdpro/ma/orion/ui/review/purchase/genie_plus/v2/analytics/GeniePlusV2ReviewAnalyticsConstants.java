package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewAnalyticsConstants;", "", "<init>", "()V", "VALUE_REVIEW_DETAILS_CONFLICT_WARNING", "", "ACTION_REVIEW_OFFER_EXPIRED", "ACTION_REVIEW_OFFER_EXPIRED_START_OVER", "ACTION_REVIEW_FLOW_LEAVE_FLOW_STAY", "ACTION_REVIEW_FLOW_LEAVE_FLOW_LEAVE", "ACTION_REVIEW_REMOVE_PRODUCT_KEEP", "ACTION_REVIEW_REMOVE_PRODUCT_REMOVE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusV2ReviewAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_REVIEW_FLOW_LEAVE_FLOW_LEAVE = "Review_LeaveFlow_Leave";

    @NotNull
    public static final String ACTION_REVIEW_FLOW_LEAVE_FLOW_STAY = "Review_LeaveFlow_Stay";

    @NotNull
    public static final String ACTION_REVIEW_OFFER_EXPIRED = "Review_OfferExpired";

    @NotNull
    public static final String ACTION_REVIEW_OFFER_EXPIRED_START_OVER = "Review_OfferExpired_StartOver";

    @NotNull
    public static final String ACTION_REVIEW_REMOVE_PRODUCT_KEEP = "Review_RemoveProduct_Keep";

    @NotNull
    public static final String ACTION_REVIEW_REMOVE_PRODUCT_REMOVE = "Review_RemoveProduct_Remove";

    @NotNull
    public static final GeniePlusV2ReviewAnalyticsConstants INSTANCE = new GeniePlusV2ReviewAnalyticsConstants();

    @NotNull
    public static final String VALUE_REVIEW_DETAILS_CONFLICT_WARNING = "CONFLICT";

    private GeniePlusV2ReviewAnalyticsConstants() {
    }
}
