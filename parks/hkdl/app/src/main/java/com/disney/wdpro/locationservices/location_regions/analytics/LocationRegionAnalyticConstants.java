package com.disney.wdpro.locationservices.location_regions.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "EVENT_TYPE", C4Constants.LogDomain.DEFAULT, "getEVENT_TYPE", "()Ljava/lang/String;", "Events", "Attributes", "Values", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationRegionAnalyticConstants {
    public static final LocationRegionAnalyticConstants INSTANCE = new LocationRegionAnalyticConstants();
    private static final String EVENT_TYPE = "LocationServicesPerformance";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Attributes;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LOCATION_PERMISSION_STATUS", C4Constants.LogDomain.DEFAULT, "getLOCATION_PERMISSION_STATUS", "()Ljava/lang/String;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Attributes {
        public static final Attributes INSTANCE = new Attributes();
        private static final String LOCATION_PERMISSION_STATUS = "LOCATION_PERMISSION_STATUS";

        private Attributes() {
        }

        public final String getLOCATION_PERMISSION_STATUS() {
            return LOCATION_PERMISSION_STATUS;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Events;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LOCATION_SERVICES_STARTED", C4Constants.LogDomain.DEFAULT, "getLOCATION_SERVICES_STARTED", "()Ljava/lang/String;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Events {
        public static final Events INSTANCE = new Events();
        private static final String LOCATION_SERVICES_STARTED = "LOCATION_SERVICES_STARTED";

        private Events() {
        }

        public final String getLOCATION_SERVICES_STARTED() {
            return LOCATION_SERVICES_STARTED;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "PermissionStatus", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Values {
        public static final Values INSTANCE = new Values();

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "NO_PERMISSIONS", "FOREGROUND_ONLY", "ALWAYS", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public enum PermissionStatus {
            NO_PERMISSIONS,
            FOREGROUND_ONLY,
            ALWAYS;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<PermissionStatus> getEntries() {
                return $ENTRIES;
            }
        }

        private Values() {
        }
    }

    private LocationRegionAnalyticConstants() {
    }

    public final String getEVENT_TYPE() {
        return EVENT_TYPE;
    }
}
