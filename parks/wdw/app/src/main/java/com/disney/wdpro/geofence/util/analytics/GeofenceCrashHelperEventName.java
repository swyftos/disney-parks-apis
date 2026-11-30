package com.disney.wdpro.geofence.util.analytics;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/geofence/util/analytics/GeofenceCrashHelperEventName;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "GEOFENCES_REGISTER", "GEOFENCES_REMOVE", "GEOFENCES_ADD_FROM_LOCATION_ACTION", "GEOFENCES_REMOVE_FROM_LOCATION_ACTION", "GEOFENCE_REMOVE_GROUP", "GEOFENCE_SAVE_GEOFENCES_BY_GROUP", "GEOFENCE_ADD_RUNNING_GEOFENCES", "GEOFENCE_REMOVE_RUNNING_GEOFENCES", "geofence-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GeofenceCrashHelperEventName {
    GEOFENCES_REGISTER,
    GEOFENCES_REMOVE,
    GEOFENCES_ADD_FROM_LOCATION_ACTION,
    GEOFENCES_REMOVE_FROM_LOCATION_ACTION,
    GEOFENCE_REMOVE_GROUP,
    GEOFENCE_SAVE_GEOFENCES_BY_GROUP,
    GEOFENCE_ADD_RUNNING_GEOFENCES,
    GEOFENCE_REMOVE_RUNNING_GEOFENCES;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<GeofenceCrashHelperEventName> getEntries() {
        return $ENTRIES;
    }
}
