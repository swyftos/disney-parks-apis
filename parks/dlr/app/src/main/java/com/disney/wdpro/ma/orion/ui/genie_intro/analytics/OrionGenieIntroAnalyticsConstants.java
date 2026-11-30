package com.disney.wdpro.ma.orion.ui.genie_intro.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsConstants;", "", "<init>", "()V", "STATE_GENIE_PLUS_PURCHASE_INTRO", "", "STATE_GENIE_PLUS_ELIGIBLE_ATTRACTIONS", "STATE_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG", "ACTION_PURCHASE_GENIE_PLUS", "ACTION_PURCHASE_BOOK_LIGHTNING_LANE", "ACTION_SELECT_GENIE_PLUS_SEE_ELIGIBLE_EXP", "ACTION_GENIE_PLUS_PURCHASE_INTRO_TERMS_AND_CONDITIONS", "ACTION_GENIE_PLUS_PURCHASE_INTRO_SEE_EXPERIENCES", "ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_EXPANDED", "ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_COLLAPSED", "ACTION_GENIE_PLUS_PURCHASE_INTRO_CONFIRM_DATE", "ACTION_GENIE_PLUS_PURCHASE_INTRO_USER_ALERT", "ACTION_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG_RELOAD", "KEY_GPLUS_ADD_PRICE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGenieIntroAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_CONFIRM_DATE = "Intro_ConfirmDate";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_COLLAPSED = "Intro_LearnAboutGeniePlusCollapse";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_EXPANDED = "Intro_LearnAboutGeniePlusExpand";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_SEE_EXPERIENCES = "Intro_SeeExperiences";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_TERMS_AND_CONDITIONS = "Intro_TermsandConditions";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_INTRO_USER_ALERT = "User Alert";

    @NotNull
    public static final String ACTION_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG_RELOAD = "Error_TryAgain";

    @NotNull
    public static final String ACTION_PURCHASE_BOOK_LIGHTNING_LANE = "GeniePlusPurchase_BookLightningLane";

    @NotNull
    public static final String ACTION_PURCHASE_GENIE_PLUS = "GeniePlusPurchase_PurchaseGeniePlus";

    @NotNull
    public static final String ACTION_SELECT_GENIE_PLUS_SEE_ELIGIBLE_EXP = "SelectGeniePlus_SeeEligibleExp";

    @NotNull
    public static final OrionGenieIntroAnalyticsConstants INSTANCE = new OrionGenieIntroAnalyticsConstants();

    @NotNull
    public static final String KEY_GPLUS_ADD_PRICE = "gplusaddprice";

    @NotNull
    public static final String STATE_GENIE_PLUS_ELIGIBLE_ATTRACTIONS = "tools/experience/geniepluspurchase/eligibleattractions";

    @NotNull
    public static final String STATE_GENIE_PLUS_PURCHASE_INTRO = "tools/experience/geniepluspurchase/introlanding";

    @NotNull
    public static final String STATE_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG = "commerce/experience/geniepluspurchase/error";

    private OrionGenieIntroAnalyticsConstants() {
    }
}
