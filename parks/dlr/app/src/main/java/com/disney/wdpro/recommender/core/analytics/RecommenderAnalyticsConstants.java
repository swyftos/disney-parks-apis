package com.disney.wdpro.recommender.core.analytics;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\bf\u0018\u0000 \u00022\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants;", "", "Companion", "GuestEntitlementsParkPassType", "GuestEntitlementsGuestAdmissionType", "GuestEntitlementsParkHopperStatus", "GuestEntitlementsGeniePlusStatus", "GuestEntitlementsGeniePlusType", "UserAlertType", "AnalyticsPassType", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderAnalyticsConstants {

    @NotNull
    public static final String ABTEST = "ABTest";

    @NotNull
    public static final String ANALYTICS_DATE_FORMAT = "MM/dd/yyyy";

    @NotNull
    public static final String ANALYTICS_SLIST_ITINERARY_DATE_TIME_FORMAT = "yyyy-MM-dd h:mmaa";

    @NotNull
    public static final String ANALYTICS_SLIST_TIME_FORMAT = "HHmm";

    @NotNull
    public static final String ANALYTICS_TIME_FORMAT = "hh:mma";

    @NotNull
    public static final String BACK_PRESSED = "Back";

    @NotNull
    public static final String BAR = "|";

    @NotNull
    public static final String CATEGORY_BASE = "BuildMyDay";

    @NotNull
    public static final String CATEGORY_EXPERIENCE = "Experience";

    @NotNull
    public static final String CATEGORY_GEXP = "gexp";

    @NotNull
    public static final String CATEGORY_MY_DAY = "MyDay";

    @NotNull
    public static final String CATEGORY_VQ = "VQ";

    @NotNull
    public static final String CHECK_IN_STATUS = "checkInStatus";

    @NotNull
    public static final String CLICK_CONTENT_STORYBOOK = "com.disney.itinerary.photopassstories";

    @NotNull
    public static final String CLICK_ORIGIN_ADDITIONAL_CTA = "AdditionalCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_ALERT_CTA = "AlertCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_ALERT_PRIMARY_CTA = "AlertPrimaryCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_ALERT_SECONDARY_CTA = "AlertSecondaryCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_CONTENT = "Content:";

    @NotNull
    public static final String CLICK_ORIGIN_ELLIPSIS_CTA = "EllipsisCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_PRIMARY_CTA = "PrimaryCTA:";

    @NotNull
    public static final String CLICK_ORIGIN_SECONDARDY_CTA = "SecondaryCTA:";

    @NotNull
    public static final String CLOSE = "Close";
    public static final char COMMA_CHARACTER = ',';

    @NotNull
    public static final String CREATE_PARTY_ADD_GUEST = "SelectParty_AddGuest";

    @NotNull
    public static final String CREATE_PARTY_CONTINUE = "SelectParty_Continue";

    @NotNull
    public static final String CREATE_PARTY_DESELECT_ALL = "SelectParty_DeselectAll";

    @NotNull
    public static final String CREATE_PARTY_LINKTICKET_OR_PASS = "SelectParty_LinkTicketorPass";

    @NotNull
    public static final String CREATE_PARTY_NAME = "tools/experience/buildmyday/selectparty";

    @NotNull
    public static final String CREATE_PARTY_REMOVE_GUEST = "SelectParty_RemoveGuest";

    @NotNull
    public static final String CREATE_PARTY_SELECTPARTY_CHAT = "SelectParty_Chat";

    @NotNull
    public static final String CREATE_PARTY_SELECT_ALL = "SelectParty_SelectAll";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DATEPARK_SLIDER_TOGGLE_OFF = "DatePark_Slider_Toggle_Off";

    @NotNull
    public static final String DATEPARK_SLIDER_TOGGLE_ON = "DatePark_Slider_Toggle_On";

    @NotNull
    public static final String DATE_CHANGE_SELECT = "DateChange_Select";

    @NotNull
    public static final String DINE_DAYS_REMAINING = "dineDaysRemaining";

    @NotNull
    public static final String DISCOVERY_SOURCE_ONBOARDING = "Onboarding";

    @NotNull
    public static final String DISNEY_GENIE_PLUS_LABEL = "Disney GeniePlus";

    @NotNull
    public static final String DISNEY_GENIE_PLUS_SOLD_OUT_CONFLICT_LABEL = "SoldOut";

    @NotNull
    public static final String EA = "EA";

    @NotNull
    public static final String EEC_DAYS_REMAINING = "eecDaysRemaining";

    @NotNull
    public static final String ELLIPSIS = "Ellipsis";

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String ENTITY_TYPE_SUFFIX = "entityType=";

    @NotNull
    public static final String EVAR_101 = "eVar101=";

    @NotNull
    public static final String EVENTS_PLACEHOLDER = "[events]";

    @NotNull
    public static final String EVENT_140 = "event140";

    @NotNull
    public static final String EVENT_209 = "event209";

    @NotNull
    public static final String EVENT_227 = "event227";

    @NotNull
    public static final String EVENT_276 = "event276";

    @NotNull
    public static final String Event140Event276 = "event140,event276";

    @NotNull
    public static final String Event209Event140 = "event209,event140";

    @NotNull
    public static final String Event227_1 = "event227=1";

    @NotNull
    public static final String FAVORITE_EXP_BACK = "FavoriteExp_Back";

    @NotNull
    public static final String FAVORITE_EXP_CATEGORY_SELECT = "SelectExperiences_CategorySelect[CAT]";

    @NotNull
    public static final String FAVORITE_EXP_CATEGORY_VISIBLE = "SelectExperiences_CategoryVisible[CAT]";

    @NotNull
    public static final String FAVORITE_EXP_CONTINUE = "SelectExperiences_Continue";

    @NotNull
    public static final String FAVORITE_EXP_PAGE_NAME = "tools/buildmyday/book/favoriteexp";

    @NotNull
    public static final String FAVORITE_EXP_SELECT = "SelectExperiences_[CAT][ACT]";

    @NotNull
    public static final String FAVORITE_EXP_SELECT_ADD = "Add";

    @NotNull
    public static final String FAVORITE_EXP_SELECT_REMOVE = "Remove";

    @NotNull
    public static final String FAVORITE_EXP_SKIP = "SelectExperiences_Skip";

    @NotNull
    public static final String FLEX_EA_SELECT_CONTINUE = "SelectGeniePlusReserve_Continue";

    @NotNull
    public static final String FLEX_EA_SELECT_NOT_NOW = "SelectGeniePlusReserve_NotNow";

    @NotNull
    public static final String FLEX_EA_SELECT_PURCHASE = "SelectGeniePlusReserve_Select";

    @NotNull
    public static final String FLOW_GENIE_HOMESCREEN = "Homepage";

    @NotNull
    public static final String FLOW_GENIE_ITINERARY = "Genie_Itinerary";

    @NotNull
    public static final String FLOW_GENIE_ONBOARDING = "Genie_Onboarding";

    @NotNull
    public static final String FLOW_GENIE_PLUS_PURCHASE = "Genie_Plus_Purchase";

    @NotNull
    public static final String GENIE_PLUS_ELIGIBLE_ATTRACTIONS_NAME = "tools/experience/buildmyday/geniepluspurchase/eligibleattractions";

    @NotNull
    public static final String GENIE_PLUS_LABEL = "GeniePlus";

    @NotNull
    public static final String GENIE_PLUS_NAME = "tools/experience/buildmyday/selectgeniepluspurchase";

    @NotNull
    public static final String GENIE_PLUS_PRODUCT_STRING_FOOTER_KEY = "gplus;";

    @NotNull
    public static final String GENIE_PLUS_PURCHASE = "SelectGeniePlusPurchase_Purchase";

    @NotNull
    public static final String GENIE_PLUS_PURCHASE_CALL = "SelectGeniePlusPurchase_Call";

    @NotNull
    public static final String GENIE_PLUS_SEE_ELIGIBLE_EXPERIENCES = "SelectGeniePlus_SeeEligibleExp";

    @NotNull
    public static final String GENIE_PLUS_SELECT_ELIGIBLE_ATTRACTIONS = "EligibleAttractions_Details";

    @NotNull
    public static final String GENIE_PLUS_SKIP = "SelectGeniePlusPurchase_Skip";

    @NotNull
    public static final String GENIE_PLUS_S_LIST_1_FOOTER_KEY = ":LL:";

    @NotNull
    public static final String GENIE_PLUS_TERMS_AND_CONDITIONS = "SelectGeniePlusPurchase_TermsandConditions";

    @NotNull
    public static final String GENIE_PLUS_TERMS_AND_CONDITIONS_NAME = "tools/experience/buildmyday/geniepluspurchase/termsandconditions";

    @NotNull
    public static final String GET_EA_SELECT_CONTINUE = "SelectEA_Continue";

    @NotNull
    public static final String GET_EA_SELECT_NOT_NOW = "SelectEA_NotNow";

    @NotNull
    public static final String GET_EA_SELECT_PURCHASE = "SelectEA_Purchase";

    @NotNull
    public static final String GEXP_STATUS_NOT_ONBOARDED = "GEXP:NotOnboarded|";

    @NotNull
    public static final String GEXP_STATUS_ONBOARDED = "GEXP:Onboarded|";

    @NotNull
    public static final String GUEST_ADM_INELIGIBLE_LABEL = "ADMIneligible:";

    @NotNull
    public static final String GUEST_ELIGIBLE_LABEL = "Eligible:";

    @NotNull
    public static final String GUEST_ENTITLEMENTS_ADMISSION_LABEL = "ADM";

    @NotNull
    public static final String GUEST_ENTITLEMENTS_GENIE_PLUS_LABEL = "GP";

    @NotNull
    public static final String GUEST_ENTITLEMENTS_PARKHOPPER_LABEL = "PH";

    @NotNull
    public static final String GUEST_ENTITLEMENTS_PARK_PASS = "DPP";

    @NotNull
    public static final String GUEST_ENTITLEMENTS_PARK_PASS_LABEL = "Park";

    @NotNull
    public static final String GUEST_INELIGIBLE_LABEL = "Ineligible:";

    @NotNull
    public static final String GUEST_PARK_INELIGIBLE_LABEL = "ParkIneligible:";

    @NotNull
    public static final String HEIGHT_CONSIDERATION_SELECTED = "heightConsiderationsSelected";

    @NotNull
    public static final String ISECLD_CATG_NEW_KEY = "[catg_new]";

    @NotNull
    public static final String ISECLD_CATG_OLD_KEY = "[catg_old]";

    @NotNull
    public static final String ISECLD_NAME_NEW_KEY = "[name_new]";

    @NotNull
    public static final String ISECLD_NAME_OLD_KEY = "[name_old]";

    @NotNull
    public static final String ISECLD_OSID_NEW_KEY = "[OSID_new]";

    @NotNull
    public static final String ISECLD_OSID_OLD_KEY = "[OSID_old]";

    @NotNull
    public static final String ITINERARY = "Itinerary";

    @NotNull
    public static final String ITINERARY_CARD_CLICK = "ItineraryCardClick";

    @NotNull
    public static final String ITINERARY_CHANGE_DATE = "ChangeDate";

    @NotNull
    public static final String ITINERARY_CHANGE_PARKS_SELECT = "ParkHopper_SelectNextParkExp";

    @NotNull
    public static final String ITINERARY_CHAT = "MyDay:Chat";

    @NotNull
    public static final String ITINERARY_DAY_OF_LOADING = "tools/experience/myday/dayofarrival/list";

    @NotNull
    public static final String ITINERARY_EDIT_PREFERENCES = "EditPreferences";

    @NotNull
    public static final String ITINERARY_FUTURE_PLANS_SELECT = "MyPlans";

    @NotNull
    public static final String ITINERARY_LINK_ENTITLEMENTS = "LinkEntitlements";

    @NotNull
    public static final String ITINERARY_LOAD_ERROR = "LoadError_UserAlert";

    @NotNull
    public static final String ITINERARY_LOCATION_CHANGE_GET_DIRECTIONS = "LocationChange_GetDirections";

    @NotNull
    public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE = "CompletedActivity";

    @NotNull
    public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE_CANCEL = "CompletedActivityNoKeep";

    @NotNull
    public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE_CONFIRM = "CompletedActivityYesRemove";

    @NotNull
    public static final String ITINERARY_MODIFICATION_LOADING_NAME = "tools/experience/myday/modification/loading";

    @NotNull
    public static final String ITINERARY_MY_DAY_VIEW = "MyDayView";

    @NotNull
    public static final String ITINERARY_NAME = "tools/myday/list";

    @NotNull
    public static final String ITINERARY_PRE_ARRIVAL_LOADING = "tools/experience/myday/prearrival/list";

    @NotNull
    public static final String ITINERARY_PULL_TO_REFRESH = "PullToRefresh";

    @NotNull
    public static final String ITINERARY_REMOVE_ITEM_FAILURE_NAME = "tools/experience/myday/removeexperience/error";

    @NotNull
    public static final String ITINERARY_SELECT_DATE = "tools/experience/myday/selectdate";

    @NotNull
    public static final String ITINERARY_SUBMENU_GET_DIRECTIONS = "GetDirections";

    @NotNull
    public static final String ITINERARY_SUBMENU_KEEP_ITINERARY = "KeepItinerary";

    @NotNull
    public static final String ITINERARY_SUBMENU_MODIFICATION_CTA = "[park]_experience_myday_[pass_type]_modification_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_MODIFY_DLR = "dlr_experience_myday_multipass_modification_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_MODIFY_PLAN = "ModifyPlan";

    @NotNull
    public static final String ITINERARY_SUBMENU_MODIFY_WDW = "wdw_experience_myday_multipass_modification_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_NOTE_GET_DETAILS = "Note_GetDetails";

    @NotNull
    public static final String ITINERARY_SUBMENU_PARK_KEY = "park";

    @NotNull
    public static final String ITINERARY_SUBMENU_PARTY_SECTION_CTA_DLR = "dlr_experience_myday_multipass_book_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_PARTY_SECTION_CTA_WDW = "wdw_experience_myday_multipass_book_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_PASS_TYPE_KEY = "pass_type";

    @NotNull
    public static final String ITINERARY_SUBMENU_PHOTOPASS_LENSES_CTA = "[park]_experience_myday_[pass_type]_photopasslenses_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_PHOTOPASS_PHOTO_CTA = "[park]_experience_myday_[pass_type]_photopassphoto_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_REDEEM = "AccessRedemptionBarcode";

    @NotNull
    public static final String ITINERARY_SUBMENU_REMOVE_FROM_ITINERARY = "RemovefromItinerary";

    @NotNull
    public static final String ITINERARY_SUBMENU_REMOVE_ITEM = "RemoveItem";

    @NotNull
    public static final String ITINERARY_SUBMENU_SHOW_PARTY_CTA = "[park]_experience_myday_[pass_type]_showparty_click";

    @NotNull
    public static final String ITINERARY_SUBMENU_SWAP_EXPERIENCES = "SwapExperiences";

    @NotNull
    public static final String ITINERARY_SUBMENU_VIEW_DETAILS = "ViewDetails";

    @NotNull
    public static final String ITINERARY_SUBMENU_VIEW_PARTY = "ViewParty";

    @NotNull
    public static final String ITINERARY_SUBMENU_VIEW_PARTY_NAME = "tools/experience/myday/partyview";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_ERROR = "ChangeExpError_UserAlert";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL = "ChangeExp_Fail";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_GO_BACK = "ChangeExp_FailGoBack";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_TRY_AGAIN = "ChangeExp_FailTryAgain";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_LINK_DETAIL = "Existing_[OSID_old]_[name_old]_[catg_old]:Select_[OSID_new]_[name_new]_[catg_new]";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SELECT = "ChangeExp_SelectExperience";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SUCCESS = "ChangeExp_Success";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SWIPE = "ChangeExp_Swipe";

    @NotNull
    public static final String ITINERARY_SWAP_EXPERIENCE_NAME = "tools/experience/myday/changeexperience";

    @NotNull
    public static final String ITINERARY_TIP_BOARD = "TipBoard";

    @NotNull
    public static final String ITINERARY_USER_ALERT = "Itinerary_UserAlert";

    @NotNull
    public static final String ITINERARY_VIEW_MAP = "ViewMap";

    @NotNull
    public static final String JAM_CONTINUE = "NSFAllSet_Continue";

    @NotNull
    public static final String JAM_PAGE_NAME = "tools/experience/buildmyday/notsofast";

    @NotNull
    public static final String JAM_REMOVE_GUEST = "RemoveGuest";

    @NotNull
    public static final String JOIN_VIRTUAL_QUEUE_NAME = "tools/experience/buildmyday/selectvirtualqueue";

    @NotNull
    public static final String JOIN_VQ_SELECT_NOT_NOW = "SelectQueue_NotNow";

    @NotNull
    public static final String JOIN_VQ_SELECT_QUEUE = "SelectQueue_Start";

    @NotNull
    public static final String KEY_ABTEST = "abtest";

    @NotNull
    public static final String KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String KEY_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String KEY_ASSET_ID = "assetid";

    @NotNull
    public static final String KEY_BOOKING_DATE = "booking.date";

    @NotNull
    public static final String KEY_BOOKING_WINDOW = "booking.window";

    @NotNull
    public static final String KEY_CART_ADD = "cart.add";

    @NotNull
    public static final String KEY_CART_OPEN = "cart.open";

    @NotNull
    public static final String KEY_CART_REMOVE = "cart.remove";

    @NotNull
    public static final String KEY_CHECK_IN_STATUS = "checkin.status";

    @NotNull
    public static final String KEY_CONFIRMATION = "confirmation";

    @NotNull
    public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

    @NotNull
    public static final String KEY_CONTENT_ID = "contentid";

    @NotNull
    public static final String KEY_CURRENT_HOUR = "current.hour";

    @NotNull
    public static final String KEY_DAYS_REMAINING = "days.remaining";

    @NotNull
    public static final String KEY_DISCOVERY_SOURCE = "discovery.source";

    @NotNull
    public static final String KEY_ENTITLEMENTS = "entitlements";

    @NotNull
    public static final String KEY_ENTITY_SUBTYPE = "entitysubtype";

    @NotNull
    public static final String KEY_EVENTS = "&&events";

    @NotNull
    public static final String KEY_FAMILY_SIZE = "friendsfamily.size";

    @NotNull
    public static final String KEY_FASTPASS_PARK = "fastpass.park";

    @NotNull
    public static final String KEY_FASTPASS_PARTY_SIZE = "fastpass.partysize";

    @NotNull
    public static final String KEY_FASTPASS_TIME = "fastpass.time";

    @NotNull
    public static final String KEY_FASTPASS_WINDOW = "fastpass.window";

    @NotNull
    public static final String KEY_FILTER_EXPERIENCE = "filter.experience";

    @NotNull
    public static final String KEY_FLOW_NAME = "flow.name";

    @NotNull
    public static final String KEY_GENIEDATES_AVAILABLE = "geniedates.available";

    @NotNull
    public static final String KEY_GENIEONBOARD_COMPLETE = "genieonboard.complete";

    @NotNull
    public static final String KEY_IMAGEORDER = "imageorder";

    @NotNull
    public static final String KEY_INTEREST_LIST = "interest.list";

    @NotNull
    public static final String KEY_ITINERARY_ID = "itinerary.id";

    @NotNull
    public static final String KEY_LIGHTNING_LANE_BANNER = "LightningLaneBannerDisplay";

    @NotNull
    public static final String KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String KEY_LINK_DETAIL = "link.detail";

    @NotNull
    public static final String KEY_LINK_TYPE = "link.type";

    @NotNull
    public static final String KEY_LOCATION = "location";

    @NotNull
    public static final String KEY_MODULE_CONTEXT = "module.context";

    @NotNull
    public static final String KEY_MOD_START = "mod.start";

    @NotNull
    public static final String KEY_MOD_SUCCESS = "mod.success";

    @NotNull
    public static final String KEY_MOD_TYPE = "mod.type";

    @NotNull
    public static final String KEY_MUST_DO_LIST = "mustdo.list";

    @NotNull
    public static final String KEY_ONESOURCE_ID = "onesourceid";

    @NotNull
    public static final String KEY_PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String KEY_PARK = "park";

    @NotNull
    public static final String KEY_PARKHOPPER = "parkhopper";

    @NotNull
    public static final String KEY_PARTY_ELIGIBILITY = "party.eligibility";

    @NotNull
    public static final String KEY_PARTY_MAKEUP = "party.makeup";

    @NotNull
    public static final String KEY_PARTY_SIZE = "party.size";

    @NotNull
    public static final String KEY_PREFERENCES_LIST = "preferences.list";

    @NotNull
    public static final String KEY_PREMIER_PASS_BANNER = "PremierPassBannerDisplay";

    @NotNull
    public static final String KEY_PRODUCTS = "&&products";

    @NotNull
    public static final String KEY_PRODUCT_PRICE = "product.price";

    @NotNull
    public static final String KEY_REQUEST_FULFILLMENT = "request.fulfillment";

    @NotNull
    public static final String KEY_SEARCH_DATE = "search.date";

    @NotNull
    public static final String KEY_SEARCH_PARTYSIZE = "search.partysize";

    @NotNull
    public static final String KEY_SEARCH_RESULTS = "search.results";

    @NotNull
    public static final String KEY_SEARCH_TIME = "search.time";

    @NotNull
    public static final String KEY_SEARCH_WINDOW = "search.window";

    @NotNull
    public static final String KEY_SEARCH_WINDOWDAYS = "search.windowdays";

    @NotNull
    public static final String KEY_SLIDER_HOURS = "slider.hours";

    @NotNull
    public static final String KEY_SLIDER_TIME = "slider.time";

    @NotNull
    public static final String KEY_STATUS = "status";

    @NotNull
    public static final String KEY_STORE = "store";

    @NotNull
    public static final String KEY_S_LIST = "s.list1";

    @NotNull
    public static final String KEY_TICKET_TYPE = "ticket.type";

    @NotNull
    public static final String KEY_TOTAL_PARTY_SIZE = "total.partysize";

    @NotNull
    public static final String KEY_USER_ALERT = "user.alert";

    @NotNull
    public static final String KEY_VIEW_TYPE = "view.type";

    @NotNull
    public static final String KEY_VQ_ELIGIBILITY = "vq.eligibility";

    @NotNull
    public static final String LINK_CATEGORY_DASHBOARD = "Dashboard";

    @NotNull
    public static final String LINK_ENTITLEMENTS = "LinkEntitlements";

    @NotNull
    public static final String LL_PRODUCT_STRING_FOOTER_KEY = "EA;";

    @NotNull
    public static final String LL_S_LIST_1_FOOTER_KEY = ":EA:";

    @NotNull
    public static final String LOADERROR_BUYTICKETS = "LoadError_BuyTickets";

    @NotNull
    public static final String LOADERROR_CLOSE = "LoadError_Close";

    @NotNull
    public static final String LOADERROR_LINKTICKET = "LoadError_LinkTicket";

    @NotNull
    public static final String LOADERROR_MAKERESERVATION = "LoadError_MakeReservation";

    @NotNull
    public static final String LOADERROR_TRYAGAIN = "LoadError_TryAgain";

    @NotNull
    public static final String LOADERROR_USERALERT = "LoadError_UserAlert";

    @NotNull
    public static final String LOADING_EAEXPERIENCES_NAME = "tools/experience/buildmyday/loadingexpaccess";

    @NotNull
    public static final String LOADING_ELIGIBILITY_CLOSE = "LoadingEligibility_Close";

    @NotNull
    public static final String LOADING_ELIGIBILITY_NAME = "tools/buildmyday/loadingeligibility";

    @NotNull
    public static final String LOADING_ELIGIBLITY_PAGE_NAME = "tools/buildmyday/book/loadingeligibility";

    @NotNull
    public static final String LOADING_EXPERIENCES_NAME = "tools/experience/buildmyday/loadingexperiences";

    @NotNull
    public static final String LOADING_GENIE_PLUS_NAME = "tools/experience/buildmyday/loadinggenieplus";

    @NotNull
    public static final String LOADING_GUESTS_NAME = "tools/experience/buildmyday/loadingguests";

    @NotNull
    public static final String LOADING_INTERESTS_NAME = "tools/experience/buildmyday/loadinginterests";

    @NotNull
    public static final String LOADING_JOIN_VQ_NAME = "tools/experience/buildmyday/loadingvq";

    @NotNull
    public static final String LOADING_PARK_NAME = "tools/experience/buildmyday/loadingpark";

    @NotNull
    public static final String LOADING_PREFERENCES_NAME = "tools/experience/buildmyday/loadingintpref";

    @NotNull
    public static final String LOCATION = "Location";

    @NotNull
    public static final String MODULE_CONTEXT_PHOTOPASS_STORIES = "Disney Photopass Stories";

    @NotNull
    public static final String MODULE_CONTEXT_RECOMMENDATION = "recommendation";

    @NotNull
    public static final String MULTIPLE = "multiple";

    @NotNull
    public static final String MUST_DOS_NAME = "tools/experience/buildmyday/selectexperiences";

    @NotNull
    public static final String MY_PLANS = "My Plans";

    @NotNull
    public static final String NO = "N";

    @NotNull
    public static final String NOT_DISPLAYED = "ND";

    @NotNull
    public static final String NOT_SO_FAST_BACK = "[NSF]_NotSoFast_Back";

    @NotNull
    public static final String NOT_SO_FAST_CLOSE = "[NSF]_NotSoFast_Close";

    @NotNull
    public static final String NOT_SO_FAST_CONTINUE = "[NSF]_NotSoFast_Continue";

    @NotNull
    public static final String NOT_SO_FAST_PAGE_NAME = "tools/buildmyday/book/tools/genie/book/[NSF]/nsf";

    @NotNull
    public static final String NO_AVAILABLE_EAEXPERIENCES_NAME = "tools/experience/buildmyday/loadingnoavailexpaccess";

    @NotNull
    public static final String NO_AVAILABLE_VQ_NAME = "tools/experience/buildmyday/loadingnoavailvq";

    @NotNull
    public static final String NO_DATA = "ND";

    @NotNull
    public static final String OLCI = "OLCI";

    @NotNull
    public static final String ONBOARDING_DATEPARK_CHANGEPARK = "DatePark_ChangePark";

    @NotNull
    public static final String ONBOARDING_DATEPARK_CHANGEPARKSELECTION = "DatePark_ChangeParkSelection";

    @NotNull
    public static final String ONBOARDING_DATEPARK_CONTINUE = "DatePark_Continue";

    @NotNull
    public static final String ONBOARDING_DATEPARK_PARKSELECTION = "DatePark_ParkSelection";

    @NotNull
    public static final String ONBOARDING_DATEPARK_SELECTPARK = "DatePark_SelectPark";

    @NotNull
    public static final String ONBOARDING_DFM = "tools/experience/buildmyday/dfm";

    @NotNull
    public static final String ONBOARDING_FINAL_LOADING_NAME = "tools/experience/buildmyday/loadingitinerary/onboardcomplete";

    @NotNull
    public static final String ONBOARDING_SELECT_DATE_PARK_NAME = "tools/experience/buildmyday/selectdatepark";

    @NotNull
    public static final String ONBOARD_NOPARKRESERVATION = "tools/experience/buildmyday/NoParkReservation";

    @NotNull
    public static final String ONBOARD_NOTICKETS = "tools/experience/buildmyday/Notickets";

    @NotNull
    public static final String ONBOARD_SELECT_DATEPARK_ERROR = "tools/experience/buildmyday/selectdatepark/error";

    @NotNull
    public static final String PAGE_NAME_BASE = "tools/buildmyday/book/";

    @NotNull
    public static final String PARKHOPPING_PEAK_CHANGEPARK = "ParkHoppingPeek_ChangePark";

    @NotNull
    public static final String PARKHOPPING_SELECTPARK = "ParkHopping_SelectPark";

    @NotNull
    public static final String PARK_ALL_DAY = "ParkHopping_Select_AllDay";

    @NotNull
    public static final String PARK_CHANGE_PARK = "ParkHopping_ChangePark";

    @NotNull
    public static final String PARK_CONTINUE = "ParkHopping_Continue";

    @NotNull
    public static final String PARK_HOP_ELIGIBLE = "Eligible";

    @NotNull
    public static final String PARK_HOP_ELIGIBLE_LABEL = "ParkHopEligible";

    @NotNull
    public static final String PARK_HOP_INELIGIBLE = "Ineligible";

    @NotNull
    public static final String PARK_HOP_LABEL = "ParkHop";

    @NotNull
    public static final String PARK_PARKHOPPING_TOGGLE_OFF = "ParkHopping_Toggle_Off";

    @NotNull
    public static final String PARK_PARKHOPPING_TOGGLE_ON = "ParkHopping_Toggle_On";

    @NotNull
    public static final String PARK_SPECIFIC_TIME = "ParkHopping_Select_SpecificTime";

    @NotNull
    public static final String POST_PURCHASE_PASS_BANNER_CONTENTID = "com.disney.dashboard.module.lightninglaneoffer";

    @NotNull
    public static final String POST_PURCHASE_PASS_BANNER_LINK_CATEGORY = "Dashboard";

    @NotNull
    public static final String POST_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME = "Lightning Lane Purchase";

    @NotNull
    public static final String POST_PURCHASE_PASS_BANNER_PRIMARY_CTA = "PrimaryCTA";

    @NotNull
    public static final String POST_PURCHASE_PASS_BANNER_SECONDARY_CTA = "SecondaryCTA";

    @NotNull
    public static final String PREFERENCES_LOADED_NAME = "tools/experience/buildmyday/selectpreferences";

    @NotNull
    public static final String PREFERENCES_SELECT = "SelectPreferences";

    @NotNull
    public static final String PREFERENCES_SELECT_ACCESSIBILITY = "Preferences_SelectAccessibility";

    @NotNull
    public static final String PREFERENCES_SELECT_HEIGHT = "Preferences_SelectHeight";

    @NotNull
    public static final String PREMIER_BANNER_ONE_SOURCE_ID = "RA|LL_PPA";

    @NotNull
    public static final String PREMIER_BANNER_SECTION = "Booked";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_CONTENTID = "com.disney.dashboard.module.lightninglaneoffer";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_LINK_TYPE_KEY = "link.type";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME = "Lightning Lane Purchase";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_PRIMARY_CTA = "PrimaryCTA";

    @NotNull
    public static final String PRE_PURCHASE_PASS_BANNER_SECONDARY_CTA = "SecondaryCTA";

    @NotNull
    public static final String PRIMARY_LABEL = "Primary";

    @NotNull
    public static final String PRODUCT_STRING_ENTITLEMENT_PURCHASE = "entitlementpurchase";

    @NotNull
    public static final String PRODUCT_STRING_G_EXP = "gexp";

    @NotNull
    public static final String PRODUCT_STRING_G_PLUS = "gplus";

    @NotNull
    public static final String PRODUCT_STRING_VQ = "VQ";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_AUDIO_TOUR = "Audio Tour";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_DPP = "Park Pass";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_LL_EA_NSFP_EEXP = "Experience";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_PR = "Park Reservation";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_RES = "Resort Stay";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_TSR_MO = "Dining";

    @NotNull
    public static final String PRODUCT_TYPE_SLIST_VQ = "VQ";

    @NotNull
    public static final String RA_GENIE_STATUS_NOT_ONBOARDED = "NotOnboarded";

    @NotNull
    public static final String RA_GENIE_STATUS_ONBOARDED = "Onboarded";

    @NotNull
    public static final String RA_GEXP_STATUS = "GEXP:";

    @NotNull
    public static final String RA_GEXP_TYPE = "GEXP";

    @NotNull
    public static final String RA_LL_TYPE = "LL";

    @NotNull
    public static final String RA_ONBOARDING_TYPE = "ONBOARDING";

    @NotNull
    public static final String RA_SLIST_TYPE = "GEXP";
    public static final int RA_SUB_ORDER = 1;

    @NotNull
    public static final String RA_VQ_STATUS = "VQ:";

    @NotNull
    public static final String RA_VQ_TYPE = "VQ";

    @NotNull
    public static final String SELECT_EA_NAME = "tools/experience/buildmyday/selectexpaccess";

    @NotNull
    public static final String SELECT_FLEX_EA_NAME = "tools/experience/buildmyday/selectgenieplusreserve";

    @NotNull
    public static final String SELECT_INTERESTS_CATEGORY_SELECT = "SelectInterests_CategorySelect_[CAT]";

    @NotNull
    public static final String SELECT_INTERESTS_CONTINUE = "SelectInterests_Continue";

    @NotNull
    public static final String SELECT_INTERESTS_NAME = "tools/experience/buildmyday/selectinterests";

    @NotNull
    public static final String SELECT_INTERESTS_SKIP = "SelectInterests_Skip";

    @NotNull
    public static final String SELECT_PARK_NAME = "tools/experience/buildmyday/parkhopping";

    @NotNull
    public static final String SELECT_PARK_PEEK = "tools/buildmyday/parkhopping/selectparkpeek";

    @NotNull
    public static final String SHOW_ACCESSIBILITY_SELECTED = "showAccessibilitySelected";

    @NotNull
    public static final String SLIDER_TOGGLE_OFF = "SliderToggle:Off";

    @NotNull
    public static final String SLIDER_TOGGLE_ON = "SliderToggle:On";

    @NotNull
    public static final String STORE_EXPERIENCE = "Experience";

    @NotNull
    public static final String VQ_HEADER_ALMOST_TIME_ONBOARDING = "Almost time";

    @NotNull
    public static final String VQ_HEADER_GO_TIME_ONBOARDING = "Go time";

    @NotNull
    public static final String VQ_HEADER_NO_AVAIL_VQ_ONBOARDING = "go time no available VQs";

    @NotNull
    public static final String VQ_HEADER_NO_STANDBY_NO_VQ_ONBOARDING = "No Vqs No Standby";

    @NotNull
    public static final String WELCOME_BUILD_ITIN = "GetStarted";

    @NotNull
    public static final String WELCOME_PAGE_NAME = "tools/experience/buildmyday/welcome";

    @NotNull
    public static final String WELCOME_SKIP_TO_TIPS = "SkipToTipBoard";

    @NotNull
    public static final String YES = "Y";

    @NotNull
    public static final String ZERO_PRICE_FORMAT = "0.00";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SINGLE_PASS", "MULTI_PASS", "PREMIER_PASS", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AnalyticsPassType {
        SINGLE_PASS("singlepass"),
        MULTI_PASS("multipass"),
        PREMIER_PASS("premierpass");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AnalyticsPassType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AnalyticsPassType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b \u0002\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0010\f\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010à\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010á\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010â\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010å\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010æ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010è\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010é\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ê\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ë\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ì\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010í\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010î\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ï\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ñ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ò\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ó\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ô\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010õ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ö\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010÷\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ø\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ù\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ú\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010û\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ü\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ý\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010þ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ÿ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010¥\u0002\u001a\u00030¦\u0002X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0002\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0002\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0002\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0002\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0010\u0010Ø\u0002\u001a\u00030Ù\u0002X\u0080T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010à\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010á\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010â\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010å\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010æ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006ç\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$Companion;", "", "<init>", "()V", "ABTEST", "", "BACK_PRESSED", "CLOSE", "WELCOME_BUILD_ITIN", "WELCOME_SKIP_TO_TIPS", "CREATE_PARTY_SELECT_ALL", "CREATE_PARTY_DESELECT_ALL", "CREATE_PARTY_ADD_GUEST", "CREATE_PARTY_REMOVE_GUEST", "CREATE_PARTY_CONTINUE", "CREATE_PARTY_LINKTICKET_OR_PASS", "CREATE_PARTY_SELECTPARTY_CHAT", "PREFERENCES_SELECT_HEIGHT", "PREFERENCES_SELECT_ACCESSIBILITY", "PREFERENCES_SELECT", "JAM_REMOVE_GUEST", "JAM_CONTINUE", "LINK_ENTITLEMENTS", "PARK_CONTINUE", "PARK_CHANGE_PARK", "PARK_PARKHOPPING_TOGGLE_ON", "PARK_PARKHOPPING_TOGGLE_OFF", "PARKHOPPING_SELECTPARK", "PARKHOPPING_PEAK_CHANGEPARK", "PARK_SPECIFIC_TIME", "PARK_ALL_DAY", "DATE_CHANGE_SELECT", "DATEPARK_SLIDER_TOGGLE_ON", "DATEPARK_SLIDER_TOGGLE_OFF", "FAVORITE_EXP_BACK", "FAVORITE_EXP_SELECT", "FAVORITE_EXP_SELECT_ADD", "FAVORITE_EXP_SELECT_REMOVE", "FAVORITE_EXP_CATEGORY_SELECT", "FAVORITE_EXP_CATEGORY_VISIBLE", "FAVORITE_EXP_CONTINUE", "FAVORITE_EXP_SKIP", "LOADERROR_TRYAGAIN", "LOADERROR_CLOSE", "LOADERROR_LINKTICKET", "LOADERROR_BUYTICKETS", "LOADERROR_MAKERESERVATION", "LOADERROR_USERALERT", "LOADING_ELIGIBILITY_CLOSE", "NOT_SO_FAST_BACK", "NOT_SO_FAST_CLOSE", "NOT_SO_FAST_CONTINUE", "JOIN_VQ_SELECT_QUEUE", "JOIN_VQ_SELECT_NOT_NOW", "GENIE_PLUS_PURCHASE", "GENIE_PLUS_SKIP", "GENIE_PLUS_TERMS_AND_CONDITIONS", "GENIE_PLUS_SEE_ELIGIBLE_EXPERIENCES", "GENIE_PLUS_PURCHASE_CALL", "GENIE_PLUS_SELECT_ELIGIBLE_ATTRACTIONS", "GET_EA_SELECT_PURCHASE", "GET_EA_SELECT_NOT_NOW", "GET_EA_SELECT_CONTINUE", "FLEX_EA_SELECT_PURCHASE", "FLEX_EA_SELECT_NOT_NOW", "FLEX_EA_SELECT_CONTINUE", "SELECT_INTERESTS_CATEGORY_SELECT", "SELECT_INTERESTS_SKIP", "SELECT_INTERESTS_CONTINUE", "ITINERARY", "ITINERARY_CHANGE_PARKS_SELECT", "ITINERARY_FUTURE_PLANS_SELECT", "ITINERARY_CARD_CLICK", "ITINERARY_TIP_BOARD", "ITINERARY_LOAD_ERROR", "ITINERARY_MY_DAY_VIEW", "ITINERARY_PULL_TO_REFRESH", "ITINERARY_CHANGE_DATE", "ITINERARY_EDIT_PREFERENCES", "ITINERARY_USER_ALERT", "ITINERARY_VIEW_MAP", "ITINERARY_LOCATION_CHANGE_GET_DIRECTIONS", "ITINERARY_MARK_RECOMMENDATION_COMPLETE", "ITINERARY_MARK_RECOMMENDATION_COMPLETE_CANCEL", "ITINERARY_MARK_RECOMMENDATION_COMPLETE_CONFIRM", "ITINERARY_SUBMENU_VIEW_DETAILS", "ITINERARY_SUBMENU_SWAP_EXPERIENCES", "ITINERARY_SUBMENU_VIEW_PARTY", "ITINERARY_SUBMENU_REMOVE_FROM_ITINERARY", "ITINERARY_SUBMENU_KEEP_ITINERARY", "ITINERARY_SUBMENU_REMOVE_ITEM", "ITINERARY_SUBMENU_NOTE_GET_DETAILS", "ITINERARY_SUBMENU_REDEEM", "ITINERARY_SUBMENU_GET_DIRECTIONS", "ITINERARY_SUBMENU_MODIFY_PLAN", "ITINERARY_SUBMENU_MODIFY_DLR", "ITINERARY_SUBMENU_MODIFY_WDW", "ITINERARY_SUBMENU_PARTY_SECTION_CTA_DLR", "ITINERARY_SUBMENU_PARTY_SECTION_CTA_WDW", "ITINERARY_SUBMENU_MODIFICATION_CTA", "ITINERARY_SUBMENU_PHOTOPASS_LENSES_CTA", "ITINERARY_SUBMENU_PHOTOPASS_PHOTO_CTA", "ITINERARY_SUBMENU_SHOW_PARTY_CTA", "ITINERARY_SUBMENU_PARK_KEY", "ITINERARY_SUBMENU_PASS_TYPE_KEY", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SELECT", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_LINK_DETAIL", "ISECLD_OSID_OLD_KEY", "ISECLD_NAME_OLD_KEY", "ISECLD_CATG_OLD_KEY", "ISECLD_OSID_NEW_KEY", "ISECLD_NAME_NEW_KEY", "ISECLD_CATG_NEW_KEY", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SUCCESS", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SWIPE", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_TRY_AGAIN", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_GO_BACK", "ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_ERROR", "ITINERARY_LINK_ENTITLEMENTS", "ITINERARY_CHAT", "ONBOARDING_DATEPARK_CHANGEPARK", "ONBOARDING_DATEPARK_CHANGEPARKSELECTION", "ONBOARDING_DATEPARK_CONTINUE", "ONBOARDING_DATEPARK_PARKSELECTION", "ONBOARDING_DATEPARK_SELECTPARK", "MY_PLANS", "ELLIPSIS", "MULTIPLE", "WELCOME_PAGE_NAME", "GENIE_PLUS_NAME", "LOADING_GENIE_PLUS_NAME", "GENIE_PLUS_ELIGIBLE_ATTRACTIONS_NAME", "GENIE_PLUS_TERMS_AND_CONDITIONS_NAME", "LOADING_EXPERIENCES_NAME", "LOADING_INTERESTS_NAME", "LOADING_GUESTS_NAME", "LOADING_PARK_NAME", "CREATE_PARTY_NAME", "JAM_PAGE_NAME", "SELECT_PARK_NAME", "SELECT_PARK_PEEK", "MUST_DOS_NAME", "LOADING_ELIGIBILITY_NAME", "PREFERENCES_LOADED_NAME", "LOADING_PREFERENCES_NAME", "SELECT_INTERESTS_NAME", "LOADING_JOIN_VQ_NAME", "NO_AVAILABLE_VQ_NAME", "JOIN_VIRTUAL_QUEUE_NAME", "LOADING_EAEXPERIENCES_NAME", "NO_AVAILABLE_EAEXPERIENCES_NAME", "SELECT_EA_NAME", "SELECT_FLEX_EA_NAME", "ONBOARDING_SELECT_DATE_PARK_NAME", "ONBOARD_NOTICKETS", "ONBOARD_NOPARKRESERVATION", "ONBOARDING_DFM", "ONBOARDING_FINAL_LOADING_NAME", "ONBOARD_SELECT_DATEPARK_ERROR", "ITINERARY_NAME", "ITINERARY_DAY_OF_LOADING", "ITINERARY_PRE_ARRIVAL_LOADING", "ITINERARY_SWAP_EXPERIENCE_NAME", "ITINERARY_MODIFICATION_LOADING_NAME", "ITINERARY_REMOVE_ITEM_FAILURE_NAME", "ITINERARY_SELECT_DATE", "ITINERARY_SUBMENU_VIEW_PARTY_NAME", "PAGE_NAME_BASE", "FAVORITE_EXP_PAGE_NAME", "LOADING_ELIGIBLITY_PAGE_NAME", "NOT_SO_FAST_PAGE_NAME", "KEY_ABTEST", "KEY_ALERT_MESSAGE", "KEY_ALERT_TITLE", "KEY_ASSET_ID", "KEY_BOOKING_DATE", "KEY_BOOKING_WINDOW", "KEY_CART_ADD", "KEY_CART_REMOVE", "KEY_CART_OPEN", "KEY_CONFLICT_MESSAGE", "KEY_CONFIRMATION", "KEY_CONTENT_ID", "KEY_DISCOVERY_SOURCE", "KEY_ENTITLEMENTS", "KEY_ENTITY_SUBTYPE", "KEY_EVENTS", "KEY_FASTPASS_PARK", "KEY_FASTPASS_PARTY_SIZE", "KEY_FASTPASS_TIME", "KEY_FASTPASS_WINDOW", "KEY_FILTER_EXPERIENCE", "KEY_FAMILY_SIZE", "KEY_FLOW_NAME", "KEY_GENIEDATES_AVAILABLE", "KEY_GENIEONBOARD_COMPLETE", "KEY_IMAGEORDER", "KEY_LINK_CATEGORY", "KEY_LINK_DETAIL", "KEY_LINK_TYPE", "KEY_LOCATION", "KEY_MOD_START", "KEY_MOD_SUCCESS", "KEY_MOD_TYPE", "KEY_MODULE_CONTEXT", "KEY_ONESOURCE_ID", "KEY_PAGE_DETAIL_NAME", "KEY_PARK", "KEY_PARKHOPPER", "KEY_PARTY_ELIGIBILITY", "KEY_PARTY_MAKEUP", "KEY_PARTY_SIZE", "KEY_PRODUCT_PRICE", "KEY_PRODUCTS", "KEY_REQUEST_FULFILLMENT", "KEY_SEARCH_DATE", "KEY_SEARCH_PARTYSIZE", "KEY_SEARCH_RESULTS", "KEY_SEARCH_TIME", "KEY_SEARCH_WINDOW", "KEY_SEARCH_WINDOWDAYS", "KEY_SLIDER_TIME", "KEY_SLIDER_HOURS", "KEY_S_LIST", "KEY_STORE", "KEY_STATUS", "KEY_TICKET_TYPE", "KEY_TOTAL_PARTY_SIZE", "KEY_USER_ALERT", "KEY_VQ_ELIGIBILITY", "KEY_VIEW_TYPE", "KEY_ITINERARY_ID", "KEY_PREFERENCES_LIST", "KEY_DAYS_REMAINING", "KEY_CHECK_IN_STATUS", "KEY_INTEREST_LIST", "KEY_MUST_DO_LIST", "EEC_DAYS_REMAINING", "DINE_DAYS_REMAINING", "KEY_CURRENT_HOUR", "KEY_PREMIER_PASS_BANNER", "KEY_LIGHTNING_LANE_BANNER", "ANALYTICS_DATE_FORMAT", "ANALYTICS_TIME_FORMAT", "ANALYTICS_SLIST_TIME_FORMAT", "ANALYTICS_SLIST_ITINERARY_DATE_TIME_FORMAT", "CATEGORY_BASE", "CATEGORY_GEXP", "CATEGORY_MY_DAY", "CATEGORY_VQ", "CATEGORY_EXPERIENCE", "OLCI", "CHECK_IN_STATUS", "HEIGHT_CONSIDERATION_SELECTED", "SHOW_ACCESSIBILITY_SELECTED", "CLICK_ORIGIN_CONTENT", "CLICK_ORIGIN_ADDITIONAL_CTA", "CLICK_ORIGIN_PRIMARY_CTA", "CLICK_ORIGIN_SECONDARDY_CTA", "CLICK_ORIGIN_ALERT_CTA", "CLICK_ORIGIN_ALERT_PRIMARY_CTA", "CLICK_ORIGIN_ALERT_SECONDARY_CTA", "CLICK_ORIGIN_ELLIPSIS_CTA", "CLICK_CONTENT_STORYBOOK", "FLOW_GENIE_HOMESCREEN", "FLOW_GENIE_ITINERARY", "FLOW_GENIE_ONBOARDING", "FLOW_GENIE_PLUS_PURCHASE", "STORE_EXPERIENCE", "DISCOVERY_SOURCE_ONBOARDING", "VQ_HEADER_GO_TIME_ONBOARDING", "VQ_HEADER_ALMOST_TIME_ONBOARDING", "VQ_HEADER_NO_AVAIL_VQ_ONBOARDING", "VQ_HEADER_NO_STANDBY_NO_VQ_ONBOARDING", "GUEST_ENTITLEMENTS_PARK_PASS_LABEL", "GUEST_ENTITLEMENTS_PARK_PASS", "GUEST_ENTITLEMENTS_ADMISSION_LABEL", "GUEST_ENTITLEMENTS_PARKHOPPER_LABEL", "GUEST_ENTITLEMENTS_GENIE_PLUS_LABEL", "RA_GEXP_STATUS", "RA_VQ_STATUS", "RA_SLIST_TYPE", "RA_GENIE_STATUS_ONBOARDED", "RA_GENIE_STATUS_NOT_ONBOARDED", "PRODUCT_STRING_G_EXP", "PRODUCT_STRING_G_PLUS", "PRODUCT_STRING_ENTITLEMENT_PURCHASE", "PRODUCT_STRING_VQ", "RA_ONBOARDING_TYPE", "RA_GEXP_TYPE", "RA_LL_TYPE", "RA_VQ_TYPE", "RA_SUB_ORDER", "", "SLIDER_TOGGLE_ON", "SLIDER_TOGGLE_OFF", "BAR", "YES", "NO", "NOT_DISPLAYED", "NO_DATA", "EMPTY_STRING", "LINK_CATEGORY_DASHBOARD", "MODULE_CONTEXT_RECOMMENDATION", "MODULE_CONTEXT_PHOTOPASS_STORIES", "PARK_HOP_ELIGIBLE", "PARK_HOP_INELIGIBLE", "PARK_HOP_ELIGIBLE_LABEL", "GENIE_PLUS_LABEL", "DISNEY_GENIE_PLUS_LABEL", "DISNEY_GENIE_PLUS_SOLD_OUT_CONFLICT_LABEL", "PARK_HOP_LABEL", "PRIMARY_LABEL", "EA", "GUEST_ELIGIBLE_LABEL", "GUEST_INELIGIBLE_LABEL", "GUEST_ADM_INELIGIBLE_LABEL", "GUEST_PARK_INELIGIBLE_LABEL", "LOCATION", "EVENT_209", "EVENT_140", "EVENT_276", "EVENT_227", "EVAR_101", "GEXP_STATUS_ONBOARDED", "GEXP_STATUS_NOT_ONBOARDED", "PRODUCT_TYPE_SLIST_RES", "PRODUCT_TYPE_SLIST_TSR_MO", "PRODUCT_TYPE_SLIST_PR", "PRODUCT_TYPE_SLIST_DPP", "PRODUCT_TYPE_SLIST_LL_EA_NSFP_EEXP", "PRODUCT_TYPE_SLIST_AUDIO_TOUR", "PRODUCT_TYPE_SLIST_VQ", "ZERO_PRICE_FORMAT", "ENTITY_TYPE_SUFFIX", "Event209Event140", "Event140Event276", "EVENTS_PLACEHOLDER", "Event227_1", "LL_PRODUCT_STRING_FOOTER_KEY", "LL_S_LIST_1_FOOTER_KEY", "GENIE_PLUS_PRODUCT_STRING_FOOTER_KEY", "GENIE_PLUS_S_LIST_1_FOOTER_KEY", "COMMA_CHARACTER", "", "PREMIER_BANNER_ONE_SOURCE_ID", "PREMIER_BANNER_SECTION", "PRE_PURCHASE_PASS_BANNER_CONTENTID", "PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME", "PRE_PURCHASE_PASS_BANNER_LINK_TYPE_KEY", "PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME_KEY", "PRE_PURCHASE_PASS_BANNER_PRIMARY_CTA", "PRE_PURCHASE_PASS_BANNER_SECONDARY_CTA", "POST_PURCHASE_PASS_BANNER_LINK_CATEGORY", "POST_PURCHASE_PASS_BANNER_CONTENTID", "POST_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME", "POST_PURCHASE_PASS_BANNER_PRIMARY_CTA", "POST_PURCHASE_PASS_BANNER_SECONDARY_CTA", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ABTEST = "ABTest";

        @NotNull
        public static final String ANALYTICS_DATE_FORMAT = "MM/dd/yyyy";

        @NotNull
        public static final String ANALYTICS_SLIST_ITINERARY_DATE_TIME_FORMAT = "yyyy-MM-dd h:mmaa";

        @NotNull
        public static final String ANALYTICS_SLIST_TIME_FORMAT = "HHmm";

        @NotNull
        public static final String ANALYTICS_TIME_FORMAT = "hh:mma";

        @NotNull
        public static final String BACK_PRESSED = "Back";

        @NotNull
        public static final String BAR = "|";

        @NotNull
        public static final String CATEGORY_BASE = "BuildMyDay";

        @NotNull
        public static final String CATEGORY_EXPERIENCE = "Experience";

        @NotNull
        public static final String CATEGORY_GEXP = "gexp";

        @NotNull
        public static final String CATEGORY_MY_DAY = "MyDay";

        @NotNull
        public static final String CATEGORY_VQ = "VQ";

        @NotNull
        public static final String CHECK_IN_STATUS = "checkInStatus";

        @NotNull
        public static final String CLICK_CONTENT_STORYBOOK = "com.disney.itinerary.photopassstories";

        @NotNull
        public static final String CLICK_ORIGIN_ADDITIONAL_CTA = "AdditionalCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_ALERT_CTA = "AlertCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_ALERT_PRIMARY_CTA = "AlertPrimaryCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_ALERT_SECONDARY_CTA = "AlertSecondaryCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_CONTENT = "Content:";

        @NotNull
        public static final String CLICK_ORIGIN_ELLIPSIS_CTA = "EllipsisCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_PRIMARY_CTA = "PrimaryCTA:";

        @NotNull
        public static final String CLICK_ORIGIN_SECONDARDY_CTA = "SecondaryCTA:";

        @NotNull
        public static final String CLOSE = "Close";
        public static final char COMMA_CHARACTER = ',';

        @NotNull
        public static final String CREATE_PARTY_ADD_GUEST = "SelectParty_AddGuest";

        @NotNull
        public static final String CREATE_PARTY_CONTINUE = "SelectParty_Continue";

        @NotNull
        public static final String CREATE_PARTY_DESELECT_ALL = "SelectParty_DeselectAll";

        @NotNull
        public static final String CREATE_PARTY_LINKTICKET_OR_PASS = "SelectParty_LinkTicketorPass";

        @NotNull
        public static final String CREATE_PARTY_NAME = "tools/experience/buildmyday/selectparty";

        @NotNull
        public static final String CREATE_PARTY_REMOVE_GUEST = "SelectParty_RemoveGuest";

        @NotNull
        public static final String CREATE_PARTY_SELECTPARTY_CHAT = "SelectParty_Chat";

        @NotNull
        public static final String CREATE_PARTY_SELECT_ALL = "SelectParty_SelectAll";

        @NotNull
        public static final String DATEPARK_SLIDER_TOGGLE_OFF = "DatePark_Slider_Toggle_Off";

        @NotNull
        public static final String DATEPARK_SLIDER_TOGGLE_ON = "DatePark_Slider_Toggle_On";

        @NotNull
        public static final String DATE_CHANGE_SELECT = "DateChange_Select";

        @NotNull
        public static final String DINE_DAYS_REMAINING = "dineDaysRemaining";

        @NotNull
        public static final String DISCOVERY_SOURCE_ONBOARDING = "Onboarding";

        @NotNull
        public static final String DISNEY_GENIE_PLUS_LABEL = "Disney GeniePlus";

        @NotNull
        public static final String DISNEY_GENIE_PLUS_SOLD_OUT_CONFLICT_LABEL = "SoldOut";

        @NotNull
        public static final String EA = "EA";

        @NotNull
        public static final String EEC_DAYS_REMAINING = "eecDaysRemaining";

        @NotNull
        public static final String ELLIPSIS = "Ellipsis";

        @NotNull
        public static final String EMPTY_STRING = "";

        @NotNull
        public static final String ENTITY_TYPE_SUFFIX = "entityType=";

        @NotNull
        public static final String EVAR_101 = "eVar101=";

        @NotNull
        public static final String EVENTS_PLACEHOLDER = "[events]";

        @NotNull
        public static final String EVENT_140 = "event140";

        @NotNull
        public static final String EVENT_209 = "event209";

        @NotNull
        public static final String EVENT_227 = "event227";

        @NotNull
        public static final String EVENT_276 = "event276";

        @NotNull
        public static final String Event140Event276 = "event140,event276";

        @NotNull
        public static final String Event209Event140 = "event209,event140";

        @NotNull
        public static final String Event227_1 = "event227=1";

        @NotNull
        public static final String FAVORITE_EXP_BACK = "FavoriteExp_Back";

        @NotNull
        public static final String FAVORITE_EXP_CATEGORY_SELECT = "SelectExperiences_CategorySelect[CAT]";

        @NotNull
        public static final String FAVORITE_EXP_CATEGORY_VISIBLE = "SelectExperiences_CategoryVisible[CAT]";

        @NotNull
        public static final String FAVORITE_EXP_CONTINUE = "SelectExperiences_Continue";

        @NotNull
        public static final String FAVORITE_EXP_PAGE_NAME = "tools/buildmyday/book/favoriteexp";

        @NotNull
        public static final String FAVORITE_EXP_SELECT = "SelectExperiences_[CAT][ACT]";

        @NotNull
        public static final String FAVORITE_EXP_SELECT_ADD = "Add";

        @NotNull
        public static final String FAVORITE_EXP_SELECT_REMOVE = "Remove";

        @NotNull
        public static final String FAVORITE_EXP_SKIP = "SelectExperiences_Skip";

        @NotNull
        public static final String FLEX_EA_SELECT_CONTINUE = "SelectGeniePlusReserve_Continue";

        @NotNull
        public static final String FLEX_EA_SELECT_NOT_NOW = "SelectGeniePlusReserve_NotNow";

        @NotNull
        public static final String FLEX_EA_SELECT_PURCHASE = "SelectGeniePlusReserve_Select";

        @NotNull
        public static final String FLOW_GENIE_HOMESCREEN = "Homepage";

        @NotNull
        public static final String FLOW_GENIE_ITINERARY = "Genie_Itinerary";

        @NotNull
        public static final String FLOW_GENIE_ONBOARDING = "Genie_Onboarding";

        @NotNull
        public static final String FLOW_GENIE_PLUS_PURCHASE = "Genie_Plus_Purchase";

        @NotNull
        public static final String GENIE_PLUS_ELIGIBLE_ATTRACTIONS_NAME = "tools/experience/buildmyday/geniepluspurchase/eligibleattractions";

        @NotNull
        public static final String GENIE_PLUS_LABEL = "GeniePlus";

        @NotNull
        public static final String GENIE_PLUS_NAME = "tools/experience/buildmyday/selectgeniepluspurchase";

        @NotNull
        public static final String GENIE_PLUS_PRODUCT_STRING_FOOTER_KEY = "gplus;";

        @NotNull
        public static final String GENIE_PLUS_PURCHASE = "SelectGeniePlusPurchase_Purchase";

        @NotNull
        public static final String GENIE_PLUS_PURCHASE_CALL = "SelectGeniePlusPurchase_Call";

        @NotNull
        public static final String GENIE_PLUS_SEE_ELIGIBLE_EXPERIENCES = "SelectGeniePlus_SeeEligibleExp";

        @NotNull
        public static final String GENIE_PLUS_SELECT_ELIGIBLE_ATTRACTIONS = "EligibleAttractions_Details";

        @NotNull
        public static final String GENIE_PLUS_SKIP = "SelectGeniePlusPurchase_Skip";

        @NotNull
        public static final String GENIE_PLUS_S_LIST_1_FOOTER_KEY = ":LL:";

        @NotNull
        public static final String GENIE_PLUS_TERMS_AND_CONDITIONS = "SelectGeniePlusPurchase_TermsandConditions";

        @NotNull
        public static final String GENIE_PLUS_TERMS_AND_CONDITIONS_NAME = "tools/experience/buildmyday/geniepluspurchase/termsandconditions";

        @NotNull
        public static final String GET_EA_SELECT_CONTINUE = "SelectEA_Continue";

        @NotNull
        public static final String GET_EA_SELECT_NOT_NOW = "SelectEA_NotNow";

        @NotNull
        public static final String GET_EA_SELECT_PURCHASE = "SelectEA_Purchase";

        @NotNull
        public static final String GEXP_STATUS_NOT_ONBOARDED = "GEXP:NotOnboarded|";

        @NotNull
        public static final String GEXP_STATUS_ONBOARDED = "GEXP:Onboarded|";

        @NotNull
        public static final String GUEST_ADM_INELIGIBLE_LABEL = "ADMIneligible:";

        @NotNull
        public static final String GUEST_ELIGIBLE_LABEL = "Eligible:";

        @NotNull
        public static final String GUEST_ENTITLEMENTS_ADMISSION_LABEL = "ADM";

        @NotNull
        public static final String GUEST_ENTITLEMENTS_GENIE_PLUS_LABEL = "GP";

        @NotNull
        public static final String GUEST_ENTITLEMENTS_PARKHOPPER_LABEL = "PH";

        @NotNull
        public static final String GUEST_ENTITLEMENTS_PARK_PASS = "DPP";

        @NotNull
        public static final String GUEST_ENTITLEMENTS_PARK_PASS_LABEL = "Park";

        @NotNull
        public static final String GUEST_INELIGIBLE_LABEL = "Ineligible:";

        @NotNull
        public static final String GUEST_PARK_INELIGIBLE_LABEL = "ParkIneligible:";

        @NotNull
        public static final String HEIGHT_CONSIDERATION_SELECTED = "heightConsiderationsSelected";

        @NotNull
        public static final String ISECLD_CATG_NEW_KEY = "[catg_new]";

        @NotNull
        public static final String ISECLD_CATG_OLD_KEY = "[catg_old]";

        @NotNull
        public static final String ISECLD_NAME_NEW_KEY = "[name_new]";

        @NotNull
        public static final String ISECLD_NAME_OLD_KEY = "[name_old]";

        @NotNull
        public static final String ISECLD_OSID_NEW_KEY = "[OSID_new]";

        @NotNull
        public static final String ISECLD_OSID_OLD_KEY = "[OSID_old]";

        @NotNull
        public static final String ITINERARY = "Itinerary";

        @NotNull
        public static final String ITINERARY_CARD_CLICK = "ItineraryCardClick";

        @NotNull
        public static final String ITINERARY_CHANGE_DATE = "ChangeDate";

        @NotNull
        public static final String ITINERARY_CHANGE_PARKS_SELECT = "ParkHopper_SelectNextParkExp";

        @NotNull
        public static final String ITINERARY_CHAT = "MyDay:Chat";

        @NotNull
        public static final String ITINERARY_DAY_OF_LOADING = "tools/experience/myday/dayofarrival/list";

        @NotNull
        public static final String ITINERARY_EDIT_PREFERENCES = "EditPreferences";

        @NotNull
        public static final String ITINERARY_FUTURE_PLANS_SELECT = "MyPlans";

        @NotNull
        public static final String ITINERARY_LINK_ENTITLEMENTS = "LinkEntitlements";

        @NotNull
        public static final String ITINERARY_LOAD_ERROR = "LoadError_UserAlert";

        @NotNull
        public static final String ITINERARY_LOCATION_CHANGE_GET_DIRECTIONS = "LocationChange_GetDirections";

        @NotNull
        public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE = "CompletedActivity";

        @NotNull
        public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE_CANCEL = "CompletedActivityNoKeep";

        @NotNull
        public static final String ITINERARY_MARK_RECOMMENDATION_COMPLETE_CONFIRM = "CompletedActivityYesRemove";

        @NotNull
        public static final String ITINERARY_MODIFICATION_LOADING_NAME = "tools/experience/myday/modification/loading";

        @NotNull
        public static final String ITINERARY_MY_DAY_VIEW = "MyDayView";

        @NotNull
        public static final String ITINERARY_NAME = "tools/myday/list";

        @NotNull
        public static final String ITINERARY_PRE_ARRIVAL_LOADING = "tools/experience/myday/prearrival/list";

        @NotNull
        public static final String ITINERARY_PULL_TO_REFRESH = "PullToRefresh";

        @NotNull
        public static final String ITINERARY_REMOVE_ITEM_FAILURE_NAME = "tools/experience/myday/removeexperience/error";

        @NotNull
        public static final String ITINERARY_SELECT_DATE = "tools/experience/myday/selectdate";

        @NotNull
        public static final String ITINERARY_SUBMENU_GET_DIRECTIONS = "GetDirections";

        @NotNull
        public static final String ITINERARY_SUBMENU_KEEP_ITINERARY = "KeepItinerary";

        @NotNull
        public static final String ITINERARY_SUBMENU_MODIFICATION_CTA = "[park]_experience_myday_[pass_type]_modification_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_MODIFY_DLR = "dlr_experience_myday_multipass_modification_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_MODIFY_PLAN = "ModifyPlan";

        @NotNull
        public static final String ITINERARY_SUBMENU_MODIFY_WDW = "wdw_experience_myday_multipass_modification_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_NOTE_GET_DETAILS = "Note_GetDetails";

        @NotNull
        public static final String ITINERARY_SUBMENU_PARK_KEY = "park";

        @NotNull
        public static final String ITINERARY_SUBMENU_PARTY_SECTION_CTA_DLR = "dlr_experience_myday_multipass_book_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_PARTY_SECTION_CTA_WDW = "wdw_experience_myday_multipass_book_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_PASS_TYPE_KEY = "pass_type";

        @NotNull
        public static final String ITINERARY_SUBMENU_PHOTOPASS_LENSES_CTA = "[park]_experience_myday_[pass_type]_photopasslenses_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_PHOTOPASS_PHOTO_CTA = "[park]_experience_myday_[pass_type]_photopassphoto_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_REDEEM = "AccessRedemptionBarcode";

        @NotNull
        public static final String ITINERARY_SUBMENU_REMOVE_FROM_ITINERARY = "RemovefromItinerary";

        @NotNull
        public static final String ITINERARY_SUBMENU_REMOVE_ITEM = "RemoveItem";

        @NotNull
        public static final String ITINERARY_SUBMENU_SHOW_PARTY_CTA = "[park]_experience_myday_[pass_type]_showparty_click";

        @NotNull
        public static final String ITINERARY_SUBMENU_SWAP_EXPERIENCES = "SwapExperiences";

        @NotNull
        public static final String ITINERARY_SUBMENU_VIEW_DETAILS = "ViewDetails";

        @NotNull
        public static final String ITINERARY_SUBMENU_VIEW_PARTY = "ViewParty";

        @NotNull
        public static final String ITINERARY_SUBMENU_VIEW_PARTY_NAME = "tools/experience/myday/partyview";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_ERROR = "ChangeExpError_UserAlert";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL = "ChangeExp_Fail";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_GO_BACK = "ChangeExp_FailGoBack";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_FAIL_TRY_AGAIN = "ChangeExp_FailTryAgain";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_LINK_DETAIL = "Existing_[OSID_old]_[name_old]_[catg_old]:Select_[OSID_new]_[name_new]_[catg_new]";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SELECT = "ChangeExp_SelectExperience";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SUCCESS = "ChangeExp_Success";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCES_CHANGEEXP_SWIPE = "ChangeExp_Swipe";

        @NotNull
        public static final String ITINERARY_SWAP_EXPERIENCE_NAME = "tools/experience/myday/changeexperience";

        @NotNull
        public static final String ITINERARY_TIP_BOARD = "TipBoard";

        @NotNull
        public static final String ITINERARY_USER_ALERT = "Itinerary_UserAlert";

        @NotNull
        public static final String ITINERARY_VIEW_MAP = "ViewMap";

        @NotNull
        public static final String JAM_CONTINUE = "NSFAllSet_Continue";

        @NotNull
        public static final String JAM_PAGE_NAME = "tools/experience/buildmyday/notsofast";

        @NotNull
        public static final String JAM_REMOVE_GUEST = "RemoveGuest";

        @NotNull
        public static final String JOIN_VIRTUAL_QUEUE_NAME = "tools/experience/buildmyday/selectvirtualqueue";

        @NotNull
        public static final String JOIN_VQ_SELECT_NOT_NOW = "SelectQueue_NotNow";

        @NotNull
        public static final String JOIN_VQ_SELECT_QUEUE = "SelectQueue_Start";

        @NotNull
        public static final String KEY_ABTEST = "abtest";

        @NotNull
        public static final String KEY_ALERT_MESSAGE = "alert.message";

        @NotNull
        public static final String KEY_ALERT_TITLE = "alert.title";

        @NotNull
        public static final String KEY_ASSET_ID = "assetid";

        @NotNull
        public static final String KEY_BOOKING_DATE = "booking.date";

        @NotNull
        public static final String KEY_BOOKING_WINDOW = "booking.window";

        @NotNull
        public static final String KEY_CART_ADD = "cart.add";

        @NotNull
        public static final String KEY_CART_OPEN = "cart.open";

        @NotNull
        public static final String KEY_CART_REMOVE = "cart.remove";

        @NotNull
        public static final String KEY_CHECK_IN_STATUS = "checkin.status";

        @NotNull
        public static final String KEY_CONFIRMATION = "confirmation";

        @NotNull
        public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

        @NotNull
        public static final String KEY_CONTENT_ID = "contentid";

        @NotNull
        public static final String KEY_CURRENT_HOUR = "current.hour";

        @NotNull
        public static final String KEY_DAYS_REMAINING = "days.remaining";

        @NotNull
        public static final String KEY_DISCOVERY_SOURCE = "discovery.source";

        @NotNull
        public static final String KEY_ENTITLEMENTS = "entitlements";

        @NotNull
        public static final String KEY_ENTITY_SUBTYPE = "entitysubtype";

        @NotNull
        public static final String KEY_EVENTS = "&&events";

        @NotNull
        public static final String KEY_FAMILY_SIZE = "friendsfamily.size";

        @NotNull
        public static final String KEY_FASTPASS_PARK = "fastpass.park";

        @NotNull
        public static final String KEY_FASTPASS_PARTY_SIZE = "fastpass.partysize";

        @NotNull
        public static final String KEY_FASTPASS_TIME = "fastpass.time";

        @NotNull
        public static final String KEY_FASTPASS_WINDOW = "fastpass.window";

        @NotNull
        public static final String KEY_FILTER_EXPERIENCE = "filter.experience";

        @NotNull
        public static final String KEY_FLOW_NAME = "flow.name";

        @NotNull
        public static final String KEY_GENIEDATES_AVAILABLE = "geniedates.available";

        @NotNull
        public static final String KEY_GENIEONBOARD_COMPLETE = "genieonboard.complete";

        @NotNull
        public static final String KEY_IMAGEORDER = "imageorder";

        @NotNull
        public static final String KEY_INTEREST_LIST = "interest.list";

        @NotNull
        public static final String KEY_ITINERARY_ID = "itinerary.id";

        @NotNull
        public static final String KEY_LIGHTNING_LANE_BANNER = "LightningLaneBannerDisplay";

        @NotNull
        public static final String KEY_LINK_CATEGORY = "link.category";

        @NotNull
        public static final String KEY_LINK_DETAIL = "link.detail";

        @NotNull
        public static final String KEY_LINK_TYPE = "link.type";

        @NotNull
        public static final String KEY_LOCATION = "location";

        @NotNull
        public static final String KEY_MODULE_CONTEXT = "module.context";

        @NotNull
        public static final String KEY_MOD_START = "mod.start";

        @NotNull
        public static final String KEY_MOD_SUCCESS = "mod.success";

        @NotNull
        public static final String KEY_MOD_TYPE = "mod.type";

        @NotNull
        public static final String KEY_MUST_DO_LIST = "mustdo.list";

        @NotNull
        public static final String KEY_ONESOURCE_ID = "onesourceid";

        @NotNull
        public static final String KEY_PAGE_DETAIL_NAME = "page.detailname";

        @NotNull
        public static final String KEY_PARK = "park";

        @NotNull
        public static final String KEY_PARKHOPPER = "parkhopper";

        @NotNull
        public static final String KEY_PARTY_ELIGIBILITY = "party.eligibility";

        @NotNull
        public static final String KEY_PARTY_MAKEUP = "party.makeup";

        @NotNull
        public static final String KEY_PARTY_SIZE = "party.size";

        @NotNull
        public static final String KEY_PREFERENCES_LIST = "preferences.list";

        @NotNull
        public static final String KEY_PREMIER_PASS_BANNER = "PremierPassBannerDisplay";

        @NotNull
        public static final String KEY_PRODUCTS = "&&products";

        @NotNull
        public static final String KEY_PRODUCT_PRICE = "product.price";

        @NotNull
        public static final String KEY_REQUEST_FULFILLMENT = "request.fulfillment";

        @NotNull
        public static final String KEY_SEARCH_DATE = "search.date";

        @NotNull
        public static final String KEY_SEARCH_PARTYSIZE = "search.partysize";

        @NotNull
        public static final String KEY_SEARCH_RESULTS = "search.results";

        @NotNull
        public static final String KEY_SEARCH_TIME = "search.time";

        @NotNull
        public static final String KEY_SEARCH_WINDOW = "search.window";

        @NotNull
        public static final String KEY_SEARCH_WINDOWDAYS = "search.windowdays";

        @NotNull
        public static final String KEY_SLIDER_HOURS = "slider.hours";

        @NotNull
        public static final String KEY_SLIDER_TIME = "slider.time";

        @NotNull
        public static final String KEY_STATUS = "status";

        @NotNull
        public static final String KEY_STORE = "store";

        @NotNull
        public static final String KEY_S_LIST = "s.list1";

        @NotNull
        public static final String KEY_TICKET_TYPE = "ticket.type";

        @NotNull
        public static final String KEY_TOTAL_PARTY_SIZE = "total.partysize";

        @NotNull
        public static final String KEY_USER_ALERT = "user.alert";

        @NotNull
        public static final String KEY_VIEW_TYPE = "view.type";

        @NotNull
        public static final String KEY_VQ_ELIGIBILITY = "vq.eligibility";

        @NotNull
        public static final String LINK_CATEGORY_DASHBOARD = "Dashboard";

        @NotNull
        public static final String LINK_ENTITLEMENTS = "LinkEntitlements";

        @NotNull
        public static final String LL_PRODUCT_STRING_FOOTER_KEY = "EA;";

        @NotNull
        public static final String LL_S_LIST_1_FOOTER_KEY = ":EA:";

        @NotNull
        public static final String LOADERROR_BUYTICKETS = "LoadError_BuyTickets";

        @NotNull
        public static final String LOADERROR_CLOSE = "LoadError_Close";

        @NotNull
        public static final String LOADERROR_LINKTICKET = "LoadError_LinkTicket";

        @NotNull
        public static final String LOADERROR_MAKERESERVATION = "LoadError_MakeReservation";

        @NotNull
        public static final String LOADERROR_TRYAGAIN = "LoadError_TryAgain";

        @NotNull
        public static final String LOADERROR_USERALERT = "LoadError_UserAlert";

        @NotNull
        public static final String LOADING_EAEXPERIENCES_NAME = "tools/experience/buildmyday/loadingexpaccess";

        @NotNull
        public static final String LOADING_ELIGIBILITY_CLOSE = "LoadingEligibility_Close";

        @NotNull
        public static final String LOADING_ELIGIBILITY_NAME = "tools/buildmyday/loadingeligibility";

        @NotNull
        public static final String LOADING_ELIGIBLITY_PAGE_NAME = "tools/buildmyday/book/loadingeligibility";

        @NotNull
        public static final String LOADING_EXPERIENCES_NAME = "tools/experience/buildmyday/loadingexperiences";

        @NotNull
        public static final String LOADING_GENIE_PLUS_NAME = "tools/experience/buildmyday/loadinggenieplus";

        @NotNull
        public static final String LOADING_GUESTS_NAME = "tools/experience/buildmyday/loadingguests";

        @NotNull
        public static final String LOADING_INTERESTS_NAME = "tools/experience/buildmyday/loadinginterests";

        @NotNull
        public static final String LOADING_JOIN_VQ_NAME = "tools/experience/buildmyday/loadingvq";

        @NotNull
        public static final String LOADING_PARK_NAME = "tools/experience/buildmyday/loadingpark";

        @NotNull
        public static final String LOADING_PREFERENCES_NAME = "tools/experience/buildmyday/loadingintpref";

        @NotNull
        public static final String LOCATION = "Location";

        @NotNull
        public static final String MODULE_CONTEXT_PHOTOPASS_STORIES = "Disney Photopass Stories";

        @NotNull
        public static final String MODULE_CONTEXT_RECOMMENDATION = "recommendation";

        @NotNull
        public static final String MULTIPLE = "multiple";

        @NotNull
        public static final String MUST_DOS_NAME = "tools/experience/buildmyday/selectexperiences";

        @NotNull
        public static final String MY_PLANS = "My Plans";

        @NotNull
        public static final String NO = "N";

        @NotNull
        public static final String NOT_DISPLAYED = "ND";

        @NotNull
        public static final String NOT_SO_FAST_BACK = "[NSF]_NotSoFast_Back";

        @NotNull
        public static final String NOT_SO_FAST_CLOSE = "[NSF]_NotSoFast_Close";

        @NotNull
        public static final String NOT_SO_FAST_CONTINUE = "[NSF]_NotSoFast_Continue";

        @NotNull
        public static final String NOT_SO_FAST_PAGE_NAME = "tools/buildmyday/book/tools/genie/book/[NSF]/nsf";

        @NotNull
        public static final String NO_AVAILABLE_EAEXPERIENCES_NAME = "tools/experience/buildmyday/loadingnoavailexpaccess";

        @NotNull
        public static final String NO_AVAILABLE_VQ_NAME = "tools/experience/buildmyday/loadingnoavailvq";

        @NotNull
        public static final String NO_DATA = "ND";

        @NotNull
        public static final String OLCI = "OLCI";

        @NotNull
        public static final String ONBOARDING_DATEPARK_CHANGEPARK = "DatePark_ChangePark";

        @NotNull
        public static final String ONBOARDING_DATEPARK_CHANGEPARKSELECTION = "DatePark_ChangeParkSelection";

        @NotNull
        public static final String ONBOARDING_DATEPARK_CONTINUE = "DatePark_Continue";

        @NotNull
        public static final String ONBOARDING_DATEPARK_PARKSELECTION = "DatePark_ParkSelection";

        @NotNull
        public static final String ONBOARDING_DATEPARK_SELECTPARK = "DatePark_SelectPark";

        @NotNull
        public static final String ONBOARDING_DFM = "tools/experience/buildmyday/dfm";

        @NotNull
        public static final String ONBOARDING_FINAL_LOADING_NAME = "tools/experience/buildmyday/loadingitinerary/onboardcomplete";

        @NotNull
        public static final String ONBOARDING_SELECT_DATE_PARK_NAME = "tools/experience/buildmyday/selectdatepark";

        @NotNull
        public static final String ONBOARD_NOPARKRESERVATION = "tools/experience/buildmyday/NoParkReservation";

        @NotNull
        public static final String ONBOARD_NOTICKETS = "tools/experience/buildmyday/Notickets";

        @NotNull
        public static final String ONBOARD_SELECT_DATEPARK_ERROR = "tools/experience/buildmyday/selectdatepark/error";

        @NotNull
        public static final String PAGE_NAME_BASE = "tools/buildmyday/book/";

        @NotNull
        public static final String PARKHOPPING_PEAK_CHANGEPARK = "ParkHoppingPeek_ChangePark";

        @NotNull
        public static final String PARKHOPPING_SELECTPARK = "ParkHopping_SelectPark";

        @NotNull
        public static final String PARK_ALL_DAY = "ParkHopping_Select_AllDay";

        @NotNull
        public static final String PARK_CHANGE_PARK = "ParkHopping_ChangePark";

        @NotNull
        public static final String PARK_CONTINUE = "ParkHopping_Continue";

        @NotNull
        public static final String PARK_HOP_ELIGIBLE = "Eligible";

        @NotNull
        public static final String PARK_HOP_ELIGIBLE_LABEL = "ParkHopEligible";

        @NotNull
        public static final String PARK_HOP_INELIGIBLE = "Ineligible";

        @NotNull
        public static final String PARK_HOP_LABEL = "ParkHop";

        @NotNull
        public static final String PARK_PARKHOPPING_TOGGLE_OFF = "ParkHopping_Toggle_Off";

        @NotNull
        public static final String PARK_PARKHOPPING_TOGGLE_ON = "ParkHopping_Toggle_On";

        @NotNull
        public static final String PARK_SPECIFIC_TIME = "ParkHopping_Select_SpecificTime";

        @NotNull
        public static final String POST_PURCHASE_PASS_BANNER_CONTENTID = "com.disney.dashboard.module.lightninglaneoffer";

        @NotNull
        public static final String POST_PURCHASE_PASS_BANNER_LINK_CATEGORY = "Dashboard";

        @NotNull
        public static final String POST_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME = "Lightning Lane Purchase";

        @NotNull
        public static final String POST_PURCHASE_PASS_BANNER_PRIMARY_CTA = "PrimaryCTA";

        @NotNull
        public static final String POST_PURCHASE_PASS_BANNER_SECONDARY_CTA = "SecondaryCTA";

        @NotNull
        public static final String PREFERENCES_LOADED_NAME = "tools/experience/buildmyday/selectpreferences";

        @NotNull
        public static final String PREFERENCES_SELECT = "SelectPreferences";

        @NotNull
        public static final String PREFERENCES_SELECT_ACCESSIBILITY = "Preferences_SelectAccessibility";

        @NotNull
        public static final String PREFERENCES_SELECT_HEIGHT = "Preferences_SelectHeight";

        @NotNull
        public static final String PREMIER_BANNER_ONE_SOURCE_ID = "RA|LL_PPA";

        @NotNull
        public static final String PREMIER_BANNER_SECTION = "Booked";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_CONTENTID = "com.disney.dashboard.module.lightninglaneoffer";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_LINK_TYPE_KEY = "link.type";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME = "Lightning Lane Purchase";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_PAGE_DETAIL_NAME_KEY = "page.detailname";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_PRIMARY_CTA = "PrimaryCTA";

        @NotNull
        public static final String PRE_PURCHASE_PASS_BANNER_SECONDARY_CTA = "SecondaryCTA";

        @NotNull
        public static final String PRIMARY_LABEL = "Primary";

        @NotNull
        public static final String PRODUCT_STRING_ENTITLEMENT_PURCHASE = "entitlementpurchase";

        @NotNull
        public static final String PRODUCT_STRING_G_EXP = "gexp";

        @NotNull
        public static final String PRODUCT_STRING_G_PLUS = "gplus";

        @NotNull
        public static final String PRODUCT_STRING_VQ = "VQ";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_AUDIO_TOUR = "Audio Tour";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_DPP = "Park Pass";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_LL_EA_NSFP_EEXP = "Experience";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_PR = "Park Reservation";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_RES = "Resort Stay";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_TSR_MO = "Dining";

        @NotNull
        public static final String PRODUCT_TYPE_SLIST_VQ = "VQ";

        @NotNull
        public static final String RA_GENIE_STATUS_NOT_ONBOARDED = "NotOnboarded";

        @NotNull
        public static final String RA_GENIE_STATUS_ONBOARDED = "Onboarded";

        @NotNull
        public static final String RA_GEXP_STATUS = "GEXP:";

        @NotNull
        public static final String RA_GEXP_TYPE = "GEXP";

        @NotNull
        public static final String RA_LL_TYPE = "LL";

        @NotNull
        public static final String RA_ONBOARDING_TYPE = "ONBOARDING";

        @NotNull
        public static final String RA_SLIST_TYPE = "GEXP";
        public static final int RA_SUB_ORDER = 1;

        @NotNull
        public static final String RA_VQ_STATUS = "VQ:";

        @NotNull
        public static final String RA_VQ_TYPE = "VQ";

        @NotNull
        public static final String SELECT_EA_NAME = "tools/experience/buildmyday/selectexpaccess";

        @NotNull
        public static final String SELECT_FLEX_EA_NAME = "tools/experience/buildmyday/selectgenieplusreserve";

        @NotNull
        public static final String SELECT_INTERESTS_CATEGORY_SELECT = "SelectInterests_CategorySelect_[CAT]";

        @NotNull
        public static final String SELECT_INTERESTS_CONTINUE = "SelectInterests_Continue";

        @NotNull
        public static final String SELECT_INTERESTS_NAME = "tools/experience/buildmyday/selectinterests";

        @NotNull
        public static final String SELECT_INTERESTS_SKIP = "SelectInterests_Skip";

        @NotNull
        public static final String SELECT_PARK_NAME = "tools/experience/buildmyday/parkhopping";

        @NotNull
        public static final String SELECT_PARK_PEEK = "tools/buildmyday/parkhopping/selectparkpeek";

        @NotNull
        public static final String SHOW_ACCESSIBILITY_SELECTED = "showAccessibilitySelected";

        @NotNull
        public static final String SLIDER_TOGGLE_OFF = "SliderToggle:Off";

        @NotNull
        public static final String SLIDER_TOGGLE_ON = "SliderToggle:On";

        @NotNull
        public static final String STORE_EXPERIENCE = "Experience";

        @NotNull
        public static final String VQ_HEADER_ALMOST_TIME_ONBOARDING = "Almost time";

        @NotNull
        public static final String VQ_HEADER_GO_TIME_ONBOARDING = "Go time";

        @NotNull
        public static final String VQ_HEADER_NO_AVAIL_VQ_ONBOARDING = "go time no available VQs";

        @NotNull
        public static final String VQ_HEADER_NO_STANDBY_NO_VQ_ONBOARDING = "No Vqs No Standby";

        @NotNull
        public static final String WELCOME_BUILD_ITIN = "GetStarted";

        @NotNull
        public static final String WELCOME_PAGE_NAME = "tools/experience/buildmyday/welcome";

        @NotNull
        public static final String WELCOME_SKIP_TO_TIPS = "SkipToTipBoard";

        @NotNull
        public static final String YES = "Y";

        @NotNull
        public static final String ZERO_PRICE_FORMAT = "0.00";

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsGeniePlusStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NA", "NO", "YES", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GuestEntitlementsGeniePlusStatus {
        NA("NA"),
        NO("No"),
        YES("Yes");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestEntitlementsGeniePlusStatus(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestEntitlementsGeniePlusStatus> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsGeniePlusType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXPERIENCE_ACCESS", "AUDIO_TOURS", "AUGMENTED_REALITY", "PHOTO_PASS", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GuestEntitlementsGeniePlusType {
        EXPERIENCE_ACCESS("LL"),
        AUDIO_TOURS("AT"),
        AUGMENTED_REALITY("AR"),
        PHOTO_PASS("PP");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestEntitlementsGeniePlusType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestEntitlementsGeniePlusType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsGuestAdmissionType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "DAY_GUEST", "RESORT_GUEST", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GuestEntitlementsGuestAdmissionType {
        NONE(RecommenderConstants.NONE),
        DAY_GUEST("Day"),
        RESORT_GUEST("Resort");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestEntitlementsGuestAdmissionType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestEntitlementsGuestAdmissionType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkHopperStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NA", "NO", "YES", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GuestEntitlementsParkHopperStatus {
        NA("NA"),
        NO("No"),
        YES("Yes");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestEntitlementsParkHopperStatus(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestEntitlementsParkHopperStatus> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkPassType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "DISNEY_CALIFORNIA_ADVENTURE", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum GuestEntitlementsParkPassType {
        NONE("NoDPP"),
        MAGIC_KINGDOM("MK"),
        EPCOT("EP"),
        HOLLYWOOD_STUDIOS("DHS"),
        ANIMAL_KINGDOM("DAK"),
        DISNEYLAND("DL"),
        DISNEY_CALIFORNIA_ADVENTURE("DCA");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestEntitlementsParkPassType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestEntitlementsParkPassType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ITINERARY_CONFLICT", "ITINERARY_LOAD_FAILURE", "GENIE_DFM", "MUST_DO_ALERT", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UserAlertType {
        ITINERARY_CONFLICT("ITINERARY_CONFLICT"),
        ITINERARY_LOAD_FAILURE("ITINERARY_LOAD_FAILURE"),
        GENIE_DFM("GENIE_DFM"),
        MUST_DO_ALERT("MUST_DO_ALERT");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        UserAlertType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<UserAlertType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }
}
