package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u001f !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "ACTIVITY", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "DAS", "FDS", "RDS", "DINING", "FAST_PASS", MyPlansDScribeConstants.EXPERIENCE_ACCESS, "NON_BOOKABLE", "PERSONAL_SCHEDULE", "RESORT", "LRT", MyPlansDScribeConstants.GENIE, CardConfig.Type.WATER_PARK_EXTRA, "STANDARD", "NON_STANDARD", "ATTRACTION", "QUICK_SERVICE", "TRUNCATED", MyPlansDScribeConstants.EXTRA, MyPlansDScribeConstants.FLEX, "PARK_PASS", "PARK_PASS_TO_CLOSE", "PARK_PASS_FROM_OPEN", "PARK_PASS_OTHER", MyPlansDScribeConstants.PARTY_ONBOARDED, MyPlansDScribeConstants.PARTY_NOT_ONBOARDED, "MyPlansCardCTA", "DashboardCardConfigValues", "DashboardCardCTAValues", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansDScribeConstants {

    @NotNull
    public static final String ACTIVITY = "ACTIVITY";

    @NotNull
    public static final String ATTRACTION = "ATTRACTION";

    @NotNull
    public static final String DAS = "DAS";

    @NotNull
    public static final String DINING = "DINING";

    @NotNull
    public static final String EXPERIENCE_ACCESS = "EXPERIENCE_ACCESS";

    @NotNull
    public static final String EXTRA = "EXTRA";

    @NotNull
    public static final String FAST_PASS = "FASTPASS";

    @NotNull
    public static final String FDS = "FDS";

    @NotNull
    public static final String FLEX = "FLEX";

    @NotNull
    public static final String GENIE = "GENIE";

    @NotNull
    public static final MyPlansDScribeConstants INSTANCE = new MyPlansDScribeConstants();

    @NotNull
    public static final String LRT = "LRT";

    @NotNull
    public static final String NON_BOOKABLE = "NON_BOOKABLE";

    @NotNull
    public static final String NON_STANDARD = "NON_STANDARD";

    @NotNull
    public static final String PARK_PASS = "PARK_PASS";

    @NotNull
    public static final String PARK_PASS_FROM_OPEN = "PARK_PASS_FROM_OPEN";

    @NotNull
    public static final String PARK_PASS_OTHER = "PARK_PASS_OTHER";

    @NotNull
    public static final String PARK_PASS_TO_CLOSE = "PARK_PASS_TO_CLOSE";

    @NotNull
    public static final String PARTY_NOT_ONBOARDED = "PARTY_NOT_ONBOARDED";

    @NotNull
    public static final String PARTY_ONBOARDED = "PARTY_ONBOARDED";

    @NotNull
    public static final String PERSONAL_SCHEDULE = "PERSONAL_SCHEDULE";

    @NotNull
    public static final String QUICK_SERVICE = "QUICK_SERVICE";

    @NotNull
    public static final String RDS = "RDS";

    @NotNull
    public static final String RESORT = "RESORT";

    @NotNull
    public static final String STANDARD = "STANDARD";

    @NotNull
    public static final String TRUNCATED = "TRUNCATED";

    @NotNull
    public static final String WATER_PARK_EXTRA = "WATER-PARK-EXTRA";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$DashboardCardCTAValues;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Value", "PrimaryCTAAction", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DashboardCardCTAValues {

        @NotNull
        public static final DashboardCardCTAValues INSTANCE = new DashboardCardCTAValues();

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$DashboardCardCTAValues$PrimaryCTAAction;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "NONE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "OLCI", "UNLOCK_DOOR", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PrimaryCTAAction {

            @NotNull
            public static final PrimaryCTAAction INSTANCE = new PrimaryCTAAction();

            @NotNull
            public static final String NONE = "NONE";

            @NotNull
            public static final String OLCI = "OLCI";

            @NotNull
            public static final String UNLOCK_DOOR = "UNLOCK_DOOR";

            private PrimaryCTAAction() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$DashboardCardCTAValues$Value;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", Value.DASHBOARD_RESORT_OLCI_UNAVAILABLE, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, Value.DASHBOARD_RESORT_OLCI_ELIGIBLE, Value.DASHBOARD_RESORT_OLCI_COMPLETE, Value.DASHBOARD_RESORT_ROOM_ASSIGNED, Value.DASHBOARD_RESORT_ROOM_READY_DAY_OF_ARRIVAL, Value.DASHBOARD_RESORT_ROOM_READY, Value.DASHBOARD_RESORT_OLCO_ELIGIBLE, Value.DASHBOARD_RESORT_CHECKED_OUT, Value.DASHBOARD_RESORT_UNKNOWN, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Value {

            @NotNull
            public static final String DASHBOARD_RESORT_CHECKED_OUT = "DASHBOARD_RESORT_CHECKED_OUT";

            @NotNull
            public static final String DASHBOARD_RESORT_OLCI_COMPLETE = "DASHBOARD_RESORT_OLCI_COMPLETE";

            @NotNull
            public static final String DASHBOARD_RESORT_OLCI_ELIGIBLE = "DASHBOARD_RESORT_OLCI_ELIGIBLE";

            @NotNull
            public static final String DASHBOARD_RESORT_OLCI_UNAVAILABLE = "DASHBOARD_RESORT_OLCI_UNAVAILABLE";

            @NotNull
            public static final String DASHBOARD_RESORT_OLCO_ELIGIBLE = "DASHBOARD_RESORT_OLCO_ELIGIBLE";

            @NotNull
            public static final String DASHBOARD_RESORT_ROOM_ASSIGNED = "DASHBOARD_RESORT_ROOM_ASSIGNED";

            @NotNull
            public static final String DASHBOARD_RESORT_ROOM_READY = "DASHBOARD_RESORT_ROOM_READY";

            @NotNull
            public static final String DASHBOARD_RESORT_ROOM_READY_DAY_OF_ARRIVAL = "DASHBOARD_RESORT_ROOM_READY_DAY_OF_ARRIVAL";

            @NotNull
            public static final String DASHBOARD_RESORT_UNKNOWN = "DASHBOARD_RESORT_UNKNOWN";

            @NotNull
            public static final Value INSTANCE = new Value();

            private Value() {
            }
        }

        private DashboardCardCTAValues() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$DashboardCardConfigValues;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", LSEventsConstantsKt.TYPE, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DashboardCardConfigValues {

        @NotNull
        public static final DashboardCardConfigValues INSTANCE = new DashboardCardConfigValues();

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$DashboardCardConfigValues$Type;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "RESORT", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Type {

            @NotNull
            public static final Type INSTANCE = new Type();

            @NotNull
            public static final String RESORT = "RESORT";

            private Type() {
            }
        }

        private DashboardCardConfigValues() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$MyPlansCardCTA;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Value", "PrimaryCtaTitle", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MyPlansCardCTA {

        @NotNull
        public static final MyPlansCardCTA INSTANCE = new MyPlansCardCTA();

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$MyPlansCardCTA$PrimaryCtaTitle;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "OLCI", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "NONE", "UNLOCK_DOOR", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PrimaryCtaTitle {

            @NotNull
            public static final PrimaryCtaTitle INSTANCE = new PrimaryCtaTitle();

            @NotNull
            public static final String NONE = "NONE";

            @NotNull
            public static final String OLCI = "OLCI";

            @NotNull
            public static final String UNLOCK_DOOR = "UNLOCK_DOOR";

            private PrimaryCtaTitle() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDScribeConstants$MyPlansCardCTA$Value;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", Value.RESORT_OLCI_UNAVAILABLE, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, Value.RESORT_OLCI_ELIGIBLE, Value.RESORT_OLCI_COMPLETE, Value.RESORT_ROOM_ASSIGNED, Value.RESORT_ROOM_READY_DAY_OF_ARRIVAL, Value.RESORT_ROOM_READY, Value.RESORT_OLCO_ELIGIBLE, Value.RESORT_CHECKED_OUT, Value.RESORT_UNKNOWN, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Value {

            @NotNull
            public static final Value INSTANCE = new Value();

            @NotNull
            public static final String RESORT_CHECKED_OUT = "RESORT_CHECKED_OUT";

            @NotNull
            public static final String RESORT_OLCI_COMPLETE = "RESORT_OLCI_COMPLETE";

            @NotNull
            public static final String RESORT_OLCI_ELIGIBLE = "RESORT_OLCI_ELIGIBLE";

            @NotNull
            public static final String RESORT_OLCI_UNAVAILABLE = "RESORT_OLCI_UNAVAILABLE";

            @NotNull
            public static final String RESORT_OLCO_ELIGIBLE = "RESORT_OLCO_ELIGIBLE";

            @NotNull
            public static final String RESORT_ROOM_ASSIGNED = "RESORT_ROOM_ASSIGNED";

            @NotNull
            public static final String RESORT_ROOM_READY = "RESORT_ROOM_READY";

            @NotNull
            public static final String RESORT_ROOM_READY_DAY_OF_ARRIVAL = "RESORT_ROOM_READY_DAY_OF_ARRIVAL";

            @NotNull
            public static final String RESORT_UNKNOWN = "RESORT_UNKNOWN";

            private Value() {
            }
        }

        private MyPlansCardCTA() {
        }
    }

    private MyPlansDScribeConstants() {
    }
}
