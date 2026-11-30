package com.disney.wdpro.geofence.util.analytics;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.geofence.location.LocationAction;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001bJA\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e¢\u0006\u0004\b&\u0010%J%\u0010'\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001e¢\u0006\u0004\b'\u0010%J#\u0010(\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0004\b(\u0010%J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u0019\u0010.\u001a\u00020\u000e2\n\u0010-\u001a\u00060+j\u0002`,¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/geofence/util/analytics/GeofenceCrashHelper;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/config/Vendomatic;)V", "Lcom/disney/wdpro/geofence/util/analytics/GeofenceCrashHelperEventType;", f.KEY_TRACK_EVENT_TYPE, ResidentOffersDataFactory.EMPTY_STRING, "eventName", ResidentOffersDataFactory.EMPTY_STRING, "attributes", ResidentOffersDataFactory.EMPTY_STRING, "recordCustomEvent", "(Lcom/disney/wdpro/geofence/util/analytics/GeofenceCrashHelperEventType;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/geofence/location/LocationAction;", "locationAction", "recordGeofenceEventFromLocationAction", "(Lcom/disney/wdpro/geofence/location/LocationAction;)V", ResidentOffersDataFactory.EMPTY_STRING, "statusCode", "recordGeofencingApiCallbackError", "(I)V", "groupId", "recordGeofenceGroupIdRetrievalErrorEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "internalId", "recordGeofenceByInternalIdRetrievalErrorEvent", ResidentOffersDataFactory.EMPTY_STRING, "runningGeofenceIds", "geofenceIds", "validGeofenceIds", "recordGeofenceManagerRegisterGeofencesEvent", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "recordGeofenceManagerRemoveGeofencesEvent", "(Ljava/lang/String;Ljava/util/List;)V", "recordAddRunningGeofencesEvent", "recordRemoveRunningGeofencesEvent", "recordSaveGeofencesByGroupIdEvent", "recordRemoveGroupIdEvent", "(Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "recordHandledException", "(Ljava/lang/Exception;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/config/Vendomatic;", "geofence-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeofenceCrashHelper {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final Vendomatic vendomatic;

    @Inject
    public GeofenceCrashHelper(@NotNull o oVar, @NotNull Vendomatic vendomatic) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
        this.crashHelper = oVar;
        this.vendomatic = vendomatic;
    }

    private final void recordCustomEvent(GeofenceCrashHelperEventType eventType, String eventName, Map<String, ? extends Object> attributes) {
        if (this.vendomatic.isMobileOrderCrashHelperCustomEventsEnabled()) {
            this.crashHelper.recordCustomEvent(eventType.name(), eventName, attributes);
        }
    }

    public final void recordAddRunningGeofencesEvent(@NotNull String groupId, @Nullable List<String> geofenceIds) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (geofenceIds != null) {
            linkedHashMap.put("GEOFENCE_RUNNING_GEOFENCES_IDS", CollectionsKt.joinToString$default(geofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE, "GEOFENCE_ADD_RUNNING_GEOFENCES", linkedHashMap);
    }

    public final void recordGeofenceByInternalIdRetrievalErrorEvent(@NotNull String internalId, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(internalId, "internalId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("GEOFENCE_INTERNAL_ID", internalId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE_INTERNAL_ID_ERROR, eventName, linkedHashMap);
    }

    public final void recordGeofenceEventFromLocationAction(@Nullable LocationAction locationAction) {
        Pair pair;
        if (locationAction == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Geofence> geofences = locationAction.getGeofences();
        if (geofences != null) {
            linkedHashMap.put("GEOFENCE_LIST_SIZE", Integer.valueOf(geofences.size()));
        }
        List<String> ids = locationAction.getIds();
        if (ids != null) {
            linkedHashMap.put("GEOFENCE_LIST_IDS", CollectionsKt.joinToString$default(ids, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            linkedHashMap.put("GEOFENCE_LIST_SIZE", Integer.valueOf(ids.size()));
        }
        int locationActionMethod = locationAction.getLocationActionMethod();
        if (locationActionMethod != 0) {
            pair = locationActionMethod != 1 ? null : TuplesKt.to(GeofenceCrashHelperEventType.GEOFENCES_REMOVE, "GEOFENCES_REMOVE_FROM_LOCATION_ACTION");
        } else {
            pair = TuplesKt.to(GeofenceCrashHelperEventType.GEOFENCES_ADD, "GEOFENCES_ADD_FROM_LOCATION_ACTION");
        }
        if (pair == null) {
            return;
        }
        recordCustomEvent((GeofenceCrashHelperEventType) pair.getFirst(), (String) pair.getSecond(), linkedHashMap);
    }

    public final void recordGeofenceGroupIdRetrievalErrorEvent(@NotNull String groupId, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE_GROUP_ID_NOT_FOUND, eventName, linkedHashMap);
    }

    public final void recordGeofenceManagerRegisterGeofencesEvent(@NotNull String groupId, @Nullable List<String> runningGeofenceIds, @NotNull List<String> geofenceIds, @NotNull List<String> validGeofenceIds) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(geofenceIds, "geofenceIds");
        Intrinsics.checkNotNullParameter(validGeofenceIds, "validGeofenceIds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (runningGeofenceIds != null) {
            linkedHashMap.put("GEOFENCE_RUNNING_GEOFENCES_IDS", CollectionsKt.joinToString$default(runningGeofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        linkedHashMap.put("GEOFENCE_LIST_IDS", CollectionsKt.joinToString$default(geofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        linkedHashMap.put("GEOFENCE_VALID_GEOFENCES_IDS", CollectionsKt.joinToString$default(validGeofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCES_ADD, "GEOFENCES_REGISTER", linkedHashMap);
    }

    public final void recordGeofenceManagerRemoveGeofencesEvent(@NotNull String groupId, @Nullable List<String> runningGeofenceIds) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (runningGeofenceIds != null) {
            linkedHashMap.put("GEOFENCE_RUNNING_GEOFENCES_IDS", CollectionsKt.joinToString$default(runningGeofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCES_REMOVE, "GEOFENCES_REMOVE", linkedHashMap);
    }

    public final void recordGeofencingApiCallbackError(int statusCode) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("GEOFENCE_CALLBACK_ERROR_STATUS_CODE", GeofenceStatusCodes.getStatusCodeString(statusCode));
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCING_API_CALLBACK_ERROR, "recordGeofencingApiCallbackError", linkedHashMap);
    }

    public final void recordHandledException(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (this.vendomatic.isMobileOrderCrashHelperCustomEventsEnabled()) {
            this.crashHelper.recordHandledException(exception);
        }
    }

    public final void recordRemoveGroupIdEvent(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE, "GEOFENCE_REMOVE_GROUP", linkedHashMap);
    }

    public final void recordRemoveRunningGeofencesEvent(@NotNull String groupId, @Nullable List<String> geofenceIds) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (geofenceIds != null) {
            linkedHashMap.put("GEOFENCE_RUNNING_GEOFENCES_IDS", CollectionsKt.joinToString$default(geofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE, "GEOFENCE_REMOVE_RUNNING_GEOFENCES", linkedHashMap);
    }

    public final void recordSaveGeofencesByGroupIdEvent(@NotNull String groupId, @NotNull List<String> geofenceIds) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(geofenceIds, "geofenceIds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("GEOFENCE_LIST_IDS", CollectionsKt.joinToString$default(geofenceIds, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        linkedHashMap.put("GEOFENCE_GROUP_ID", groupId);
        recordCustomEvent(GeofenceCrashHelperEventType.GEOFENCE_STORAGE, "GEOFENCE_SAVE_GEOFENCES_BY_GROUP", linkedHashMap);
    }
}
