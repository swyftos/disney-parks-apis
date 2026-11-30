package com.disney.wdpro.locationservices.location_core.data.storage;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "ENTER", "EXIT", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum GeofenceEventType {
    UNKNOWN(-1),
    ENTER(0),
    EXIT(1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0004¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "from", "Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;", "value", C4Constants.LogDomain.DEFAULT, "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLastSavedGeofencePrefs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LastSavedGeofencePrefs.kt\ncom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,59:1\n1400#2,2:60\n*S KotlinDebug\n*F\n+ 1 LastSavedGeofencePrefs.kt\ncom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType$Companion\n*L\n14#1:60,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final GeofenceEventType from(int value) {
            for (GeofenceEventType geofenceEventType : GeofenceEventType.values()) {
                if (geofenceEventType.getValue() == value) {
                    if (geofenceEventType == null) {
                        return GeofenceEventType.UNKNOWN;
                    }
                    return geofenceEventType;
                }
            }
            geofenceEventType = null;
            if (geofenceEventType == null) {
                return GeofenceEventType.UNKNOWN;
            }
            return geofenceEventType;
        }

        private Companion() {
        }
    }

    GeofenceEventType(int i) {
        this.value = i;
    }

    public static EnumEntries<GeofenceEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
