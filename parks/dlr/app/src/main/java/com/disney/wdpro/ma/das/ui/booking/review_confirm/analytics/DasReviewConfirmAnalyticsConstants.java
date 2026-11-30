package com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics;

import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/DasReviewConfirmAnalyticsConstants;", "", "<init>", "()V", "ACTION_REVIEW_CONFIRM_IMPORTANT_DETAILS", "", "ACTION_REVIEW_CONFIRM_VIEW_PARTY_EXPAND", "ACTION_REVIEW_CONFIRM_VIEW_PARTY_COLLAPSE", "ACTION_REVIEW_CONFIRM", "ACTION_VIEW_MY_PLANS", "VALUE_REVIEW_CONFIRM_PAGE_NAME", "VALUE_REVIEW_CONFIRMATION_STATE_NAME", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasReviewConfirmAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_REVIEW_CONFIRM = "Confirm";

    @NotNull
    public static final String ACTION_REVIEW_CONFIRM_IMPORTANT_DETAILS = "ImportantDetails";

    @NotNull
    public static final String ACTION_REVIEW_CONFIRM_VIEW_PARTY_COLLAPSE = "ViewParty_Collapse";

    @NotNull
    public static final String ACTION_REVIEW_CONFIRM_VIEW_PARTY_EXPAND = "ViewParty_Expand";

    @NotNull
    public static final String ACTION_VIEW_MY_PLANS = "ViewMyPlans";

    @NotNull
    public static final DasReviewConfirmAnalyticsConstants INSTANCE = new DasReviewConfirmAnalyticsConstants();

    @NotNull
    public static final String VALUE_REVIEW_CONFIRMATION_STATE_NAME = "tools/das/confirmation";

    @NotNull
    public static final String VALUE_REVIEW_CONFIRM_PAGE_NAME = "tools/das/reviewandconfirm";

    private DasReviewConfirmAnalyticsConstants() {
    }
}
