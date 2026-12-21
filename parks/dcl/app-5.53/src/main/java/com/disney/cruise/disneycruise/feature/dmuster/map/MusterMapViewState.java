package com.disney.cruise.disneycruise.feature.dmuster.map;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterMapViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "", "<init>", "()V", "MapPageHide", "MapLoaded", "MapLoading", "MapError", "Success", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapError;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoaded;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoading;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapPageHide;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$Success;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class MusterMapViewState {
    public /* synthetic */ MusterMapViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MusterMapViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapPageHide;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MapPageHide extends MusterMapViewState {
        public static final MapPageHide INSTANCE = new MapPageHide();

        private MapPageHide() {
            super(null);
        }
    }

    private MusterMapViewState() {
    }

    /* JADX INFO: compiled from: MusterMapViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoaded;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MapLoaded extends MusterMapViewState {
        public static final MapLoaded INSTANCE = new MapLoaded();

        private MapLoaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MusterMapViewState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoading;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "", "mapUrl", "mapContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMapUrl", "getMapContentDescription", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class MapLoading extends MusterMapViewState {
        private final String mapContentDescription;
        private final String mapUrl;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapLoading)) {
                return false;
            }
            MapLoading mapLoading = (MapLoading) other;
            return Intrinsics.areEqual(this.mapUrl, mapLoading.mapUrl) && Intrinsics.areEqual(this.mapContentDescription, mapLoading.mapContentDescription);
        }

        public int hashCode() {
            int iHashCode = this.mapUrl.hashCode() * 31;
            String str = this.mapContentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "MapLoading(mapUrl=" + this.mapUrl + ", mapContentDescription=" + this.mapContentDescription + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapLoading(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "mapUrl");
            this.mapUrl = str;
            this.mapContentDescription = str2;
        }

        public final String getMapContentDescription() {
            return this.mapContentDescription;
        }

        public final String getMapUrl() {
            return this.mapUrl;
        }
    }

    /* JADX INFO: compiled from: MusterMapViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapError;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "checkInFlow", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "getCheckInFlow", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class MapError extends MusterMapViewState {
        private final CheckInFlow checkInFlow;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapError) && Intrinsics.areEqual(this.checkInFlow, ((MapError) other).checkInFlow);
        }

        public int hashCode() {
            return this.checkInFlow.hashCode();
        }

        public String toString() {
            return "MapError(checkInFlow=" + this.checkInFlow + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapError(CheckInFlow checkInFlow) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInFlow, "checkInFlow");
            this.checkInFlow = checkInFlow;
        }

        public final CheckInFlow getCheckInFlow() {
            return this.checkInFlow;
        }
    }

    /* JADX INFO: compiled from: MusterMapViewState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$Success;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "mapScreen", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "status", "<init>", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "getMapScreen", "()Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "getStatus", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success extends MusterMapViewState {
        private final CheckInFlow.MapScreen mapScreen;
        private final MusterDrillStatus status;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.mapScreen, success.mapScreen) && this.status == success.status;
        }

        public int hashCode() {
            return (this.mapScreen.hashCode() * 31) + this.status.hashCode();
        }

        public String toString() {
            return "Success(mapScreen=" + this.mapScreen + ", status=" + this.status + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(CheckInFlow.MapScreen mapScreen, MusterDrillStatus musterDrillStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(mapScreen, "mapScreen");
            Intrinsics.checkNotNullParameter(musterDrillStatus, "status");
            this.mapScreen = mapScreen;
            this.status = musterDrillStatus;
        }

        public final CheckInFlow.MapScreen getMapScreen() {
            return this.mapScreen;
        }

        public final MusterDrillStatus getStatus() {
            return this.status;
        }
    }
}
