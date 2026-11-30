package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bM\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsConstants;", "", "<init>", "()V", "ACTION_NEXT_SHOW_VIEW_DETAILS", "", "ACTION_STANDBY_LINE_VIEW_DETAILS", "ACTION_VQ_JOIN", "ACTION_VQ_VIEW_QUEUES", "ACTION_VQ_JOIN_ANOTHER", "ACTION_VQ_PRESELECT_PARTY", "ACTION_PURCHASE_EA", "ACTION_EA_PURCHASE_ANOTHER", "ACTION_EDIT_PREFERENCES", "ACTION_CHANGE_PARK", "ACTION_PULL_TO_REFRESH", "ACTION_LL_INCLUDED_WITH_GENIE", "ACTION_LL_MAKE_ANOTHER_SELECTION", "ACTION_PRODUCT_DETAILS", "ACTION_EXPERIENCES_TAB_CLICK", "ACTION_DINING_TAB_CLICK", "ACTION_DISNEY_GENIE_PLUS_PURCHASE", "ACTION_EXPAND_BANNER_CLICK", "VALUE_BOOKED_EXPERIENCE_CARD_CLICK", "ACTION_WDW_BUNDLE_BANNER_CLICK", "ACTION_DLR_BUNDLE_BANNER_CLICK", "ACTION_WDW_PREMIER_PASS_CHANGE_DATE", "ACTION_WDW_PREMIER_EXPERIENCE_CARD_CLICK", "ACTION_WDW_PREMIER_SHOW_PARTY_CLICK", "ACTION_WDW_PREMIER_PHOTO_PASS_LENSES_CLICK", "ACTION_DLR_PREMIER_PASS_CHANGE_DATE", "ACTION_DLR_PREMIER_EXPERIENCE_CARD_CLICK", "ACTION_DLR_PREMIER_SHOW_PARTY_CLICK", "ACTION_DLR_PREMIER_PHOTO_PASS_LENSES_CLICK", "actionMultiPassModifyCardClick", "destinationName", "actionMultiPassAudiotalesCardClick", "actionMultiPassPhotoPassLensesCardClick", "actionMultiPassPurchaseAnotherCardClick", "KEY_WAIT_TIME", "KEY_DISCOVERY_SOURCE", "KEY_SEARCH_RESULTS", "KEY_PAGE_VARIANT", "KEY_VIEW_TYPE", "VALUE_LINK_CATEGORY", "VALUE_FLOW_NAME", "VALUE_LINK_CATEGORY_GENIE_PLUS_MODIFY", "VALUE_ACCESS_TYPE_ON", "VALUE_ACCESS_TYPE_OFF", "LIGHTNING_LANE_TOGGLE_ON", "LIGHTNING_LANE_TOGGLE_OFF", "VALUE_STATE_NO_EXPERIENCES", "VALUE_STATE_NO_DINING", "VALUE_PRODUCT_CATEGORY_TIPBOARD", "VALUE_TIPBOARD_EXPERIENCES_PAGE_NAME", "VALUE_TIPBOARD_DINING_PAGE_NAME", "VALUE_DISCOVERY_SOURCE_TIPBOARD", "VALUE_STATE_AVAILABILITY_EXPERIENCES_ERROR", "VALUE_STATE_AVAILABILITY_DINING_ERROR", "VALUE_FLOW_NAME_GENIE_TIPBOARD", "VALUE_PAGE_VARIANT_EXPERIENCES", "VALUE_PAGE_VARIANT_DINING", "VALUE_PAGE_VARIANT_UNKNOWN", "VALUE_ONBOARDING_EXPERIENCES_STATUS_COMPLETE", "VALUE_ONBOARDING_EXPERIENCES_STATUS_NOT_COMPLETE", "VALUE_AVAILABILITY_ERROR_USER_ALERT", "VALUE_AVAILABILITY_ERROR_RELOAD", "VALUE_NO_PREFERRED_EXPERIENCES", "VALUE_HALF_STACK_GET_DETAILS", "VALUE_HALF_STACK_FLEX_MODS", "VALUE_HALF_STACK_MODIFY_PLAN", "VALUE_HALF_STACK_CANCEL_PLAN", "VALUE_HALF_STACK_BOOK_ANOTHER", "VALUE_HALF_STACK_VIEW_MY_DAY", "VALUE_HALF_STACK_PURCHASE_ANOTHER", "VALUE_HALF_STACK_JOIN_ANOTHER", "VALUE_HALF_STACK_REDEEM", "VALUE_HALF_STACK_LEAVE_QUEUE", "VALUE_HALF_STACK_DISMISS", "VALUE_HALF_STACK_USER_ALERT", "VALUE_FLOW_NAME_GENIE_PLUS_MODIFICATION", "VALUE_HALF_STACK_LINK_TYPE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_CHANGE_PARK = "ChangePark";

    @NotNull
    public static final String ACTION_DINING_TAB_CLICK = "Dining";

    @NotNull
    public static final String ACTION_DISNEY_GENIE_PLUS_PURCHASE = "BannerClick";

    @NotNull
    public static final String ACTION_DLR_BUNDLE_BANNER_CLICK = "dlr_experience_tipboard_experiences_banner_click";

    @NotNull
    public static final String ACTION_DLR_PREMIER_EXPERIENCE_CARD_CLICK = "dlr_experience_tipboard_premierpass_seeexperiences_click";

    @NotNull
    public static final String ACTION_DLR_PREMIER_PASS_CHANGE_DATE = "dlr_experience_tipboard_premierpass_modify_click";

    @NotNull
    public static final String ACTION_DLR_PREMIER_PHOTO_PASS_LENSES_CLICK = "dlr_experience_tipboard_premierpass_photopasslenses_click";

    @NotNull
    public static final String ACTION_DLR_PREMIER_SHOW_PARTY_CLICK = "dlr_experience_tipboard_premierpass_showparty_click";

    @NotNull
    public static final String ACTION_EA_PURCHASE_ANOTHER = "LightningLane_PurchaseAnother";

    @NotNull
    public static final String ACTION_EDIT_PREFERENCES = "MyTopPicks_EditSelections";

    @NotNull
    public static final String ACTION_EXPAND_BANNER_CLICK = "ExpandBannerClick";

    @NotNull
    public static final String ACTION_EXPERIENCES_TAB_CLICK = "Experiences";

    @NotNull
    public static final String ACTION_LL_INCLUDED_WITH_GENIE = "LightningLane_IncludedwithDisneyGenie";

    @NotNull
    public static final String ACTION_LL_MAKE_ANOTHER_SELECTION = "LightningLane_MakeAnotherSelection";

    @NotNull
    public static final String ACTION_NEXT_SHOW_VIEW_DETAILS = "NextShow_ViewDetails";

    @NotNull
    public static final String ACTION_PRODUCT_DETAILS = "ProductDetails";

    @NotNull
    public static final String ACTION_PULL_TO_REFRESH = "PullToRefresh";

    @NotNull
    public static final String ACTION_PURCHASE_EA = "LightningLane_Purchase";

    @NotNull
    public static final String ACTION_STANDBY_LINE_VIEW_DETAILS = "StandbyLine_ViewDetails";

    @NotNull
    public static final String ACTION_VQ_JOIN = "VirtualQueue_JoinQueue";

    @NotNull
    public static final String ACTION_VQ_JOIN_ANOTHER = "VirtualQueue_JoinAnother";

    @NotNull
    public static final String ACTION_VQ_PRESELECT_PARTY = "VirtualQueue_PreselectParty";

    @NotNull
    public static final String ACTION_VQ_VIEW_QUEUES = "VirtualQueue_ViewQueues";

    @NotNull
    public static final String ACTION_WDW_BUNDLE_BANNER_CLICK = "wdw_experience_tipboard_experiences_banner_click";

    @NotNull
    public static final String ACTION_WDW_PREMIER_EXPERIENCE_CARD_CLICK = "wdw_experience_tipboard_premierpass_seeexperiences_click";

    @NotNull
    public static final String ACTION_WDW_PREMIER_PASS_CHANGE_DATE = "wdw_experience_tipboard_premierpass_modify_click";

    @NotNull
    public static final String ACTION_WDW_PREMIER_PHOTO_PASS_LENSES_CLICK = "wdw_experience_tipboard_premierpass_photopasslenses_click";

    @NotNull
    public static final String ACTION_WDW_PREMIER_SHOW_PARTY_CLICK = "wdw_experience_tipboard_premierpass_showparty_click";

    @NotNull
    public static final OrionExperienceAnalyticsConstants INSTANCE = new OrionExperienceAnalyticsConstants();

    @NotNull
    public static final String KEY_DISCOVERY_SOURCE = "discovery.source";

    @NotNull
    public static final String KEY_PAGE_VARIANT = "page.variant";

    @NotNull
    public static final String KEY_SEARCH_RESULTS = "search.results";

    @NotNull
    public static final String KEY_VIEW_TYPE = "view.type";

    @NotNull
    public static final String KEY_WAIT_TIME = "waittime";

    @NotNull
    public static final String LIGHTNING_LANE_TOGGLE_OFF = "LLToggle_Off";

    @NotNull
    public static final String LIGHTNING_LANE_TOGGLE_ON = "LLToggle_On";

    @NotNull
    public static final String VALUE_ACCESS_TYPE_OFF = "Access_Type:";

    @NotNull
    public static final String VALUE_ACCESS_TYPE_ON = "Access_Type:LightningLane";

    @NotNull
    public static final String VALUE_AVAILABILITY_ERROR_RELOAD = "Error_ReloadTipBoard";

    @NotNull
    public static final String VALUE_AVAILABILITY_ERROR_USER_ALERT = "LOAD_ERROR";

    @NotNull
    public static final String VALUE_BOOKED_EXPERIENCE_CARD_CLICK = "ExperienceCardClick";

    @NotNull
    public static final String VALUE_DISCOVERY_SOURCE_TIPBOARD = "TipBoard";

    @NotNull
    public static final String VALUE_FLOW_NAME = "Genie_TipBoard";

    @NotNull
    public static final String VALUE_FLOW_NAME_GENIE_PLUS_MODIFICATION = "Genie_Plus_Modification";

    @NotNull
    public static final String VALUE_FLOW_NAME_GENIE_TIPBOARD = "Genie_TipBoard";

    @NotNull
    public static final String VALUE_HALF_STACK_BOOK_ANOTHER = "BookAnother";

    @NotNull
    public static final String VALUE_HALF_STACK_CANCEL_PLAN = "CancelPlan";

    @NotNull
    public static final String VALUE_HALF_STACK_DISMISS = "Drawer_Close";

    @NotNull
    public static final String VALUE_HALF_STACK_FLEX_MODS = "FlexMods";

    @NotNull
    public static final String VALUE_HALF_STACK_GET_DETAILS = "GetDetails";

    @NotNull
    public static final String VALUE_HALF_STACK_JOIN_ANOTHER = "JoinAnother";

    @NotNull
    public static final String VALUE_HALF_STACK_LEAVE_QUEUE = "LeaveQueue";

    @NotNull
    public static final String VALUE_HALF_STACK_LINK_TYPE = "AdditionalCTA:Ellipsis";

    @NotNull
    public static final String VALUE_HALF_STACK_MODIFY_PLAN = "ModifyPlan";

    @NotNull
    public static final String VALUE_HALF_STACK_PURCHASE_ANOTHER = "PurchaseAnother";

    @NotNull
    public static final String VALUE_HALF_STACK_REDEEM = "Redeem";

    @NotNull
    public static final String VALUE_HALF_STACK_USER_ALERT = "Drawer_UserAlert";

    @NotNull
    public static final String VALUE_HALF_STACK_VIEW_MY_DAY = "ViewMyDay";

    @NotNull
    public static final String VALUE_LINK_CATEGORY = "TipBoard";

    @NotNull
    public static final String VALUE_LINK_CATEGORY_GENIE_PLUS_MODIFY = "GeniePlusModify";

    @NotNull
    public static final String VALUE_NO_PREFERRED_EXPERIENCES = "noPreferredExperiences";

    @NotNull
    public static final String VALUE_ONBOARDING_EXPERIENCES_STATUS_COMPLETE = "GEXP:Onboarded|";

    @NotNull
    public static final String VALUE_ONBOARDING_EXPERIENCES_STATUS_NOT_COMPLETE = "GEXP:NotOnboarded|";

    @NotNull
    public static final String VALUE_PAGE_VARIANT_DINING = "Dining";

    @NotNull
    public static final String VALUE_PAGE_VARIANT_EXPERIENCES = "Experiences";

    @NotNull
    public static final String VALUE_PAGE_VARIANT_UNKNOWN = "Unknown";

    @NotNull
    public static final String VALUE_PRODUCT_CATEGORY_TIPBOARD = "TipBoard";

    @NotNull
    public static final String VALUE_STATE_AVAILABILITY_DINING_ERROR = "tools/experience/tipboard/dining/error";

    @NotNull
    public static final String VALUE_STATE_AVAILABILITY_EXPERIENCES_ERROR = "tools/experience/tipboard/experiences/error";

    @NotNull
    public static final String VALUE_STATE_NO_DINING = "tools/experience/tipboard/dining/noexpavailable";

    @NotNull
    public static final String VALUE_STATE_NO_EXPERIENCES = "tools/experience/tipboard/experiences/noexpavailable";

    @NotNull
    public static final String VALUE_TIPBOARD_DINING_PAGE_NAME = "tools/experience/tipboard/dining";

    @NotNull
    public static final String VALUE_TIPBOARD_EXPERIENCES_PAGE_NAME = "tools/experience/tipboard/experiences";

    private OrionExperienceAnalyticsConstants() {
    }

    @NotNull
    public final String actionMultiPassAudiotalesCardClick(@NotNull String destinationName) {
        Intrinsics.checkNotNullParameter(destinationName, "destinationName");
        return destinationName + "_experience_tipboard_multipass_audiotales_click";
    }

    @NotNull
    public final String actionMultiPassModifyCardClick(@NotNull String destinationName) {
        Intrinsics.checkNotNullParameter(destinationName, "destinationName");
        return destinationName + "_experience_tipboard_multipass_modify_click";
    }

    @NotNull
    public final String actionMultiPassPhotoPassLensesCardClick(@NotNull String destinationName) {
        Intrinsics.checkNotNullParameter(destinationName, "destinationName");
        return destinationName + "_experience_tipboard_multipass_photopasslenses_click";
    }

    @NotNull
    public final String actionMultiPassPurchaseAnotherCardClick(@NotNull String destinationName) {
        Intrinsics.checkNotNullParameter(destinationName, "destinationName");
        return destinationName + "_experience_tipboard_multipass_purchaseanother_click";
    }
}
