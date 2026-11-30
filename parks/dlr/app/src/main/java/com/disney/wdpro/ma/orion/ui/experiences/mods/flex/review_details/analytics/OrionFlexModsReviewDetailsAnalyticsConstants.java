package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsConstants;", "", "<init>", "()V", "ACTION_REVIEW_SEE_IMPORTANT_DETAILS", "", "ACTION_PLANS_DURING_THIS_TIME", "ACTION_REVIEW_CHANGE_PARTY", "ACTION_REVIEW_CONFIRM", "KEY_CHANGE_DETAIL", "KEY_LINK_TYPE", "VALUE_LINK_CATEGORY", "VALUE_FLOW_NAME", "VALUE_STORE", "VALUE_LINK_TYPE", "ACTION_REVIEW_PLANS_DURING_THIS_TIME_EXPAND", "ACTION_REVIEW_PLANS_DURING_THIS_TIME_CLOSE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewDetailsAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_PLANS_DURING_THIS_TIME = "Review_PlansDuringThisTime";

    @NotNull
    public static final String ACTION_REVIEW_CHANGE_PARTY = "Review_ChangeParty";

    @NotNull
    public static final String ACTION_REVIEW_CONFIRM = "Review_Confirm";

    @NotNull
    public static final String ACTION_REVIEW_PLANS_DURING_THIS_TIME_CLOSE = "Review_PlansDuringThisTimeClose";

    @NotNull
    public static final String ACTION_REVIEW_PLANS_DURING_THIS_TIME_EXPAND = "Review_PlansDuringThisTimeExpand";

    @NotNull
    public static final String ACTION_REVIEW_SEE_IMPORTANT_DETAILS = "Review_ImportantDetails";

    @NotNull
    public static final OrionFlexModsReviewDetailsAnalyticsConstants INSTANCE = new OrionFlexModsReviewDetailsAnalyticsConstants();

    @NotNull
    public static final String KEY_CHANGE_DETAIL = "change.detail";

    @NotNull
    public static final String KEY_LINK_TYPE = "link.type";

    @NotNull
    public static final String VALUE_FLOW_NAME = "Genie_Plus_Modification";

    @NotNull
    public static final String VALUE_LINK_CATEGORY = "GeniePlusModify";

    @NotNull
    public static final String VALUE_LINK_TYPE = "Swap:";

    @NotNull
    public static final String VALUE_STORE = "Experience";

    private OrionFlexModsReviewDetailsAnalyticsConstants() {
    }
}
