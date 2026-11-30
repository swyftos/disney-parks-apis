package com.disney.wdpro.dinecheckin.services.checkin.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"PATH_V1_DESTINATIONS", "", "PATH_V2_DESTINATIONS", "PATH_v3_DESTINATIONS", "PATH_V1", "PATH_RESTAURANTS", "PATH_RESERVATIONS", "PATH_SETTINGS", "PATH_CHECK_IN", "PATH_WAIT_TIMES", "PATH_GUESTS", "PATH_WALK_UP_RESERVATIONS", "PATH_CANCEL", "FLOW_ENTRY_HEADER_KEY", "REQUESTER_ID_HEADER_KEY", "NEW_RELIC_SESSION_ID_HEADER_KEY", "QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS", "QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION", "QUERY_PARAM_PARTY_SIZE", "QUERY_PARAM_ACTIVE_ONLY", "QUERY_PARAM_CONFLICTING_RESERVATION_ID", "QUERY_PARAM_RESERVATION_DATE_TIME", "BODY_RESERVATION_ID", "PROPERTY_RESERVATION_DETAILS", "PROPERTY_PARTY_MIX", "PROPERTY_ADULT", "PROPERTY_CHILD", "PROPERTY_INFANT", "PROPERTY_CONTACT_INFO", "PROPERTY_PHONE_NUMBER", "PROPERTY_PHONE_NUMBER_FORMATTED", "PROPERTY_US_PHONE_NUMBER", "PROPERTY_SEND_TEXT_MESSAGE", "PROPERTY_FIRST_NAME", "PROPERTY_LAST_NAME", "PROPERTY_SWID", "PROPERTY_SECTION", "PROPERTY_TITLE", "PROPERTY_SELECTIONS", "PROPERTY_QUESTIONNAIRE_SELECTIONS", "PROPERTY_CODE", "PROPERTY_COUNT", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckInServiceConstantsKt {

    @NotNull
    public static final String BODY_RESERVATION_ID = "reservationId";

    @NotNull
    public static final String FLOW_ENTRY_HEADER_KEY = "x-disney-internal-ui-flow";

    @NotNull
    public static final String NEW_RELIC_SESSION_ID_HEADER_KEY = "x-disney-internal-new-relic-session-id";

    @NotNull
    public static final String PATH_CANCEL = "cancel";

    @NotNull
    public static final String PATH_CHECK_IN = "checkin";

    @NotNull
    public static final String PATH_GUESTS = "guests";

    @NotNull
    public static final String PATH_RESERVATIONS = "reservations";

    @NotNull
    public static final String PATH_RESTAURANTS = "restaurants";

    @NotNull
    public static final String PATH_SETTINGS = "settings";

    @NotNull
    public static final String PATH_V1 = "svc/api/v1";

    @NotNull
    public static final String PATH_V1_DESTINATIONS = "svc/api/v1/destinations";

    @NotNull
    public static final String PATH_V2_DESTINATIONS = "svc/api/v2/destinations";

    @NotNull
    public static final String PATH_WAIT_TIMES = "wait-times";

    @NotNull
    public static final String PATH_WALK_UP_RESERVATIONS = "walkup-reservations";

    @NotNull
    public static final String PATH_v3_DESTINATIONS = "svc/api/v3/destinations";

    @NotNull
    public static final String PROPERTY_ADULT = "adult";

    @NotNull
    public static final String PROPERTY_CHILD = "child";

    @NotNull
    public static final String PROPERTY_CODE = "code";

    @NotNull
    public static final String PROPERTY_CONTACT_INFO = "contactInfo";

    @NotNull
    public static final String PROPERTY_COUNT = "count";

    @NotNull
    public static final String PROPERTY_FIRST_NAME = "firstName";

    @NotNull
    public static final String PROPERTY_INFANT = "infant";

    @NotNull
    public static final String PROPERTY_LAST_NAME = "lastName";

    @NotNull
    public static final String PROPERTY_PARTY_MIX = "partyMix";

    @NotNull
    public static final String PROPERTY_PHONE_NUMBER = "phoneNumber";

    @NotNull
    public static final String PROPERTY_PHONE_NUMBER_FORMATTED = "formattedPhoneNumber";

    @NotNull
    public static final String PROPERTY_QUESTIONNAIRE_SELECTIONS = "questionnaireSelections";

    @NotNull
    public static final String PROPERTY_RESERVATION_DETAILS = "reservationDetails";

    @NotNull
    public static final String PROPERTY_SECTION = "section";

    @NotNull
    public static final String PROPERTY_SELECTIONS = "selections";

    @NotNull
    public static final String PROPERTY_SEND_TEXT_MESSAGE = "sendTextMessage";

    @NotNull
    public static final String PROPERTY_SWID = "swid";

    @NotNull
    public static final String PROPERTY_TITLE = "title";

    @NotNull
    public static final String PROPERTY_US_PHONE_NUMBER = "usPhoneNumber";

    @NotNull
    public static final String QUERY_PARAM_ACTIVE_ONLY = "active-only";

    @NotNull
    public static final String QUERY_PARAM_CONFLICTING_RESERVATION_ID = "conflicting-reservation-number";

    @NotNull
    public static final String QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION = "checkForAffiliation";

    @NotNull
    public static final String QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS = "includeWaitTimesSettings";

    @NotNull
    public static final String QUERY_PARAM_PARTY_SIZE = "partySize";

    @NotNull
    public static final String QUERY_PARAM_RESERVATION_DATE_TIME = "reservationDate";

    @NotNull
    public static final String REQUESTER_ID_HEADER_KEY = "x-disney-internal-requester-id";
}
