package com.disney.wdpro.recommender.core;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConstants;", "", "<init>", "()V", "Companion", "EntityType", "PartyMixAgeGroup", "DeepLinkParameters", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderConstants {
    public static final int $stable = 0;
    public static final int ADD_GUEST_VIEW_TYPE = 10034;

    @NotNull
    public static final String ANIMAL_KINGDOM_PARK_ID = "80007823;entityType=theme-park";
    public static final int ANYONE_ELSE_VIEW_TYPE = 10033;
    public static final int BANNER_VIEW_TYPE = 10085;

    @NotNull
    public static final String BASE_ASSET_URL = "https://secure.cdn1.wdpromedia.com/dam/genie/global/images";

    @NotNull
    public static final String BRACKETS_DRAWABLE_FOLDER = "[drawableFolder]";

    @NotNull
    public static final String BRACKETS_GROUP = "[group]";

    @NotNull
    public static final String BRACKETS_GROUP_1 = "[group1]";

    @NotNull
    public static final String BRACKETS_GROUP_2 = "[group2]";

    @NotNull
    public static final String BRACKETS_MINUTES = "[minutes]";

    @NotNull
    public static final String BRACKETS_TIME = "[time]";

    @NotNull
    public static final String BRACKETS_TITLE = "[title]";

    @NotNull
    public static final String CALIFORNIA_ADVENTURE_PARK_ID = "336894;entityType=theme-park";

    @NotNull
    public static final String CATEGORY_FILTER_ID = "recommender";
    public static final int CATEGORY_HEADER_VIEW_TYPE = 1003;
    public static final int CATEGORY_TAB_MENU_VIEW_TYPE = 1005;
    public static final int CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE = 10001;
    public static final int CHANGE_PARK_FOOTER_VIEW_TYPE = 10080;
    public static final int CHAT_WITH_CAST_FOOTER_VIEW_TYPE = 10082;

    @NotNull
    public static final String CHOOSE_PARTY_SCREEN = "ChoosePartyScreen";

    @NotNull
    public static final String COLON = ":";

    @NotNull
    public static final String COMMA = ",";

    @NotNull
    public static final String CONFLICTS_PARAM = "conflicts";
    public static final int CONFLICT_ALL_SET_VIEW_TYPE = 10043;
    public static final int CONFLICT_GAP_FILL_VIEW_TYPE = 10047;
    public static final int CONFLICT_GUEST_VIEW_TYPE = 10042;
    public static final int CONFLICT_HARD_NOT_OPERATING_VIEW_TYPE = 10046;
    public static final int CONFLICT_HARD_OVERLAP_VIEW_TYPE = 10045;
    public static final int CONFLICT_INVALID_PARK_ADMISSION_VIEW_TYPE = 10040;
    public static final int CONFLICT_NO_PARK_PASS_VIEW_TYPE = 10041;
    public static final int CONFLICT_PROMPT_GUEST = 10048;
    public static final int CONFLICT_SOFT_OVERLAP_VIEW_TYPE = 10044;
    public static final int CONLFICT_GENERIC_VIEW_TYPE = 10100;

    @NotNull
    public static final String CREATE_PARTY_DOCUMENT = "create-party";
    public static final int CREATE_PARTY_HEADER_VIEW_TYPE = 10030;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DAILY = "DAILY";

    @NotNull
    public static final String DASHBOARD_DOCUMENT = "dashboard";

    @NotNull
    public static final String DASHBOARD_NEXT_PLANS_FUTURE_PLANS = "nextPlansNotOnboardedFuturePlans";

    @NotNull
    public static final String DASHBOARD_NEXT_PLANS_HAS_ONBOARDED = "nextPlansHasOnboarded";

    @NotNull
    public static final String DASHBOARD_NEXT_PLANS_NOT_LOGGED_IN = "nextPlansNotLoggedIn";

    @NotNull
    public static final String DASHBOARD_NEXT_PLANS_NOT_ONBOARDED = "nextPlansNotOnboarded";

    @NotNull
    public static final String DASHBOARD_POST_ONBOARDING = "postOnboarding";

    @NotNull
    public static final String DASHBOARD_PRE_ARRIVAL = "preArrival";

    @NotNull
    public static final String DASHBOARD_VQ_BACKUP = "vqBackup";

    @NotNull
    public static final String DASHBOARD_VQ_MULTIPLE_OPEN = "vqMultipleOpen";

    @NotNull
    public static final String DASHBOARD_VQ_MULTIPLE_UPCOMING = "vqMultipleUpcoming";

    @NotNull
    public static final String DASHBOARD_VQ_OPEN = "vqOpen";

    @NotNull
    public static final String DASHBOARD_VQ_STATUS_UPDATE = "vqStatusUpdate";

    @NotNull
    public static final String DASHBOARD_VQ_SUMMONED = "vqSummoned";

    @NotNull
    public static final String DASHBOARD_VQ_UPCOMING = "vqUpcoming";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String DATE_AND_PARK_DOCUMENT = "date-and-park";

    @NotNull
    public static final String DATE_FORMAT_PLACEHOLDER = "[date]";

    @NotNull
    public static final String DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    @NotNull
    public static final String DEFAULT_AFFILIATION_ID = "STD_GST";
    public static final long DEFAULT_CACHE_DURATION = 5;
    public static final int DEFAULT_FALLBACK_ITEM_LIMIT = 3;

    @NotNull
    public static final String DINE_CHECK_AVAILABILITY_DEEPLINK = "[site]://dining/reservation?id=[facilityId]&partySize=[partySize]&dateTime=[dateTime]&completionDeepLink=[completionDeepLink]";

    @NotNull
    public static final String DISNEYLAND_PARK_ID = "330339;entityType=theme-park";

    @NotNull
    public static final String DISPLAY_HOURS_EXTRA_MAGIC_HOURS = "extraMagicHours";

    @NotNull
    public static final String DISPLAY_HOURS_PARK_HOPPER_HOURS = "parkHopperHours";

    @NotNull
    public static final String DISPLAY_HOURS_PARK_HOURS = "parkHours";

    @NotNull
    public static final String DLR = "DLR";

    @NotNull
    public static final String DLR_SCHEME = "dlr";

    @NotNull
    public static final String DOLLAR_SYMBOL = "$";

    @NotNull
    public static final String DOUBLE_SLASH = "//";

    @NotNull
    public static final String DRAWABLE_HDPI = "drawable-hdpi";

    @NotNull
    public static final String DRAWABLE_MDPI = "drawable-mdpi";

    @NotNull
    public static final String DRAWABLE_XHDPI = "drawable-xhdpi";

    @NotNull
    public static final String DRAWABLE_XXHDPI = "drawable-xxhdpi";

    @NotNull
    public static final String DRAWABLE_XXXHDPI = "drawable-xxxhdpi";

    @NotNull
    public static final String EA_FLEX_DLR_FACET_ID = "19630488";

    @NotNull
    public static final String EA_FLEX_WDW_FACET_ID = "19630487";

    @NotNull
    public static final String EEC_TYPE_SUFFIX = ";type=ACTIVITY";
    public static final int EMPTY_LIST_VIEW_TYPE = 10036;

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String END_DATE = "endDate";

    @NotNull
    public static final String END_TIME = "endTime";

    @NotNull
    public static final String END_TIME_FORMAT_PLACEHOLDER = "[endTime]";

    @NotNull
    public static final String END_TIME_SERVER = "endTimeServer";

    @NotNull
    public static final String ENTRY_POINT = "entryPoint";

    @NotNull
    public static final String EPCOT_PARK_ID = "80007838;entityType=theme-park";

    @NotNull
    public static final String ERROR_CONFLICT_TYPE = "error_conflict_type";

    @NotNull
    public static final String ERROR_CTA_1_TEXT = "error_cta_1_text";

    @NotNull
    public static final String ERROR_CTA_2_TEXT = "error_cta_2_text";

    @NotNull
    public static final String ERROR_DESCRIPTION = "error_description";

    @NotNull
    public static final String ERROR_TITLE = "error_title";

    @NotNull
    public static final String ERROR_TYPE = "error_type";
    public static final int EXISTING_PLANS_HEADER_VIEW_TYPE = 1029;

    @NotNull
    public static final String EXISTING_PLANS_ITINERARY_ID = "existingPlansItineraryId";
    public static final int EXISTING_PLAN_ITINERARY_CARD_VIEW_TYPE = 1026;

    @NotNull
    public static final String EXPERIENCES_DOCUMENT = "experiences";
    public static final int EXPERIENCES_ITEM_VIEW_TYPE = 1013;
    public static final int EXPERIENCES_RECYCLER_VIEW_HEADER_VIEW_TYPE = 1014;

    @NotNull
    public static final String FLEX_EA_HAS_SEEN_INTRO_PARAM = "hasSeenIntro";

    @NotNull
    public static final String FLEX_EA_SHOW_CLOSE_ICON = "showCloseIcon";

    @NotNull
    public static final String FROM_OPEN = "FROM_OPEN";
    public static final int FUTURE_PLANS_FOOTER_VIEW_TYPE = 10081;

    @NotNull
    public static final String GENERIC_BACKGROUND_GRADIENT_END_COLOR = "#FFFFFF";

    @NotNull
    public static final String GENERIC_BACKGROUND_GRADIENT_START_COLOR = "#FFFFFF";

    @NotNull
    public static final String GENERIC_CTA_TEXT_COLOR = "#0079BC";

    @NotNull
    public static final String GENERIC_TEXT_COLOR = "#00233C";

    @NotNull
    public static final String GENIE_PLUS_DOCUMENT = "genie-plus";
    public static final int GENIE_PLUS_FEATURES_ITEM_VIEW_TYPE = 10110;

    @NotNull
    public static final String GENIE_PLUS_PURCHASE_DEEPLINK = "[site]://magicaccess/genie_plus?onboardedGuestIds=[onboardedGuestIds]&completionDeepLink=[completionDeepLink]&showCloseIcon=[showCloseIcon]&hasSeenIntro=[hasSeenIntro]";

    @NotNull
    public static final String GENIE_PLUS_PURCHASE_DEEPLINK_BASE = "[site]://magicaccess/genie_plus";

    @NotNull
    public static final String GENIE_PLUS_PURCHASE_ONBOARDING_COMPLETION_DEEPLINK = "[site]://merlin/onboarding?version=3&merlinStep=[merlinStep]&pop=true";

    @NotNull
    public static final String GENIE_PLUS_PURCHASE_ONBOARDING_COMPLETION_DEEPLINK_BASE = "[site]://merlin/onboarding";

    @NotNull
    public static final String GENIE_PLUS_REMINDER_REMOVALS = "geniePlusReminderCardRemovals";

    @NotNull
    public static final String GENIE_PLUS_TICKETS_DEEPLINK = "[site]://tickets";

    @NotNull
    public static final String GENIE_PLUS_TILE_BACKGROUND_GRADIENT_END_COLOR = "#3B008E";

    @NotNull
    public static final String GENIE_PLUS_TILE_BACKGROUND_GRADIENT_START_COLOR = "#D346FF";

    @NotNull
    public static final String GENIE_REMINDER_CARD = "GenieReminderCard";

    @NotNull
    public static final String GET_EXPEDITED_ACCESS_DOCUMENT = "expedited-access";
    public static final int GET_EXPEDITED_ACCESS_HEADER_VIEW_TYPE = 10070;
    public static final int GET_EXPEDITED_ACCESS_ITEM_VIEW_TYPE = 10071;
    public static final int GET_EXPEDITED_ACCESS_STANDBY_HEADER_VIEW_TYPE = 10072;
    public static final int GET_EXPEDITED_ACCESS_STANDBY_ITEM_VIEW_TYPE = 10073;

    @NotNull
    public static final String GET_FLEX_EXPEDITED_ACCESS_DOCUMENT = "flex-expedited-access";
    public static final int GET_FLEX_EXPEDITED_ACCESS_HEADER_VIEW_TYPE = 10074;
    public static final int GET_FLEX_EXPEDITED_ACCESS_ITEM_VIEW_TYPE = 10076;
    public static final int GET_FLEX_EXPEDITED_ACCESS_STANDBY_HEADER_VIEW_TYPE = 10075;
    public static final int GET_FLEX_EXPEDITED_ACCESS_STANDBY_ITEM_VIEW_TYPE = 10077;
    public static final int GET_GENIE_PLUS_ITEM_VIEW_TYPE = 10084;

    @NotNull
    public static final String GLL_TYPE = "flex";

    @NotNull
    public static final String GLOBALS_DOCUMENT = "global";

    @NotNull
    public static final String GUEST_IDS_PARAM = "guest_ids";

    @NotNull
    public static final String HASH_TAG = "#";

    @NotNull
    public static final String HEIGHT_FACET = "height";

    @NotNull
    public static final String HOLLYWOODD_STUDIOS_PARK_ID = "80007998;entityType=theme-park";

    @NotNull
    public static final String HTTP = "http";

    @NotNull
    public static final String HYPHEN = "-";

    @NotNull
    public static final String ID = "id";

    @NotNull
    public static final String ILL_TYPE = "individual";

    @NotNull
    public static final String INTERESTS_DOCUMENT = "interests";
    public static final int INTERESTS_ITEM_VIEW_TYPE = 10090;
    public static final int INTERESTS_RECYCLER_VIEW_HEADER_VIEW_TYPE = 10091;

    @NotNull
    public static final String INTERESTS_SCREEN = "InterestsScreen";

    @NotNull
    public static final String ITINERARY_DATE_DISPLAY_FORMAT = "MMM d, yyyy";

    @NotNull
    public static final String ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT = "MMM d";

    @NotNull
    public static final String ITINERARY_DATE_TIME_FORMAT = "yyyy-MM-dd h:mm aa";

    @NotNull
    public static final String ITINERARY_DAY_OF_WEEK_DISPLAY_FORMAT = "EEEE, MMMM d, yyyy";

    @NotNull
    public static final String ITINERARY_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT = "EEEE, MMMM dd";

    @NotNull
    public static final String ITINERARY_DAY_OF_WEEK_MONTH_YEAR_DATE_DISPLAY_FORMAT = "EEE, MMM d, yyyy";
    public static final int ITINERARY_DISCLAIMER_FOOTER_VIEW_TYPE = 1038;
    public static final int ITINERARY_DIVIDER_LINE_VIEW_TYPE = 1039;

    @NotNull
    public static final String ITINERARY_DOCUMENT = "itinerary";
    public static final int ITINERARY_ERROR_HEADER_VIEW_TYPE = 1035;
    public static final int ITINERARY_EXISTING_PLAN_HEADER_VIEW_TYPE = 1041;
    public static final int ITINERARY_GENIE_PLUS_REMINDER_VIEW_TYPE = 1042;
    public static final int ITINERARY_INDICATOR_HEADER_VIEW_TYPE = 1036;

    @NotNull
    public static final String ITINERARY_ITEM_ATTRACTION = "ATTRACTION";

    @NotNull
    public static final String ITINERARY_ITEM_ENTERTAINMENT = "ENTERTAINMENT";
    public static final int ITINERARY_MODIFY_COPY_VIEW_TYPE = 1033;
    public static final int ITINERARY_MUST_DOS_CONTAINER_VIEW_TYPE = 1037;
    public static final int ITINERARY_MUST_DOS_PARK_SEPARATOR_VIEW_TYPE = 1040;
    public static final int ITINERARY_PARK_CLOSE_VIEW_TYPE = 1031;
    public static final int ITINERARY_PARK_HEADER_VIEW_TYPE = 1030;

    @NotNull
    public static final String ITINERARY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT = "EEE, MMM d";
    public static final int ITINERARY_PLAN_HOURS_VIEW_TYPE = 1032;
    public static final int ITINERARY_RECOMMENDATIONS_CONTAINER_VIEW_TYPE = 1034;

    @NotNull
    public static final String ITINERARY_SCREEN = "ItineraryScreen";
    public static final int ITINERARY_SUMMARY_PARK_VIEW_TYPE = 1024;
    public static final int ITINERARY_SUMMARY_VIEW_TYPE = 1025;

    @NotNull
    public static final String ITINERARY_TODAY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT = "'Today', MMM d";

    @NotNull
    public static final String ITINERARY_TODAY_PART_DAY_OF_WEEK_MONTH_YEAR_DATE_DISPLAY_FORMAT = "'Today', MMM d, yyyy";

    @NotNull
    public static final String ITINERARY_VIRTUAL_QUEUE_CACHE_SUMMONED_FORMAT = "HH:mm";

    @NotNull
    public static final String I_DID_THIS_FACET_ID = "19635796";

    @NotNull
    public static final String JOIN_VIRTUAL_QUEUE_DOCUMENT = "join-virtual-queue";
    public static final int JOIN_VIRTUAL_QUEUE_HEADER_VIEW_TYPE = 10060;
    public static final int JOIN_VIRTUAL_QUEUE_ITEM_VIEW_TYPE = 10061;
    public static final int JOIN_VIRTUAL_QUEUE_STANDBY_HEADER_VIEW_TYPE = 10062;
    public static final int JOIN_VIRTUAL_QUEUE_STANDBY_ITEM_VIEW_TYPE = 10063;

    @NotNull
    public static final String JUST_A_MOMENT_DOCUMENT = "just-a-moment";

    @NotNull
    public static final String LAST_USER_ID = "recommenderLastUserId";

    @NotNull
    public static final String LINKED_GUESTS_IN_PARTY = "linked_guests_in_party";
    public static final int LINK_ENTITLEMENTS_FOOTER_VIEW_TYPE = 10083;
    public static final int LINK_TICKET_VIEW_TYPE = 10035;
    public static final int LOADING_VIEW_TYPE = 10000;

    @NotNull
    public static final String MAGIC_KINGDOM_PARK_ID = "80007944;entityType=theme-park";
    public static final int MARGIN_SMALL = 8;
    public static final int MARGIN_ZERO = 0;
    public static final int MA_DETAIL_REFRESH_RESULT_CODE = 1003;
    public static final int MA_DETAIL_REQUEST_CODE = 1002;
    public static final int MENU_ITEM_VIEW_TYPE = 1004;
    public static final int MILLISECONDS_PER_HOUR = 3600000;
    public static final int MILLISECONDS_PER_MINUTE = 60000;

    @NotNull
    public static final String MUST_DO_SCREEN = "MustDoScreen";

    @NotNull
    public static final String MYDAY_BANNERS_DOCUMENT = "myday";

    @NotNull
    public static final String MY_DAY_DEEPLINK_BASE = "[site]://magicaccess/mygenieday";

    @NotNull
    public static final String MY_DAY_DEEPLINK_WITH_DATE = "[site]://magicaccess/mygenieday?tab=day&displayDate=[date]";

    @NotNull
    public static final String NEW_LINE = "\n";

    @NotNull
    public static final String NONE = "None";

    @NotNull
    public static final String NON_SELECTABLE_CATEGORY_NAME = "Non Selectable";
    public static final int NOT_ELIGIBLE_VIEW_TYPE = 10037;

    @NotNull
    public static final String NOT_ONBOARDED_STATUS = "NotOnboarded";

    @NotNull
    public static final String NOT_SO_FAST_DOCUMENT = "not-so-fast";
    public static final int NO_POSITION = -1;

    @NotNull
    public static final String OFF = "OFF";

    @NotNull
    public static final String ON = "ON";

    @NotNull
    public static final String ONBOARDED_GUEST_IDS_PARAM = "onboardedGuestIds";

    @NotNull
    public static final String ONBOARDED_STATUS = "Onboarded";

    @NotNull
    public static final String ORDER_ID = "orderId";

    @NotNull
    public static final String ORDER_ITEM_ID = "orderItemId";

    @NotNull
    public static final String OTHER = "OTHER";

    @NotNull
    public static final String PAM_MULTIPASS_MODIFY_DEEPLINK = "{site}://magicaccess/planning/modify/bundle/experience?planId={planId};entityType=FASTPASS";

    @NotNull
    public static final String PAM_PURCHASE_SINGLEPASS_DEEPLINK = "{site}://magicaccess/planning/purchase/pass?facilityId={facilityId}&dateToSelect={dateToSelect}&productId={productId}&onboardedGuestIds={onboardedGuestIds}";

    @NotNull
    public static final String PAM_SINGLEPASS_MODIFY_DEEPLINK = "{site}://magicaccess/planning/modify/singlepass?orderId={orderId}&orderItemId={orderItemId}&facilityId={facilityId}&selectedDate={selectedDate}";

    @NotNull
    public static final String PARK_HOPPER_PARAM = "&isParkHopEligible=[isParkHopEligible]";

    @NotNull
    public static final String PARK_ID = "parkId";
    public static final int PARK_SELECT_TIME_TOGGLE_VIEW_TYPE = 10051;

    @NotNull
    public static final String PARK_TEMPLATE = "parkTemplate";

    @NotNull
    public static final String PARK_TIME_DOCUMENT = "park-time";
    public static final int PARK_TIME_HEADER_VIEW_TYPE = 10050;

    @NotNull
    public static final String PARTY_GUESTS_PARAM = "party_guests";

    @NotNull
    public static final String PAUSE_ANIMATION = "recommenderPauseAnimation";
    public static final double PEEK_VIEW_HEIGHT_MULTIPLIER = 0.75d;

    @NotNull
    public static final String PIPE = "|";

    @NotNull
    public static final String PLAN_ID = "planId";

    @NotNull
    public static final String POINT = ".";

    @NotNull
    public static final String PREFERENCES_DOCUMENT = "preferences";

    @NotNull
    public static final String PRICE_FORMAT = "%.2f";

    @NotNull
    public static final String PRODUCT_ID = "productId";

    @NotNull
    public static final String PRODUCT_NAME = "productName";
    public static final int RECOMMENDATION_VIEW_TYPE = 1000;
    public static final int RECOMMENDER_BOOKING_CANCELLED = 0;
    public static final int RECOMMENDER_BOOKING_COMPLETED = -1;
    public static final int RECOMMENDER_BOOKING_FAILED = 3001;
    public static final int RECOMMENDER_BOOKING_REQUEST = 3000;
    public static final int RECOMMENDER_GENIE_PLUS_STANDALONE_COMPLETED = 10;
    public static final int RECOMMENDER_GENIE_PLUS_STANDALONE_REQUEST = 2003;
    public static final int RECOMMENDER_LEVEL = 9;
    public static final int RECOMMENDER_ONBOARDING_COMPLETED = 10;
    public static final int RECOMMENDER_ONBOARDING_REQUEST = 2000;
    public static final int RECOMMENDER_ORDER_LEVEL = 7;
    public static final int RECOMMENDER_PARKHOPPER_COMPLETED = 10;
    public static final int RECOMMENDER_PARKHOPPER_REQUEST = 2002;

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_BATTERY_END_PROPERTY = "batteryEnd";
    public static final double RECOMMENDER_PERFORMANCE_BATTERY_MIN_SECONDS = 90.0d;

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_BATTERY_START_PROPERTY = "batteryStart";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_ITINERARY_TIME = "RecommenderItineraryTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_LOAD_TIME = "RecommenderLoadTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_LOAD_TIME_PROPERTY = "loadTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_LOAD_TIME_SCREEN_NAME = "screenName";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_NUM_GUESTS = "numGuests";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_NUM_INTERESTS = "numInterests";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_NUM_MUST_DOS = "numMustDos";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_NUM_PLANS = "numPlans";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_ONBOARDING_TIME = "RecommenderOnboardingTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_ROPE_DROP_TIME = "RecommenderRopeDropTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_TOTAL_TIME_PROPERTY = "totalTime";

    @NotNull
    public static final String RECOMMENDER_PERFORMANCE_TRACKING = "RecommenderPerformanceTracking";
    public static final int RECOMMENDER_PREFERENCES_COMPLETED = 10;
    public static final int RECOMMENDER_PREFERENCES_REQUEST = 2001;
    public static final int RECOMMENDER_VIEW_TYPE = 5009;
    public static final int RECYCLER_VIEW_HEADER_VIEW_TYPE = 1006;

    @NotNull
    public static final String REC_BUILD_ITINERARY_CACHE = "recommenderItineraryCache";

    @NotNull
    public static final String REC_DESTINATION_CODE = "recommenderDestinationCode";

    @NotNull
    public static final String REC_EXTERNAL_REFRESH_PLANS = "recommenderExternalRefreshPlans";

    @NotNull
    public static final String REC_FORCE_V3 = "recommenderForceV3";

    @NotNull
    public static final String REC_GET_CACHED_ITINERARY_DATE = "recommenderGetCachedItineraryDate";

    @NotNull
    public static final String REC_GET_HOME_TILE_CACHE = "recommenderGetHomeTileCache";

    @NotNull
    public static final String REC_GET_HOME_TILE_DATE = "recommenderGetHomeTileDate";

    @NotNull
    public static final String REC_GET_HOME_TILE_USER = "recommenderGetHomeTileUser";

    @NotNull
    public static final String REC_GET_ITINERARY_ATTEMPT_TIMESTAMP = "recommenderGetItineraryAttemptTimestampDate";

    @NotNull
    public static final String REC_GET_ITINERARY_CACHE = "recommenderGetItineraryCache";

    @NotNull
    public static final String REC_GET_ITINERARY_USER = "recommenderGetItineraryUser";

    @NotNull
    public static final String REC_HAS_SHOWN_ALL_MUST_DOS = "recommenderHasShownAllMustDos";

    @NotNull
    public static final String REC_ONBOARDING_DATE = "recommenderOnboardingDate";

    @NotNull
    public static final String REC_ONBOARDING_PARK = "recommenderOnboardingPark";

    @NotNull
    public static final String REC_ONBOARDING_PARKS = "recommenderOnboardingParks";

    @NotNull
    public static final String REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET = "recommenderRecommendedActivityCardDismissalDateset";

    @NotNull
    public static final String REMOVE_PLAN_DOCUMENT = "remove-plan";

    @NotNull
    public static final String RESERVATION_TYPE_CALIFORNIA_ADVENTURE_PARK = "CALIFORNIA_ADVENTURE_PARK";

    @NotNull
    public static final String RESERVATION_TYPE_DISNEYLAND_PARK = "DISNEYLAND_PARK";

    @NotNull
    public static final String RESORTS = "resorts";

    @NotNull
    public static final String RESTAURANT = "restaurant";

    @NotNull
    public static final String SAVED_EXPERIENCES = "recommenderSavedExperiences";

    @NotNull
    public static final String SAVED_HEIGHT_CONSIDERATIONS = "recommenderHeightConsiderations";

    @NotNull
    public static final String SAVED_INTERESTS = "recommenderSavedInterests";

    @NotNull
    public static final String SAVED_SHOW_ACCESSIBILITY = "recommenderShowAccessibility";

    @NotNull
    public static final String SELECTABLE_CATEGORY_NAME = "Selectable";

    @NotNull
    public static final String SELECTED_DATE = "selectedDate";
    public static final int SELECTED_EXPERIENCES_HEADER_VIEW_TYPE = 1015;
    public static final int SELECT_ALL_VIEW_TYPE = 10000;
    public static final int SELECT_LINKED_GUEST_VIEW_TYPE = 10032;
    public static final int SELECT_NEXT_PARK_VIEW_TYPE = 10056;
    public static final int SELECT_PARK_HEADER_VIEW_TYPE = 10052;
    public static final int SELECT_PARK_VIEW_TYPE = 10053;
    public static final int SELECT_TIME_HEADER_VIEW_TYPE = 10054;

    @NotNull
    public static final String SEMI_COLON = ";";

    @NotNull
    public static final String SHARED_PREFS_IGNORE_REFRESH = "ignoreRefresh";

    @NotNull
    public static final String SHARED_PREFS_IGNORE_REFRESH_HOME_TILE = "ignoreRefreshHomeTile";

    @NotNull
    public static final String SHARED_PREFS_VQ_HAS_REMOVED_GUESTS = "vqHasRemovedGuests";

    @NotNull
    public static final String SITE = "site";

    @NotNull
    public static final String SITE_ID_DLR = "dlr_mobile";

    @NotNull
    public static final String SITE_ID_WDW = "wdw_mobile";

    @NotNull
    public static final String SLASH = "/";

    @NotNull
    public static final String SPACE = " ";

    @NotNull
    public static final String START_DATE = "startDate";

    @NotNull
    public static final String START_TIME = "startTime";

    @NotNull
    public static final String START_TIME_FORMAT_PLACEHOLDER = "[startTime]";

    @NotNull
    public static final String START_TIME_SERVER = "startTimeServer";

    @NotNull
    public static final String STATE_PURCHASED = "Purchased";

    @NotNull
    public static final String STATE_SALES_AVAILABLE = "SalesAvailable";

    @NotNull
    public static final String STATE_STOP_SALES = "StopSales";
    public static final int SUBMENU_ITEM_VIEW_TYPE = 1027;

    @NotNull
    public static final String SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY = "itineraryId";

    @NotNull
    public static final String SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY = "selectedItem";

    @NotNull
    public static final String SWAP_EXPERIENCE_DOCUMENT = "swap-experiences";
    public static final int TAB_MENU_GRID_CATEGORY_VIEW_TYPE = 1007;

    @NotNull
    public static final String THEME_PARK_CAPITALIZED = "Theme-park";

    @NotNull
    public static final String THEME_PARK_FACILITY_SUFFIX = ";entityType=theme-park";

    @NotNull
    public static final String THEME_PARK_LOWERCASE = "theme-park";

    @NotNull
    public static final String TIME = "time";
    public static final int TIME_PERIOD_VIEW_TYPE = 10055;

    @NotNull
    public static final String TIP_BOARD_DEEPLINK = "[site]://magicaccess/mygenieday?tab=tip&refreshPlans=true";

    @NotNull
    public static final String TO = "to";
    public static final int TOTAL_ONBOARDING_STEPS = 7;

    @NotNull
    public static final String TO_CLOSE = "TO_CLOSE";
    public static final int UNAVAILABLE_EXPERIENCES_CATEGORY_POSITION = -2;
    public static final int UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE = 1019;
    public static final int UPSELL_VIEW_TYPE = 1028;
    public static final int VQ_PROGRESS_STATE_5 = 5;

    @NotNull
    public static final String VQ_REMINDER_REMOVALS = "recommenderVQReminderRemovals";

    @NotNull
    public static final String WDW = "WDW";

    @NotNull
    public static final String WDW_GUEST_TYPE = "XID";

    @NotNull
    public static final String WDW_SCHEME = "mdx";

    @NotNull
    public static final String WELCOME_DOCUMENT = "welcome";

    @NotNull
    public static final String WELCOME_PAGE_SEEN_TIME = "recommender_welcome_page_seen";
    public static final int YOUR_PARTY_VIEW_TYPE = 10031;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bQ\n\u0002\u0010\b\n\u0002\bt\n\u0002\u0010\u0006\n\u0002\b?\n\u0002\u0010\t\n\u0002\b\\\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010Ë\u0001\u001a\u00030Ì\u0001X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010Ü\u0001\u001a\u00020\u00058BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001e\u0010ß\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bà\u0001\u0010\u0003\u001a\u0006\bá\u0001\u0010Þ\u0001R\u001e\u0010â\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bã\u0001\u0010\u0003\u001a\u0006\bä\u0001\u0010Þ\u0001R\u001e\u0010å\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bæ\u0001\u0010\u0003\u001a\u0006\bç\u0001\u0010Þ\u0001R\u001e\u0010è\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bé\u0001\u0010\u0003\u001a\u0006\bê\u0001\u0010Þ\u0001R\u001e\u0010ë\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bì\u0001\u0010\u0003\u001a\u0006\bí\u0001\u0010Þ\u0001R\u001e\u0010î\u0001\u001a\u00020\u00058FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bï\u0001\u0010\u0003\u001a\u0006\bð\u0001\u0010Þ\u0001R\u000f\u0010ñ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ò\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ó\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ô\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010õ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ö\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010÷\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ø\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ù\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ú\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010û\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ü\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ý\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010þ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ÿ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u008b\u0002\u001a\u00030\u008c\u0002X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010¤\u0002\u001a\u00030Ì\u0001X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0002\u001a\u00020WX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010à\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010á\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010â\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010å\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010æ\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0002\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006è\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConstants$Companion;", "", "<init>", "()V", RecommenderConstants.WDW, "", RecommenderConstants.DLR, "BASE_ASSET_URL", "CATEGORY_FILTER_ID", "LAST_USER_ID", "SAVED_EXPERIENCES", "SAVED_INTERESTS", "SAVED_SHOW_ACCESSIBILITY", "SAVED_HEIGHT_CONSIDERATIONS", "WELCOME_PAGE_SEEN_TIME", "PAUSE_ANIMATION", "THEME_PARK_FACILITY_SUFFIX", "THEME_PARK_CAPITALIZED", "THEME_PARK_LOWERCASE", "EEC_TYPE_SUFFIX", "ENTRY_POINT", "WDW_GUEST_TYPE", "PARK_ID", "ID", "ORDER_ID", "ORDER_ITEM_ID", "PARK_TEMPLATE", "PRODUCT_ID", "SELECTED_DATE", "PRODUCT_NAME", "PLAN_ID", "DASHBOARD_PRE_ARRIVAL", "DASHBOARD_POST_ONBOARDING", "DASHBOARD_VQ_STATUS_UPDATE", "DASHBOARD_VQ_SUMMONED", "DASHBOARD_VQ_BACKUP", "DASHBOARD_VQ_OPEN", "DASHBOARD_VQ_MULTIPLE_OPEN", "DASHBOARD_VQ_UPCOMING", "DASHBOARD_VQ_MULTIPLE_UPCOMING", "DASHBOARD_NEXT_PLANS_NOT_LOGGED_IN", "DASHBOARD_NEXT_PLANS_NOT_ONBOARDED", "DASHBOARD_NEXT_PLANS_HAS_ONBOARDED", "DASHBOARD_NEXT_PLANS_FUTURE_PLANS", "ONBOARDED_GUEST_IDS_PARAM", "FLEX_EA_HAS_SEEN_INTRO_PARAM", "FLEX_EA_SHOW_CLOSE_ICON", "REC_FORCE_V3", "REC_ONBOARDING_PARK", "REC_ONBOARDING_PARKS", "REC_ONBOARDING_DATE", "REC_BUILD_ITINERARY_CACHE", "REC_GET_ITINERARY_CACHE", "REC_GET_CACHED_ITINERARY_DATE", "REC_GET_ITINERARY_ATTEMPT_TIMESTAMP", "REC_GET_ITINERARY_USER", "REC_GET_HOME_TILE_CACHE", "REC_GET_HOME_TILE_DATE", "REC_GET_HOME_TILE_USER", "REC_RECOMMENDED_ACTIVITY_CARD_DISMISSAL_DATESET", "REC_HAS_SHOWN_ALL_MUST_DOS", "REC_EXTERNAL_REFRESH_PLANS", "REC_DESTINATION_CODE", "GENIE_PLUS_REMINDER_REMOVALS", "VQ_REMINDER_REMOVALS", "GENIE_REMINDER_CARD", "EXISTING_PLANS_ITINERARY_ID", "DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT", "ITINERARY_DATE_TIME_FORMAT", "ITINERARY_DATE_DISPLAY_FORMAT", "ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT", "ITINERARY_DAY_OF_WEEK_DISPLAY_FORMAT", "ITINERARY_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT", "ITINERARY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT", "ITINERARY_TODAY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT", "ITINERARY_DAY_OF_WEEK_MONTH_YEAR_DATE_DISPLAY_FORMAT", "ITINERARY_TODAY_PART_DAY_OF_WEEK_MONTH_YEAR_DATE_DISPLAY_FORMAT", "ITINERARY_VIRTUAL_QUEUE_CACHE_SUMMONED_FORMAT", "ANIMAL_KINGDOM_PARK_ID", "EPCOT_PARK_ID", "HOLLYWOODD_STUDIOS_PARK_ID", "MAGIC_KINGDOM_PARK_ID", "DISNEYLAND_PARK_ID", "CALIFORNIA_ADVENTURE_PARK_ID", "RESERVATION_TYPE_DISNEYLAND_PARK", "RESERVATION_TYPE_CALIFORNIA_ADVENTURE_PARK", "TOTAL_ONBOARDING_STEPS", "", "RECOMMENDATION_VIEW_TYPE", "CATEGORY_HEADER_VIEW_TYPE", "MENU_ITEM_VIEW_TYPE", "CATEGORY_TAB_MENU_VIEW_TYPE", "RECYCLER_VIEW_HEADER_VIEW_TYPE", "TAB_MENU_GRID_CATEGORY_VIEW_TYPE", "EXPERIENCES_ITEM_VIEW_TYPE", "EXPERIENCES_RECYCLER_VIEW_HEADER_VIEW_TYPE", "SELECTED_EXPERIENCES_HEADER_VIEW_TYPE", "UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE", "ITINERARY_SUMMARY_PARK_VIEW_TYPE", "ITINERARY_SUMMARY_VIEW_TYPE", "EXISTING_PLAN_ITINERARY_CARD_VIEW_TYPE", "SUBMENU_ITEM_VIEW_TYPE", "UPSELL_VIEW_TYPE", "EXISTING_PLANS_HEADER_VIEW_TYPE", "ITINERARY_PARK_HEADER_VIEW_TYPE", "ITINERARY_PARK_CLOSE_VIEW_TYPE", "ITINERARY_PLAN_HOURS_VIEW_TYPE", "ITINERARY_MODIFY_COPY_VIEW_TYPE", "ITINERARY_RECOMMENDATIONS_CONTAINER_VIEW_TYPE", "ITINERARY_ERROR_HEADER_VIEW_TYPE", "ITINERARY_INDICATOR_HEADER_VIEW_TYPE", "ITINERARY_MUST_DOS_CONTAINER_VIEW_TYPE", "ITINERARY_DISCLAIMER_FOOTER_VIEW_TYPE", "ITINERARY_DIVIDER_LINE_VIEW_TYPE", "ITINERARY_MUST_DOS_PARK_SEPARATOR_VIEW_TYPE", "ITINERARY_EXISTING_PLAN_HEADER_VIEW_TYPE", "ITINERARY_GENIE_PLUS_REMINDER_VIEW_TYPE", "MARGIN_SMALL", "MARGIN_ZERO", "SELECT_ALL_VIEW_TYPE", "CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE", "CREATE_PARTY_HEADER_VIEW_TYPE", "YOUR_PARTY_VIEW_TYPE", "SELECT_LINKED_GUEST_VIEW_TYPE", "ANYONE_ELSE_VIEW_TYPE", "ADD_GUEST_VIEW_TYPE", "LINK_TICKET_VIEW_TYPE", "EMPTY_LIST_VIEW_TYPE", "NOT_ELIGIBLE_VIEW_TYPE", "CONFLICT_INVALID_PARK_ADMISSION_VIEW_TYPE", "CONFLICT_NO_PARK_PASS_VIEW_TYPE", "CONFLICT_GUEST_VIEW_TYPE", "CONFLICT_ALL_SET_VIEW_TYPE", "CONFLICT_SOFT_OVERLAP_VIEW_TYPE", "CONFLICT_HARD_OVERLAP_VIEW_TYPE", "CONFLICT_HARD_NOT_OPERATING_VIEW_TYPE", "CONFLICT_GAP_FILL_VIEW_TYPE", "CONFLICT_PROMPT_GUEST", "PARK_TIME_HEADER_VIEW_TYPE", "PARK_SELECT_TIME_TOGGLE_VIEW_TYPE", "SELECT_PARK_HEADER_VIEW_TYPE", "SELECT_PARK_VIEW_TYPE", "SELECT_TIME_HEADER_VIEW_TYPE", "TIME_PERIOD_VIEW_TYPE", "SELECT_NEXT_PARK_VIEW_TYPE", "JOIN_VIRTUAL_QUEUE_HEADER_VIEW_TYPE", "JOIN_VIRTUAL_QUEUE_ITEM_VIEW_TYPE", "JOIN_VIRTUAL_QUEUE_STANDBY_HEADER_VIEW_TYPE", "JOIN_VIRTUAL_QUEUE_STANDBY_ITEM_VIEW_TYPE", "GET_EXPEDITED_ACCESS_HEADER_VIEW_TYPE", "GET_EXPEDITED_ACCESS_ITEM_VIEW_TYPE", "GET_EXPEDITED_ACCESS_STANDBY_HEADER_VIEW_TYPE", "GET_EXPEDITED_ACCESS_STANDBY_ITEM_VIEW_TYPE", "GET_FLEX_EXPEDITED_ACCESS_HEADER_VIEW_TYPE", "GET_FLEX_EXPEDITED_ACCESS_STANDBY_HEADER_VIEW_TYPE", "GET_FLEX_EXPEDITED_ACCESS_ITEM_VIEW_TYPE", "GET_FLEX_EXPEDITED_ACCESS_STANDBY_ITEM_VIEW_TYPE", "CHANGE_PARK_FOOTER_VIEW_TYPE", "FUTURE_PLANS_FOOTER_VIEW_TYPE", "CHAT_WITH_CAST_FOOTER_VIEW_TYPE", "LINK_ENTITLEMENTS_FOOTER_VIEW_TYPE", "GET_GENIE_PLUS_ITEM_VIEW_TYPE", "BANNER_VIEW_TYPE", "GENIE_PLUS_FEATURES_ITEM_VIEW_TYPE", "INTERESTS_ITEM_VIEW_TYPE", "INTERESTS_RECYCLER_VIEW_HEADER_VIEW_TYPE", "CONLFICT_GENERIC_VIEW_TYPE", "RECOMMENDER_LEVEL", "RECOMMENDER_ORDER_LEVEL", "RECOMMENDER_VIEW_TYPE", "MILLISECONDS_PER_MINUTE", "MILLISECONDS_PER_HOUR", "DEFAULT_FALLBACK_ITEM_LIMIT", "NO_POSITION", "UNAVAILABLE_EXPERIENCES_CATEGORY_POSITION", "MA_DETAIL_REQUEST_CODE", "MA_DETAIL_REFRESH_RESULT_CODE", "RECOMMENDER_ONBOARDING_REQUEST", "RECOMMENDER_ONBOARDING_COMPLETED", "RECOMMENDER_PREFERENCES_REQUEST", "RECOMMENDER_PREFERENCES_COMPLETED", "RECOMMENDER_PARKHOPPER_REQUEST", "RECOMMENDER_PARKHOPPER_COMPLETED", "RECOMMENDER_BOOKING_REQUEST", "RECOMMENDER_BOOKING_COMPLETED", "RECOMMENDER_BOOKING_CANCELLED", "RECOMMENDER_BOOKING_FAILED", "RECOMMENDER_GENIE_PLUS_STANDALONE_REQUEST", "RECOMMENDER_GENIE_PLUS_STANDALONE_COMPLETED", "RECOMMENDER_PERFORMANCE_TRACKING", "RECOMMENDER_PERFORMANCE_LOAD_TIME", "RECOMMENDER_PERFORMANCE_ONBOARDING_TIME", "RECOMMENDER_PERFORMANCE_ROPE_DROP_TIME", "RECOMMENDER_PERFORMANCE_ITINERARY_TIME", "RECOMMENDER_PERFORMANCE_NUM_GUESTS", "RECOMMENDER_PERFORMANCE_NUM_MUST_DOS", "RECOMMENDER_PERFORMANCE_NUM_INTERESTS", "RECOMMENDER_PERFORMANCE_NUM_PLANS", "RECOMMENDER_PERFORMANCE_LOAD_TIME_SCREEN_NAME", "RECOMMENDER_PERFORMANCE_LOAD_TIME_PROPERTY", "RECOMMENDER_PERFORMANCE_TOTAL_TIME_PROPERTY", "RECOMMENDER_PERFORMANCE_BATTERY_START_PROPERTY", "RECOMMENDER_PERFORMANCE_BATTERY_END_PROPERTY", "RECOMMENDER_PERFORMANCE_BATTERY_MIN_SECONDS", "", "MUST_DO_SCREEN", "CHOOSE_PARTY_SCREEN", "ITINERARY_SCREEN", "INTERESTS_SCREEN", "GUEST_IDS_PARAM", "PARTY_GUESTS_PARAM", "LINKED_GUESTS_IN_PARTY", "CONFLICTS_PARAM", "ERROR_DESCRIPTION", "ERROR_TITLE", "ERROR_TYPE", "ERROR_CONFLICT_TYPE", "ERROR_CTA_1_TEXT", "ERROR_CTA_2_TEXT", "LOADING_VIEW_TYPE", "localeCode", "getLocaleCode", "()Ljava/lang/String;", "DEFAULT_MERLIN_CONTENT_ID_WDW", "getDEFAULT_MERLIN_CONTENT_ID_WDW$annotations", "getDEFAULT_MERLIN_CONTENT_ID_WDW", "DEFAULT_MERLIN_CONTENT_ID_DLR", "getDEFAULT_MERLIN_CONTENT_ID_DLR$annotations", "getDEFAULT_MERLIN_CONTENT_ID_DLR", "DEFAULT_EXP_CONTENT_ID_WDW", "getDEFAULT_EXP_CONTENT_ID_WDW$annotations", "getDEFAULT_EXP_CONTENT_ID_WDW", "DEFAULT_EXP_CONTENT_ID_DLR", "getDEFAULT_EXP_CONTENT_ID_DLR$annotations", "getDEFAULT_EXP_CONTENT_ID_DLR", "DEFAULT_MOBILE_MA_CONTENT_ID_WDW", "getDEFAULT_MOBILE_MA_CONTENT_ID_WDW$annotations", "getDEFAULT_MOBILE_MA_CONTENT_ID_WDW", "DEFAULT_MOBILE_MA_CONTENT_ID_DLR", "getDEFAULT_MOBILE_MA_CONTENT_ID_DLR$annotations", "getDEFAULT_MOBILE_MA_CONTENT_ID_DLR", "GLOBALS_DOCUMENT", "CREATE_PARTY_DOCUMENT", "DASHBOARD_DOCUMENT", "DATE_AND_PARK_DOCUMENT", "EXPERIENCES_DOCUMENT", "GET_EXPEDITED_ACCESS_DOCUMENT", "GET_FLEX_EXPEDITED_ACCESS_DOCUMENT", "GENIE_PLUS_DOCUMENT", "INTERESTS_DOCUMENT", "ITINERARY_DOCUMENT", "JOIN_VIRTUAL_QUEUE_DOCUMENT", "JUST_A_MOMENT_DOCUMENT", "NOT_SO_FAST_DOCUMENT", "PARK_TIME_DOCUMENT", "PREFERENCES_DOCUMENT", "REMOVE_PLAN_DOCUMENT", "SWAP_EXPERIENCE_DOCUMENT", "WELCOME_DOCUMENT", "MYDAY_BANNERS_DOCUMENT", "EA_FLEX_WDW_FACET_ID", "EA_FLEX_DLR_FACET_ID", "I_DID_THIS_FACET_ID", "HEIGHT_FACET", "NON_SELECTABLE_CATEGORY_NAME", "SELECTABLE_CATEGORY_NAME", "DEFAULT_AFFILIATION_ID", "DEFAULT_CACHE_DURATION", "", "DLR_SCHEME", "WDW_SCHEME", "SITE", "DATE", "TIME", "DINE_CHECK_AVAILABILITY_DEEPLINK", "MY_DAY_DEEPLINK_WITH_DATE", "TIP_BOARD_DEEPLINK", "MY_DAY_DEEPLINK_BASE", "GENIE_PLUS_PURCHASE_DEEPLINK_BASE", "GENIE_PLUS_PURCHASE_DEEPLINK", "GENIE_PLUS_PURCHASE_ONBOARDING_COMPLETION_DEEPLINK", "GENIE_PLUS_PURCHASE_ONBOARDING_COMPLETION_DEEPLINK_BASE", "GENIE_PLUS_TICKETS_DEEPLINK", "PARK_HOPPER_PARAM", "ILL_TYPE", "GLL_TYPE", "PAM_MULTIPASS_MODIFY_DEEPLINK", "PAM_SINGLEPASS_MODIFY_DEEPLINK", "PAM_PURCHASE_SINGLEPASS_DEEPLINK", "SHARED_PREFS_VQ_HAS_REMOVED_GUESTS", "SHARED_PREFS_IGNORE_REFRESH", "SHARED_PREFS_IGNORE_REFRESH_HOME_TILE", "PEEK_VIEW_HEIGHT_MULTIPLIER", "SLASH", "DOUBLE_SLASH", "COLON", "COMMA", "POINT", "HYPHEN", "EMPTY_STRING", "HASH_TAG", "SEMI_COLON", "NEW_LINE", "SPACE", "PRICE_FORMAT", "DOLLAR_SYMBOL", "PIPE", "ONBOARDED_STATUS", "NOT_ONBOARDED_STATUS", "NONE", "SITE_ID_DLR", "SITE_ID_WDW", "HTTP", "RESTAURANT", "RESORTS", "START_DATE", "END_DATE", "SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY", "SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY", "DISPLAY_HOURS_PARK_HOURS", "DISPLAY_HOURS_EXTRA_MAGIC_HOURS", "DISPLAY_HOURS_PARK_HOPPER_HOURS", "DRAWABLE_MDPI", "DRAWABLE_HDPI", "DRAWABLE_XHDPI", "DRAWABLE_XXHDPI", "DRAWABLE_XXXHDPI", "BRACKETS_DRAWABLE_FOLDER", "BRACKETS_GROUP", "BRACKETS_GROUP_1", "BRACKETS_GROUP_2", "BRACKETS_MINUTES", "BRACKETS_TIME", "BRACKETS_TITLE", "ITINERARY_ITEM_ATTRACTION", "ITINERARY_ITEM_ENTERTAINMENT", RecommenderConstants.ON, RecommenderConstants.OFF, "TO", "START_TIME", "START_TIME_SERVER", "END_TIME", "END_TIME_SERVER", "DATE_FORMAT_PLACEHOLDER", "START_TIME_FORMAT_PLACEHOLDER", "END_TIME_FORMAT_PLACEHOLDER", "VQ_PROGRESS_STATE_5", RecommenderConstants.DAILY, RecommenderConstants.TO_CLOSE, RecommenderConstants.FROM_OPEN, RecommenderConstants.OTHER, "STATE_SALES_AVAILABLE", "STATE_PURCHASED", "STATE_STOP_SALES", "GENIE_PLUS_TILE_BACKGROUND_GRADIENT_START_COLOR", "GENIE_PLUS_TILE_BACKGROUND_GRADIENT_END_COLOR", "GENERIC_BACKGROUND_GRADIENT_START_COLOR", "GENERIC_BACKGROUND_GRADIENT_END_COLOR", "GENERIC_TEXT_COLOR", "GENERIC_CTA_TEXT_COLOR", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_EXP_CONTENT_ID_DLR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_EXP_CONTENT_ID_WDW$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_MERLIN_CONTENT_ID_DLR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_MERLIN_CONTENT_ID_WDW$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_MOBILE_MA_CONTENT_ID_DLR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_MOBILE_MA_CONTENT_ID_WDW$annotations() {
        }

        private final String getLocaleCode() {
            return Locale.getDefault().getLanguage() + "_us";
        }

        @NotNull
        public final String getDEFAULT_EXP_CONTENT_ID_DLR() {
            return "dlr.exp.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        @NotNull
        public final String getDEFAULT_EXP_CONTENT_ID_WDW() {
            return "wdw.exp.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        @NotNull
        public final String getDEFAULT_MERLIN_CONTENT_ID_DLR() {
            return "dlr.merlin.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        @NotNull
        public final String getDEFAULT_MERLIN_CONTENT_ID_WDW() {
            return "wdw.merlin.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        @NotNull
        public final String getDEFAULT_MOBILE_MA_CONTENT_ID_DLR() {
            return "dlr.mobile-magic-access.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        @NotNull
        public final String getDEFAULT_MOBILE_MA_CONTENT_ID_WDW() {
            return "wdw.mobile-magic-access.1_0." + getLocaleCode() + RecommenderConstants.POINT;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConstants$DeepLinkParameters;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeepLinkParameters {
        public static final int $stable = 0;

        @NotNull
        public static final String EDIT_PREFERENCES = "editPreferences";

        @NotNull
        public static final String END_TIME = "endTime";

        @NotNull
        public static final String GUEST_IDS = "guestIds";

        @NotNull
        public static final String GUEST_TYPE = "guestType";

        @NotNull
        public static final String HAS_GATE_CLICKED = "hasGateClicked";

        @NotNull
        public static final String HAS_GENIE_PLUS = "hasGeniePlus";

        @NotNull
        public static final String HAS_ONBOARDED = "hasOnboarded";

        @NotNull
        public static final String IS_ROPE_DROP = "isRopeDrop";

        @NotNull
        public static final String PARK_HOPPING_TIMES = "parkHoppingTimes";

        @NotNull
        public static final String SKIP_EA = "skipEA";

        @NotNull
        public static final String START_TIME = "startTime";
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConstants$EntityType;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntityType {
        public static final int $stable = 0;

        @NotNull
        public static final String attraction = "attraction";

        @NotNull
        public static final String entertainment = "entertainment";

        @NotNull
        public static final String merchandisefacility = "merchandisefacility";

        @NotNull
        public static final String restaurant = "restaurant";

        @NotNull
        public static final String tour = "tour";
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConstants$PartyMixAgeGroup;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartyMixAgeGroup {
        public static final int $stable = 0;

        @NotNull
        public static final String ADULT = "ADULT";

        @NotNull
        public static final String ALL_AGES = "ALL_AGES";

        @NotNull
        public static final String CHILD = "CHILD";
    }

    @NotNull
    public static final String getDEFAULT_EXP_CONTENT_ID_DLR() {
        return INSTANCE.getDEFAULT_EXP_CONTENT_ID_DLR();
    }

    @NotNull
    public static final String getDEFAULT_EXP_CONTENT_ID_WDW() {
        return INSTANCE.getDEFAULT_EXP_CONTENT_ID_WDW();
    }

    @NotNull
    public static final String getDEFAULT_MERLIN_CONTENT_ID_DLR() {
        return INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_DLR();
    }

    @NotNull
    public static final String getDEFAULT_MERLIN_CONTENT_ID_WDW() {
        return INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_WDW();
    }

    @NotNull
    public static final String getDEFAULT_MOBILE_MA_CONTENT_ID_DLR() {
        return INSTANCE.getDEFAULT_MOBILE_MA_CONTENT_ID_DLR();
    }

    @NotNull
    public static final String getDEFAULT_MOBILE_MA_CONTENT_ID_WDW() {
        return INSTANCE.getDEFAULT_MOBILE_MA_CONTENT_ID_WDW();
    }
}
