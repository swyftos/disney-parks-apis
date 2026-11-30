package com.disney.wdpro.dinecheckin;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"DEFAULT_COUNTRY_CODE", "", "MAX_DISTANCE_METERS", "", "MIN_WAIT_TIME_MINUTES", "MAX_WAIT_TIME_MINUTES", "WALKUP_GEOFENCE_DEFAULT_DISTANCE_METERS", "MAX_IDLE_DURATION_MINUTES", "US_PHONE_NUMBER_LENGTH", "NO_PARTY_SIZE", "REGEX_DINE_PRICE_RANGE_SYMBOL", "REGEX_SELECT_STRING_BETWEEN_PARENTHESIS", "SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM", "S_LIST_2_PATTERN", "TYPE_DINING", "DEEP_LINK", "DEEP_LINK_RESERVATION_CHECK_IN", "DEEP_LINK_RESERVATION_WALK_UP_LIST", "DEEP_LINK_RESERVATION_WALK_UP_CANCEL", "DEEP_LINK_WALK_UP_WAIT_TIME", "DEEP_LINK_PODIUM", "DEEP_LINK_DASHBOARD_CHECK_IN", "DEEP_LINK_RESERVATION_DETAIL", "DEEP_LINK_PARAMETER_RESERVATION_ID", "DEEP_LINK_PARAMETER_FACILITY_ID", "DEEP_LINK_PARAMETER_PARTY_SIZE", "DEEP_LINK_PARAMETER_VERSION", "DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER", "DEEP_LINK_COMPLETION_DEEP_LINK", "WDW_FACET_ID_WALK_UP_LIST", "DLR_FACET_ID_WALK_UP_LIST", "REQUEST_ID_ANDROID", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckInConstantsKt {

    @NotNull
    public static final String DEEP_LINK = "dining";

    @NotNull
    public static final String DEEP_LINK_COMPLETION_DEEP_LINK = "completionDeepLink";

    @NotNull
    public static final String DEEP_LINK_DASHBOARD_CHECK_IN = "dining/dashboard_check_in";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER = "confirmationNumber";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_FACILITY_ID = "facilityId";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_PARTY_SIZE = "partySize";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_RESERVATION_ID = "id";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_VERSION = "version";

    @NotNull
    public static final String DEEP_LINK_PODIUM = "dining/podium";

    @NotNull
    public static final String DEEP_LINK_RESERVATION_CHECK_IN = "dining/reservation_check_in";

    @NotNull
    public static final String DEEP_LINK_RESERVATION_DETAIL = "dining/reservation_detail";

    @NotNull
    public static final String DEEP_LINK_RESERVATION_WALK_UP_CANCEL = "dining/cancel_walk_up";

    @NotNull
    public static final String DEEP_LINK_RESERVATION_WALK_UP_LIST = "dining/walk_up_list";

    @NotNull
    public static final String DEEP_LINK_WALK_UP_WAIT_TIME = "dining/walk_up_wait_time";

    @NotNull
    public static final String DEFAULT_COUNTRY_CODE = "US";

    @NotNull
    public static final String DLR_FACET_ID_WALK_UP_LIST = "19602304";
    public static final int MAX_DISTANCE_METERS = 400;
    public static final int MAX_IDLE_DURATION_MINUTES = 15;
    public static final int MAX_WAIT_TIME_MINUTES = 60;
    public static final int MIN_WAIT_TIME_MINUTES = 5;
    public static final int NO_PARTY_SIZE = 0;

    @NotNull
    public static final String REGEX_DINE_PRICE_RANGE_SYMBOL = "\\$+\\s(?=\\()";

    @NotNull
    public static final String REGEX_SELECT_STRING_BETWEEN_PARENTHESIS = "\\([^\\)]*\\)";

    @NotNull
    public static final String REQUEST_ID_ANDROID = "-Android-";

    @NotNull
    public static final String SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM = "SyncFacilityManager";

    @NotNull
    public static final String S_LIST_2_PATTERN = "%d: %s";

    @NotNull
    public static final String TYPE_DINING = ";type=DINING";
    public static final int US_PHONE_NUMBER_LENGTH = 10;
    public static final int WALKUP_GEOFENCE_DEFAULT_DISTANCE_METERS = 100;

    @NotNull
    public static final String WDW_FACET_ID_WALK_UP_LIST = "19569082";
}
