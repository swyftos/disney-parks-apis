package com.disney.wdpro.recommender.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b)\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/core/QueryParametersConstants;", "", "<init>", "()V", "QP_GUEST_TYPE", "", "QP_RESORT_GUEST_TYPE", "QP_GUEST_IDS", "QP_PARK_ID", "QP_DATE", "QP_IS_PRE_ARRIVAL", "QP_CONFIRMATION_NUMBER", "QP_HAS_GATE_CLICKED", "QP_GENIE_PLUS_PRICE", "QP_ITINERARY_ANALYTICS_ENTITLEMENTS", "QP_DAY_VIEW", "QP_SKIP_VQS", "QP_SKIP_EAS", "QP_HAS_ONBOARDED", "QP_IS_PARK_HOP_ELIGIBLE", "QP_HAS_GENIE_PLUS", "QP_AGE_GROUPS", "QP_QUANTITIES", "QP_START_DATE", "QP_DEEPLINK", "QP_TIME", "QP_SKIP_HOW_TO_PURCHASE_SETUP", "QP_MERLIN_STEP", "QP_VERSION", "QP_IS_ROPE_DROP", "QP_DISPLAY_DATE", "QP_COMPLETION_DEEPLINK", "QP_POP", "QP_TAB", "QP_HAS_SEEN_INTRO", "QP_SHOW_CLOSE_ICON", "QP_ONBOARDED_GUEST_IDS", "QP_FACILITY_ID", "QP_PLAN_ID", "VERSION_THREE", "TAB_DAY", "TAB_TIP", "QP_PATH_MERLIN_ONBOARDING", "QP_MERLIN_PREFERENCES", "QP_GENIE_PLUS_STANDALONE", "QP_PARK_HOPPER", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QueryParametersConstants {
    public static final int $stable = 0;

    @NotNull
    public static final QueryParametersConstants INSTANCE = new QueryParametersConstants();

    @NotNull
    public static final String QP_AGE_GROUPS = "ageGroups";

    @NotNull
    public static final String QP_COMPLETION_DEEPLINK = "completionDeepLink";

    @NotNull
    public static final String QP_CONFIRMATION_NUMBER = "confirmationNumber";

    @NotNull
    public static final String QP_DATE = "date";

    @NotNull
    public static final String QP_DAY_VIEW = "dayView";

    @NotNull
    public static final String QP_DEEPLINK = "deeplink";

    @NotNull
    public static final String QP_DISPLAY_DATE = "displayDate";

    @NotNull
    public static final String QP_FACILITY_ID = "facilityId";

    @NotNull
    public static final String QP_GENIE_PLUS_PRICE = "geniePlusPrice";

    @NotNull
    public static final String QP_GENIE_PLUS_STANDALONE = "merlin/genieplusstandalone";

    @NotNull
    public static final String QP_GUEST_IDS = "guestIds";

    @NotNull
    public static final String QP_GUEST_TYPE = "guestType";

    @NotNull
    public static final String QP_HAS_GATE_CLICKED = "hasGateClicked";

    @NotNull
    public static final String QP_HAS_GENIE_PLUS = "hasGeniePlus";

    @NotNull
    public static final String QP_HAS_ONBOARDED = "hasOnboarded";

    @NotNull
    public static final String QP_HAS_SEEN_INTRO = "hasSeenIntro";

    @NotNull
    public static final String QP_IS_PARK_HOP_ELIGIBLE = "isParkHopEligible";

    @NotNull
    public static final String QP_IS_PRE_ARRIVAL = "isPreArrival";

    @NotNull
    public static final String QP_IS_ROPE_DROP = "isRopeDrop";

    @NotNull
    public static final String QP_ITINERARY_ANALYTICS_ENTITLEMENTS = "itineraryAnalyticsEntitlements";

    @NotNull
    public static final String QP_MERLIN_PREFERENCES = "merlin/preferences";

    @NotNull
    public static final String QP_MERLIN_STEP = "merlinStep";

    @NotNull
    public static final String QP_ONBOARDED_GUEST_IDS = "onboardedGuestIds";

    @NotNull
    public static final String QP_PARK_HOPPER = "merlin/parkhopper";

    @NotNull
    public static final String QP_PARK_ID = "parkId";

    @NotNull
    public static final String QP_PATH_MERLIN_ONBOARDING = "merlin/onboarding";

    @NotNull
    public static final String QP_PLAN_ID = "planId";

    @NotNull
    public static final String QP_POP = "pop";

    @NotNull
    public static final String QP_QUANTITIES = "quantities";

    @NotNull
    public static final String QP_RESORT_GUEST_TYPE = "resortGuestType";

    @NotNull
    public static final String QP_SHOW_CLOSE_ICON = "showCloseIcon";

    @NotNull
    public static final String QP_SKIP_EAS = "skipEAs";

    @NotNull
    public static final String QP_SKIP_HOW_TO_PURCHASE_SETUP = "skipHowToPurchaseSetup";

    @NotNull
    public static final String QP_SKIP_VQS = "skipVQs";

    @NotNull
    public static final String QP_START_DATE = "startDate";

    @NotNull
    public static final String QP_TAB = "tab";

    @NotNull
    public static final String QP_TIME = "time";

    @NotNull
    public static final String QP_VERSION = "version";

    @NotNull
    public static final String TAB_DAY = "day";

    @NotNull
    public static final String TAB_TIP = "tip";

    @NotNull
    public static final String VERSION_THREE = "3";

    private QueryParametersConstants() {
    }
}
