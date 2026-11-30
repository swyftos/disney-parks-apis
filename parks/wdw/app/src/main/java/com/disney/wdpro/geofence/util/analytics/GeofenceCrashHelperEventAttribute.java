package com.disney.wdpro.geofence.util.analytics;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/geofence/util/analytics/GeofenceCrashHelperEventAttribute;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "GEOFENCE_LIST_SIZE", "GEOFENCE_LIST_IDS", "GEOFENCE_GROUP_ID", "GEOFENCE_INTERNAL_ID", "GEOFENCE_CALLBACK_ERROR_STATUS_CODE", "GEOFENCE_RUNNING_GEOFENCES_IDS", "GEOFENCE_VALID_GEOFENCES_IDS", "geofence-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GeofenceCrashHelperEventAttribute {
    GEOFENCE_LIST_SIZE,
    GEOFENCE_LIST_IDS,
    GEOFENCE_GROUP_ID,
    GEOFENCE_INTERNAL_ID,
    GEOFENCE_CALLBACK_ERROR_STATUS_CODE,
    GEOFENCE_RUNNING_GEOFENCES_IDS,
    GEOFENCE_VALID_GEOFENCES_IDS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<GeofenceCrashHelperEventAttribute> getEntries() {
        return $ENTRIES;
    }
}
