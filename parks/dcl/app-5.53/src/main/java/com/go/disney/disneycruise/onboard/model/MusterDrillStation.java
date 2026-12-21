package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillStation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;", "", OnBoardMetricsAnalyticsConstants.MUSTER_STATION, "Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation$MusterStation;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation$MusterStation;)V", "getMusterStation", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation$MusterStation;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MusterStation", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MusterDrillStation {
    private final MusterStation musterStation;

    public static /* synthetic */ MusterDrillStation copy$default(MusterDrillStation musterDrillStation, MusterStation musterStation, int i, Object obj) {
        if ((i & 1) != 0) {
            musterStation = musterDrillStation.musterStation;
        }
        return musterDrillStation.copy(musterStation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MusterStation getMusterStation() {
        return this.musterStation;
    }

    public final MusterDrillStation copy(MusterStation musterStation) {
        return new MusterDrillStation(musterStation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MusterDrillStation) && Intrinsics.areEqual(this.musterStation, ((MusterDrillStation) other).musterStation);
    }

    public int hashCode() {
        MusterStation musterStation = this.musterStation;
        if (musterStation == null) {
            return 0;
        }
        return musterStation.hashCode();
    }

    public String toString() {
        return "MusterDrillStation(musterStation=" + this.musterStation + ")";
    }

    public MusterDrillStation(MusterStation musterStation) {
        this.musterStation = musterStation;
    }

    public final MusterStation getMusterStation() {
        return this.musterStation;
    }

    /* JADX INFO: compiled from: MusterDrillStation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation$MusterStation;", "", "stationCode", "", "<init>", "(Ljava/lang/String;)V", "getStationCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class MusterStation {
        private final String stationCode;

        public static /* synthetic */ MusterStation copy$default(MusterStation musterStation, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = musterStation.stationCode;
            }
            return musterStation.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStationCode() {
            return this.stationCode;
        }

        public final MusterStation copy(String stationCode) {
            return new MusterStation(stationCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MusterStation) && Intrinsics.areEqual(this.stationCode, ((MusterStation) other).stationCode);
        }

        public int hashCode() {
            String str = this.stationCode;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "MusterStation(stationCode=" + this.stationCode + ")";
        }

        public MusterStation(String str) {
            this.stationCode = str;
        }

        public final String getStationCode() {
            return this.stationCode;
        }
    }
}
