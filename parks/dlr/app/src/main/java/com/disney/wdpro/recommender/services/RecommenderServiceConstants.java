package com.disney.wdpro.recommender.services;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u000234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderServiceConstants;", "", "<init>", "()V", "PARK_ID", "", "DATE", "REMINDER_TYPE", "GUEST_AFFILIATIONS", "REGION_IDS", "IS_PARK_HOPPING", "MUST_DO_SELECTIONS", "INTEREST_SELECTIONS", "HEIGHT_CONSIDERATIONS_SELECTED", "SHOW_ACCESSIBILITY_SELECTED", "ONBOARD_PARTY", "EDIT_MY_SELECTIONS", "GUEST_IDS", "GUESTS", "PRIMARY_GUEST_ID", "START_TIME", "END_TIME", "QUEUE_ID", "FILTER_INELIGIBLE", "ANONYMOUS_PARTY_SIZE", "FACILITY_IDS", "START_DATE_TIME", "END_DATE_TIME", "ITINERARY_ITEM_ID", "OLD_ITINERARY_ITEM_ID", "NEW_ITINERARY_ITEM_ID", "FACILITY_ID", "DATE_TIME_RANGE", "IS_PARK_OPEN", "IS_PARK_CLOSE", "PRODUCTS", "MULTI_PASSES", "REGION_RECOMMENDER", "CONNECTION_TIMEOUT_MILLISECONDS", "", "TIME_ZONE_ID_GMT", "DATE_TIME_SERVER_FORMAT", "TIME_SERVER_FORMAT", "ITINERARY_DATE_FORMAT", "PP_DATE_FORMAT", "TIME_DISPLAY_FORMAT", "FACILITY_ID_SUFFIX", "STATUS_CODE_200", "STATUS_CODE_202", "STATUS_CODE_204", "STATUS_CODE_401", "Header", "Path", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderServiceConstants {

    @NotNull
    public static final String ANONYMOUS_PARTY_SIZE = "anonymousPartySize";
    public static final int CONNECTION_TIMEOUT_MILLISECONDS = 30000;

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String DATE_TIME_RANGE = "dateTimeRange";

    @NotNull
    public static final String DATE_TIME_SERVER_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @NotNull
    public static final String EDIT_MY_SELECTIONS = "editMySelections";

    @NotNull
    public static final String END_DATE_TIME = "endDateTime";

    @NotNull
    public static final String END_TIME = "endTime";

    @NotNull
    public static final String FACILITY_ID = "facilityId";

    @NotNull
    public static final String FACILITY_IDS = "facilityIds";

    @NotNull
    public static final String FACILITY_ID_SUFFIX = ";entityType=";

    @NotNull
    public static final String FILTER_INELIGIBLE = "filterIneligible";

    @NotNull
    public static final String GUESTS = "guests";

    @NotNull
    public static final String GUEST_AFFILIATIONS = "guestAffiliations";

    @NotNull
    public static final String GUEST_IDS = "guestIds";

    @NotNull
    public static final String HEIGHT_CONSIDERATIONS_SELECTED = "heightConsiderationsSelected";

    @NotNull
    public static final RecommenderServiceConstants INSTANCE = new RecommenderServiceConstants();

    @NotNull
    public static final String INTEREST_SELECTIONS = "interestSelections";

    @NotNull
    public static final String IS_PARK_CLOSE = "isParkClose";

    @NotNull
    public static final String IS_PARK_HOPPING = "isParkHopping";

    @NotNull
    public static final String IS_PARK_OPEN = "isParkOpen";

    @NotNull
    public static final String ITINERARY_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final String ITINERARY_ITEM_ID = "itineraryItemId";

    @NotNull
    public static final String MULTI_PASSES = "multiPasses";

    @NotNull
    public static final String MUST_DO_SELECTIONS = "mustDoSelections";

    @NotNull
    public static final String NEW_ITINERARY_ITEM_ID = "newItineraryItemId";

    @NotNull
    public static final String OLD_ITINERARY_ITEM_ID = "oldItineraryItemId";

    @NotNull
    public static final String ONBOARD_PARTY = "onboardParty";

    @NotNull
    public static final String PARK_ID = "parkId";

    @NotNull
    public static final String PP_DATE_FORMAT = "E MMM dd HH:mm:ss Z yyyy";

    @NotNull
    public static final String PRIMARY_GUEST_ID = "primaryGuestId";

    @NotNull
    public static final String PRODUCTS = "products";

    @NotNull
    public static final String QUEUE_ID = "queueId";

    @NotNull
    public static final String REGION_IDS = "regionIds";

    @NotNull
    public static final String REGION_RECOMMENDER = "recommender-cache";

    @NotNull
    public static final String REMINDER_TYPE = "type";

    @NotNull
    public static final String SHOW_ACCESSIBILITY_SELECTED = "showAccessibilitySelected";

    @NotNull
    public static final String START_DATE_TIME = "startDateTime";

    @NotNull
    public static final String START_TIME = "startTime";
    public static final int STATUS_CODE_200 = 200;
    public static final int STATUS_CODE_202 = 202;
    public static final int STATUS_CODE_204 = 204;
    public static final int STATUS_CODE_401 = 401;

    @NotNull
    public static final String TIME_DISPLAY_FORMAT = "h:mm aa";

    @NotNull
    public static final String TIME_SERVER_FORMAT = "HH:mm:ss";

    @NotNull
    public static final String TIME_ZONE_ID_GMT = "GMT";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderServiceConstants$Header;", "", "<init>", "()V", "CACHE_CONTROL_KEY", "", "CACHE_CONTROL_NO_CACHE_VALUE", "GENIE_VAS_MOCK_DATA_KEY", "TRUE_VALUE", "FALSE_VALUE", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Header {

        @NotNull
        public static final String CACHE_CONTROL_KEY = "Cache-Control";

        @NotNull
        public static final String CACHE_CONTROL_NO_CACHE_VALUE = "no-cache, max-age=0";

        @NotNull
        public static final String FALSE_VALUE = "false";

        @NotNull
        public static final String GENIE_VAS_MOCK_DATA_KEY = "X-Disney-Internal-Genie";

        @NotNull
        public static final Header INSTANCE = new Header();

        @NotNull
        public static final String TRUE_VALUE = "true";

        private Header() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderServiceConstants$Path;", "", "<init>", "()V", "PATH_GET_HOME_TILE", "", "PATH_REMOVE_RECOMMENDATION_ITEM_V3", "PATH_ADD_MUST_DO", "PATH_REMOVE_REMINDER_V4", "PATH_GENIE_VAS_ITINERARY_V1", "PATH_GET_ELIGIBLE_DATES", "PATH_GENIE_VAS_HOME_TILE_V2", "PATH_GENIE_VAS_BUILD_ITINERARY", "PATH_GENIE_VAS_BUILD_RECOMMENDATIONS", "PATH_GENIE_VAS_MULTI_PASS_HOME_BANNER", "PATH_GENIE_VAS_PREMIER_PASS_HOME_BANNER", "PATH_GENIE_VAS_PREMIER_PASS_AVAILABILITY", "PATH_REMOVE_ITINERARY_ITEM_V1", "PATH_MARK_RECOMMENDATION_COMPLETE_V1", "PATH_GENIE_ONBOARDING", "PATH_GET_ALTERNATE_ITINERARY_ITEMS_V1", "PATH_ONBOARDING_FLOW", "PATH_GET_LINKED_GUESTS", "PATH_GET_DATE_AND_PARK", "PATH_PRIORITY_EXPERIENCES", "PATH_PRIORITY_EXPERIENCES_SELECTION", "PATH_VALIDATE_PARTY", "PATH_GET_PARK_HOPPING_HOURS", "PATH_SWAP_ITINERARY_ITEM_V1", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Path {

        @NotNull
        public static final Path INSTANCE = new Path();

        @NotNull
        public static final String PATH_ADD_MUST_DO = "v3/guest/addMustDo";

        @NotNull
        public static final String PATH_GENIE_ONBOARDING = "api/v2/onboarding/{date}";

        @NotNull
        public static final String PATH_GENIE_VAS_BUILD_ITINERARY = "api/v1/guest/buildItinerary";

        @NotNull
        public static final String PATH_GENIE_VAS_BUILD_RECOMMENDATIONS = "api/v1/guest/buildRecommendations";

        @NotNull
        public static final String PATH_GENIE_VAS_HOME_TILE_V2 = "api/v2/itinerary/{date}/home";

        @NotNull
        public static final String PATH_GENIE_VAS_ITINERARY_V1 = "api/v1/guest/itinerary";

        @NotNull
        public static final String PATH_GENIE_VAS_MULTI_PASS_HOME_BANNER = "api/v3/passes/multipass/homeBanner";

        @NotNull
        public static final String PATH_GENIE_VAS_PREMIER_PASS_AVAILABILITY = "api/v1/passes/premier/availability/dates";

        @NotNull
        public static final String PATH_GENIE_VAS_PREMIER_PASS_HOME_BANNER = "api/v1/passes/premier/homeBanner";

        @NotNull
        public static final String PATH_GET_ALTERNATE_ITINERARY_ITEMS_V1 = "api/v1/guest/getAlternateItineraryItems";

        @NotNull
        public static final String PATH_GET_DATE_AND_PARK = "api/v1/guest/getDateAndPark";

        @NotNull
        public static final String PATH_GET_ELIGIBLE_DATES = "api/v1/guest/getEligibleDates";

        @NotNull
        public static final String PATH_GET_HOME_TILE = "guest/getHomeTile";

        @NotNull
        public static final String PATH_GET_LINKED_GUESTS = "api/v1/guest/getLinkedGuests";

        @NotNull
        public static final String PATH_GET_PARK_HOPPING_HOURS = "api/v1/guest/getParkHoppingHours";

        @NotNull
        public static final String PATH_MARK_RECOMMENDATION_COMPLETE_V1 = "api/v1/guest/completeItineraryItem";

        @NotNull
        public static final String PATH_ONBOARDING_FLOW = "api/v1/guest/onboardingFlow";

        @NotNull
        public static final String PATH_PRIORITY_EXPERIENCES = "api/v1/guest/priorityExperiences";

        @NotNull
        public static final String PATH_PRIORITY_EXPERIENCES_SELECTION = "api/v1/guest/priorityExperiences/selection";

        @NotNull
        public static final String PATH_REMOVE_ITINERARY_ITEM_V1 = "api/v1/guest/removeItineraryItem";

        @NotNull
        public static final String PATH_REMOVE_RECOMMENDATION_ITEM_V3 = "v3/guest/removeRecommendation";

        @NotNull
        public static final String PATH_REMOVE_REMINDER_V4 = "v4/guest/removeReminder";

        @NotNull
        public static final String PATH_SWAP_ITINERARY_ITEM_V1 = "api/v1/guest/swapItineraryItem";

        @NotNull
        public static final String PATH_VALIDATE_PARTY = "api/v1/guest/validateParty";

        private Path() {
        }
    }

    private RecommenderServiceConstants() {
    }
}
