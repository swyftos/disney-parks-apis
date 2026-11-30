package com.disney.wdpro.service.business;

import com.disney.wdpro.sag.data.service.metadata.payment.model.ShippingInfo;
import com.disney.wdpro.service.model.Phone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants;", "", "UrlParams", "Parks", "JsonKeys", "Header", "Analytics", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface APIConstants {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants$Analytics;", "", "<init>", "()V", "LINK_CATEGORY", "", "LINK_CATEGORY_GLOBAL", "ACTION_AFFILIATIONS", "AFFILIATIONS", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Analytics {

        @NotNull
        public static final String ACTION_AFFILIATIONS = "Affiliations";

        @NotNull
        public static final String AFFILIATIONS = "affiliations";

        @NotNull
        public static final Analytics INSTANCE = new Analytics();

        @NotNull
        public static final String LINK_CATEGORY = "link.category";

        @NotNull
        public static final String LINK_CATEGORY_GLOBAL = "Global";

        private Analytics() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants$Header;", "", "<init>", "()V", "ONE_VIEW_ENV", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Header {

        @NotNull
        public static final Header INSTANCE = new Header();

        @NotNull
        public static final String ONE_VIEW_ENV = "X-Disney-Internal-Oneview-Env";

        private Header() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants$JsonKeys;", "", "<init>", "()V", "LINK_SELF", "", "HREF", "TYPE", "XPASS_TYPE", "DETAILS", "GUESTS", "PRIMARY_GUEST", "START_DATE_TIME", "END_DATE_TIME", "LOCATION", "DESCRIPTION", "NAME", "EMAIL", "ADDRESS", "ENTERPRISE_CONTENT_ID", "ENTERPRISE_CONTENT_TYPE", "ACCOMMODATION", "DINING_RESERVATION", "GUEST_ENTERED_ITEM", "NON_BOOKABLE_ITEM", "XPASS_ITEM", "SCHEDULED_ITEM_NAME", "SCHEDULED_ITEM_DESCRIPTION", "ENTERPRISE_CONTENT_NAME", "ENTERPRISE_CONTENT_DESCRIPTION", "ORDER_ITEMS", "ENTRIES", "ACCOUNT", "ADDRESSES", "CONFIRMATION_NUMBER", "PHONES", "AVATAR_ID", "FAVORITE_CHARACTER_ID", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JsonKeys {

        @NotNull
        public static final String ACCOMMODATION = "Accommodation";

        @NotNull
        public static final String ACCOUNT = "account";

        @NotNull
        public static final String ADDRESS = "address";

        @NotNull
        public static final String ADDRESSES = "addresses";

        @NotNull
        public static final String AVATAR_ID = "avatarId";

        @NotNull
        public static final String CONFIRMATION_NUMBER = "confirmationNumber";

        @NotNull
        public static final String DESCRIPTION = "description";

        @NotNull
        public static final String DETAILS = "details";

        @NotNull
        public static final String DINING_RESERVATION = "DiningReservation";

        @NotNull
        public static final String EMAIL = "email";

        @NotNull
        public static final String END_DATE_TIME = "endDateTime";

        @NotNull
        public static final String ENTERPRISE_CONTENT_DESCRIPTION = "enterpriseContentDescription";

        @NotNull
        public static final String ENTERPRISE_CONTENT_ID = "enterpriseContentId";

        @NotNull
        public static final String ENTERPRISE_CONTENT_NAME = "enterpriseContentName";

        @NotNull
        public static final String ENTERPRISE_CONTENT_TYPE = "enterpriseContentType";

        @NotNull
        public static final String ENTRIES = "entries";

        @NotNull
        public static final String FAVORITE_CHARACTER_ID = "favoriteCharacterId";

        @NotNull
        public static final String GUESTS = "guests";

        @NotNull
        public static final String GUEST_ENTERED_ITEM = "guestEnteredItem";

        @NotNull
        public static final String HREF = "href";

        @NotNull
        public static final JsonKeys INSTANCE = new JsonKeys();

        @NotNull
        public static final String LINK_SELF = "self";

        @NotNull
        public static final String LOCATION = "location";

        @NotNull
        public static final String NAME = "name";

        @NotNull
        public static final String NON_BOOKABLE_ITEM = "nonBookableItem";

        @NotNull
        public static final String ORDER_ITEMS = "orderItems";

        @NotNull
        public static final String PHONES = "phones";

        @NotNull
        public static final String PRIMARY_GUEST = "primaryGuest";

        @NotNull
        public static final String SCHEDULED_ITEM_DESCRIPTION = "scheduledItemDescription";

        @NotNull
        public static final String SCHEDULED_ITEM_NAME = "scheduledItemName";

        @NotNull
        public static final String START_DATE_TIME = "startDateTime";

        @NotNull
        public static final String TYPE = "type";

        @NotNull
        public static final String XPASS_ITEM = "xpass";

        @NotNull
        public static final String XPASS_TYPE = "xpassType";

        private JsonKeys() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants$Parks;", "", "<init>", "()V", "DESTINATION_ID_WDW", "", "DESTINATION_ID_DLR", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Parks {

        @NotNull
        public static final String DESTINATION_ID_DLR = "80008297;entityType=destination";

        @NotNull
        public static final String DESTINATION_ID_WDW = "80007798;entityType=destination";

        @NotNull
        public static final Parks INSTANCE = new Parks();

        private Parks() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b<\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/disney/wdpro/service/business/APIConstants$UrlParams;", "", "<init>", "()V", "GUEST_ID_TYPE", "", "GUEST_ID_VALUES", "GUEST_ID_VALUE", "LOCAL_START_DATE", "LOCAL_END_DATE", "GUEST_ROLE", "ITINERARY_TYPE", "URL", "SITE", "IGNORE_MISSING_LINKS", "EXPAND", "ITEM_LIMIT", "FIELDS", "FILTERS", "OFFER", "OFFER_SET_ID", "DESTINATION_ID", "SWID", "RESERVATION_ID", "ACCEPTED_TERMS_AND_CONDITIONS_ID", "EMAIL", "CONFIRM_EMAIL", "AGENT_EMAIL", "AGENT_CONFIRM_EMAIL", "CONTACT_ME", "DO_ASYNC", "EFFORT_CODE", "ALLERGIES", "ACCESSIBILITY_REQUESTS", "PAYMENT", "DATE", "XID", "GID", "XPID", ShippingInfo.LOCATION_PARK, "PREF", "ATTRIBUTES", "START_DATE", "END_DATE", "CHARGE_ACCOUNTS", "CHARGE_ACCOUNT_ID", "LINE1", "LINE2", "CITY", "STATE_PROVINCE", "POSTAL_CODE", "COUNTRY_CODE", "GRANT_TYPE", "CLIENT_ID", "ASSERTION_TYPE", "DESTINATION", "JWT_CLAIMS", UrlParams.WDW, UrlParams.DLR, UrlParams.DCL, UrlParams.ALL, "EXPAND_ALLOW_PARTICIAL_SUCCESS", "REGION", "AVATAR", Phone.TYPE_MOBILE, "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UrlParams {

        @NotNull
        public static final String ACCEPTED_TERMS_AND_CONDITIONS_ID = "acceptedTermsAndConditionsId";

        @NotNull
        public static final String ACCESSIBILITY_REQUESTS = "accessibilityRequests";

        @NotNull
        public static final String AGENT_CONFIRM_EMAIL = "agentConfirmEmail";

        @NotNull
        public static final String AGENT_EMAIL = "agentEmail";

        @NotNull
        public static final String ALL = "ALL";

        @NotNull
        public static final String ALLERGIES = "allergies";

        @NotNull
        public static final String ASSERTION_TYPE = "assertion_type";

        @NotNull
        public static final String ATTRIBUTES = "attributes";

        @NotNull
        public static final String AVATAR = "Avatar";

        @NotNull
        public static final String CHARGE_ACCOUNTS = "charge-accounts";

        @NotNull
        public static final String CHARGE_ACCOUNT_ID = "charge-account-Id";

        @NotNull
        public static final String CITY = "city";

        @NotNull
        public static final String CLIENT_ID = "client_id";

        @NotNull
        public static final String CONFIRM_EMAIL = "confirmEmail";

        @NotNull
        public static final String CONTACT_ME = "contactMe";

        @NotNull
        public static final String COUNTRY_CODE = "country-code";

        @NotNull
        public static final String DATE = "date";

        @NotNull
        public static final String DCL = "DCL";

        @NotNull
        public static final String DESTINATION = "destination";

        @NotNull
        public static final String DESTINATION_ID = "destinationId";

        @NotNull
        public static final String DLR = "DLR";

        @NotNull
        public static final String DO_ASYNC = "doAsync";

        @NotNull
        public static final String EFFORT_CODE = "effortCode";

        @NotNull
        public static final String EMAIL = "email";

        @NotNull
        public static final String END_DATE = "end-date";

        @NotNull
        public static final String EXPAND = "expand";

        @NotNull
        public static final String EXPAND_ALLOW_PARTICIAL_SUCCESS = "expandAllowPartialSuccess";

        @NotNull
        public static final String FIELDS = "fields";

        @NotNull
        public static final String FILTERS = "filters";

        @NotNull
        public static final String GID = "gid";

        @NotNull
        public static final String GRANT_TYPE = "grant_type";

        @NotNull
        public static final String GUEST_ID_TYPE = "guest-id-type";

        @NotNull
        public static final String GUEST_ID_VALUE = "guest-id-value";

        @NotNull
        public static final String GUEST_ID_VALUES = "guest-id-values";

        @NotNull
        public static final String GUEST_ROLE = "guest-role";

        @NotNull
        public static final String IGNORE_MISSING_LINKS = "ignoreMissingLinks";

        @NotNull
        public static final UrlParams INSTANCE = new UrlParams();

        @NotNull
        public static final String ITEM_LIMIT = "item-limit";

        @NotNull
        public static final String ITINERARY_TYPE = "itinerary-item-type";

        @NotNull
        public static final String JWT_CLAIMS = "jwtClaims";

        @NotNull
        public static final String LINE1 = "line1";

        @NotNull
        public static final String LINE2 = "line2";

        @NotNull
        public static final String LOCAL_END_DATE = "local-end-date";

        @NotNull
        public static final String LOCAL_START_DATE = "local-start-date";

        @NotNull
        public static final String MOBILE = "mobile";

        @NotNull
        public static final String OFFER = "offer";

        @NotNull
        public static final String OFFER_SET_ID = "offerSetId";

        @NotNull
        public static final String PARK = "park";

        @NotNull
        public static final String PAYMENT = "payment";

        @NotNull
        public static final String POSTAL_CODE = "postal-code";

        @NotNull
        public static final String PREF = "pref";

        @NotNull
        public static final String REGION = "region";

        @NotNull
        public static final String RESERVATION_ID = "reservationId";

        @NotNull
        public static final String SITE = "site";

        @NotNull
        public static final String START_DATE = "start-date";

        @NotNull
        public static final String STATE_PROVINCE = "state-province";

        @NotNull
        public static final String SWID = "swid";

        @NotNull
        public static final String URL = "url";

        @NotNull
        public static final String WDW = "WDW";

        @NotNull
        public static final String XID = "xid";

        @NotNull
        public static final String XPID = "xpid";

        private UrlParams() {
        }
    }
}
