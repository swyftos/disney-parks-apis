package com.disney.wdpro.locationservices.location_regions.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"EVENT_TYPE_EVENTS", C4Constants.LogDomain.DEFAULT, "LOCATION_SERVICES_EVENT", "ON_ENTER_REGION", "ON_EXIT_REGION", "TYPE", "MESSAGE", "LS_UPDATE_GEOFENCE", "LS_ENCLOSED_REGIONS_UPDATE", "LS_ENTERED_REGION", "LS_EXIT_REGION", "LS_USER_NOT_LOGGED", "LS_LOG_ANONYMOUS", "LS_REGION_TRACKING", "LS_LOCATION_PERMISSION", "LS_TRACKING_STARTED", "NEWRELIC_EVENT_URL", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LSEventsConstantsKt {
    public static final String EVENT_TYPE_EVENTS = "Mobile_LocationServices";
    public static final String LOCATION_SERVICES_EVENT = "LocationServices";
    public static final String LS_ENCLOSED_REGIONS_UPDATE = "Enclosed regions update";
    public static final String LS_ENTERED_REGION = "User entered in region";
    public static final String LS_EXIT_REGION = "User exit in region";
    public static final String LS_LOCATION_PERMISSION = "Location permission granted";
    public static final String LS_LOG_ANONYMOUS = "Log anonymous enabled";
    public static final String LS_REGION_TRACKING = "Location regions tracking enabled";
    public static final String LS_TRACKING_STARTED = "Location tracking started";
    public static final String LS_UPDATE_GEOFENCE = "Update geofence";
    public static final String LS_USER_NOT_LOGGED = "User isn't logged";
    public static final String MESSAGE = "Message";
    public static final String NEWRELIC_EVENT_URL = "https://insights-collector.newrelic.com/v1/accounts/786801/events";
    public static final String ON_ENTER_REGION = "On entered region";
    public static final String ON_EXIT_REGION = "On exit region";
    public static final String TYPE = "Type";
}
