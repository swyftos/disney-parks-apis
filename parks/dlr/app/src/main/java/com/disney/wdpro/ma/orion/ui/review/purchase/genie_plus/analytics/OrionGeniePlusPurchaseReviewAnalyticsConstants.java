package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/OrionGeniePlusPurchaseReviewAnalyticsConstants;", "", "<init>", "()V", "KEY_GP_ADD_PRICE", "", "ACTION_GP_PURCHASE_REVIEW_CONTINUE", "ACTION_GP_PURCHASE_IMPORTANT_DETAILS", "ACTION_GP_PURCHASE_CHANGE_PARTY", "VALUE_GP_PURCHASE_REVIEW_PAGE_NAME", "VALUE_GENIE_PLUS", "GENIE_PURCHASE_UC_ANALYTICS_PATH", "GENIE_PURCHASE_ANALYTICS_LINK_CATEGORY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusPurchaseReviewAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_GP_PURCHASE_CHANGE_PARTY = "ReviewParty_ChangeParty";

    @NotNull
    public static final String ACTION_GP_PURCHASE_IMPORTANT_DETAILS = "ReviewParty_ImportantDetails";

    @NotNull
    public static final String ACTION_GP_PURCHASE_REVIEW_CONTINUE = "PurchaseGenie_Continue";

    @NotNull
    public static final String GENIE_PURCHASE_ANALYTICS_LINK_CATEGORY = "OrionSelection";

    @NotNull
    public static final String GENIE_PURCHASE_UC_ANALYTICS_PATH = "magicaccess/orionselection/";

    @NotNull
    public static final OrionGeniePlusPurchaseReviewAnalyticsConstants INSTANCE = new OrionGeniePlusPurchaseReviewAnalyticsConstants();

    @NotNull
    public static final String KEY_GP_ADD_PRICE = "gplusaddprice";

    @NotNull
    public static final String VALUE_GENIE_PLUS = "Genie Plus";

    @NotNull
    public static final String VALUE_GP_PURCHASE_REVIEW_PAGE_NAME = "commerce/experience/geniepluspurchase/reviewdetails";

    private OrionGeniePlusPurchaseReviewAnalyticsConstants() {
    }
}
