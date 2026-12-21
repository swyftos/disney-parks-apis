package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PositionDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R&\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/PositionDetails;", "Ljava/io/Serializable;", "positionType", "", "positionNumber", "", "estimatedTimeRange", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getPositionType", "()Ljava/lang/String;", "setPositionType", "(Ljava/lang/String;)V", "getPositionNumber", "()Ljava/lang/Integer;", "setPositionNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getEstimatedTimeRange$annotations", "()V", "getEstimatedTimeRange", "setEstimatedTimeRange", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/go/disney/disneycruise/onboard/model/PositionDetails;", "equals", "", "other", "", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PositionDetails implements Serializable {
    private String estimatedTimeRange;
    private Integer positionNumber;
    private String positionType;

    public PositionDetails() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PositionDetails copy$default(PositionDetails positionDetails, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = positionDetails.positionType;
        }
        if ((i & 2) != 0) {
            num = positionDetails.positionNumber;
        }
        if ((i & 4) != 0) {
            str2 = positionDetails.estimatedTimeRange;
        }
        return positionDetails.copy(str, num, str2);
    }

    @Deprecated(message = "This data point is no longer in use after Release 4.1.0")
    public static /* synthetic */ void getEstimatedTimeRange$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPositionType() {
        return this.positionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPositionNumber() {
        return this.positionNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEstimatedTimeRange() {
        return this.estimatedTimeRange;
    }

    public final PositionDetails copy(String positionType, Integer positionNumber, String estimatedTimeRange) {
        return new PositionDetails(positionType, positionNumber, estimatedTimeRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PositionDetails)) {
            return false;
        }
        PositionDetails positionDetails = (PositionDetails) other;
        return Intrinsics.areEqual(this.positionType, positionDetails.positionType) && Intrinsics.areEqual(this.positionNumber, positionDetails.positionNumber) && Intrinsics.areEqual(this.estimatedTimeRange, positionDetails.estimatedTimeRange);
    }

    public int hashCode() {
        String str = this.positionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.positionNumber;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.estimatedTimeRange;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PositionDetails(positionType=" + this.positionType + ", positionNumber=" + this.positionNumber + ", estimatedTimeRange=" + this.estimatedTimeRange + ")";
    }

    public PositionDetails(String str, Integer num, String str2) {
        this.positionType = str;
        this.positionNumber = num;
        this.estimatedTimeRange = str2;
    }

    public /* synthetic */ PositionDetails(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2);
    }

    public final String getPositionType() {
        return this.positionType;
    }

    public final void setPositionType(String str) {
        this.positionType = str;
    }

    public final Integer getPositionNumber() {
        return this.positionNumber;
    }

    public final void setPositionNumber(Integer num) {
        this.positionNumber = num;
    }

    public final String getEstimatedTimeRange() {
        return this.estimatedTimeRange;
    }

    public final void setEstimatedTimeRange(String str) {
        this.estimatedTimeRange = str;
    }
}
