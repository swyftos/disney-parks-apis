package com.disney.wdpro.support.chart;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForecastedWaitTimeModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0006\u0010(\u001a\u00020%J\u0006\u0010)\u001a\u00020%J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModel;", "", "forecastedWaitMinutes", "", "percentage", "timeDisplayValue12h", "", "timeDisplayValue24h", "timestamp", "", "state", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModelState;", "accessibility12h", "accessibility24h", "(IILjava/lang/String;Ljava/lang/String;JLcom/disney/wdpro/support/chart/ForecastedWaitTimeModelState;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility12h", "()Ljava/lang/String;", "getAccessibility24h", "getForecastedWaitMinutes", "()I", "getPercentage", "getState", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModelState;", "getTimeDisplayValue12h", "getTimeDisplayValue24h", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "isEnabled", "isSelected", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ForecastedWaitTimeModel {
    private final String accessibility12h;
    private final String accessibility24h;
    private final int forecastedWaitMinutes;
    private final int percentage;
    private final ForecastedWaitTimeModelState state;
    private final String timeDisplayValue12h;
    private final String timeDisplayValue24h;
    private final long timestamp;

    public static /* synthetic */ ForecastedWaitTimeModel copy$default(ForecastedWaitTimeModel forecastedWaitTimeModel, int i, int i2, String str, String str2, long j, ForecastedWaitTimeModelState forecastedWaitTimeModelState, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = forecastedWaitTimeModel.forecastedWaitMinutes;
        }
        if ((i3 & 2) != 0) {
            i2 = forecastedWaitTimeModel.percentage;
        }
        if ((i3 & 4) != 0) {
            str = forecastedWaitTimeModel.timeDisplayValue12h;
        }
        if ((i3 & 8) != 0) {
            str2 = forecastedWaitTimeModel.timeDisplayValue24h;
        }
        if ((i3 & 16) != 0) {
            j = forecastedWaitTimeModel.timestamp;
        }
        if ((i3 & 32) != 0) {
            forecastedWaitTimeModelState = forecastedWaitTimeModel.state;
        }
        if ((i3 & 64) != 0) {
            str3 = forecastedWaitTimeModel.accessibility12h;
        }
        if ((i3 & 128) != 0) {
            str4 = forecastedWaitTimeModel.accessibility24h;
        }
        String str5 = str4;
        ForecastedWaitTimeModelState forecastedWaitTimeModelState2 = forecastedWaitTimeModelState;
        long j2 = j;
        String str6 = str;
        String str7 = str2;
        return forecastedWaitTimeModel.copy(i, i2, str6, str7, j2, forecastedWaitTimeModelState2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getForecastedWaitMinutes() {
        return this.forecastedWaitMinutes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimeDisplayValue12h() {
        return this.timeDisplayValue12h;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimeDisplayValue24h() {
        return this.timeDisplayValue24h;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ForecastedWaitTimeModelState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAccessibility12h() {
        return this.accessibility12h;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccessibility24h() {
        return this.accessibility24h;
    }

    public final ForecastedWaitTimeModel copy(int forecastedWaitMinutes, int percentage, String timeDisplayValue12h, String timeDisplayValue24h, long timestamp, ForecastedWaitTimeModelState state, String accessibility12h, String accessibility24h) {
        Intrinsics.checkNotNullParameter(timeDisplayValue12h, "timeDisplayValue12h");
        Intrinsics.checkNotNullParameter(timeDisplayValue24h, "timeDisplayValue24h");
        Intrinsics.checkNotNullParameter(state, "state");
        return new ForecastedWaitTimeModel(forecastedWaitMinutes, percentage, timeDisplayValue12h, timeDisplayValue24h, timestamp, state, accessibility12h, accessibility24h);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForecastedWaitTimeModel)) {
            return false;
        }
        ForecastedWaitTimeModel forecastedWaitTimeModel = (ForecastedWaitTimeModel) other;
        return this.forecastedWaitMinutes == forecastedWaitTimeModel.forecastedWaitMinutes && this.percentage == forecastedWaitTimeModel.percentage && Intrinsics.areEqual(this.timeDisplayValue12h, forecastedWaitTimeModel.timeDisplayValue12h) && Intrinsics.areEqual(this.timeDisplayValue24h, forecastedWaitTimeModel.timeDisplayValue24h) && this.timestamp == forecastedWaitTimeModel.timestamp && this.state == forecastedWaitTimeModel.state && Intrinsics.areEqual(this.accessibility12h, forecastedWaitTimeModel.accessibility12h) && Intrinsics.areEqual(this.accessibility24h, forecastedWaitTimeModel.accessibility24h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.forecastedWaitMinutes) * 31) + Integer.hashCode(this.percentage)) * 31) + this.timeDisplayValue12h.hashCode()) * 31) + this.timeDisplayValue24h.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.state.hashCode()) * 31;
        String str = this.accessibility12h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility24h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isSelected() {
        return false;
    }

    public String toString() {
        return "ForecastedWaitTimeModel(forecastedWaitMinutes=" + this.forecastedWaitMinutes + ", percentage=" + this.percentage + ", timeDisplayValue12h=" + this.timeDisplayValue12h + ", timeDisplayValue24h=" + this.timeDisplayValue24h + ", timestamp=" + this.timestamp + ", state=" + this.state + ", accessibility12h=" + this.accessibility12h + ", accessibility24h=" + this.accessibility24h + ')';
    }

    public ForecastedWaitTimeModel(int i, int i2, String str, String str2, long j, ForecastedWaitTimeModelState forecastedWaitTimeModelState, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "timeDisplayValue12h");
        Intrinsics.checkNotNullParameter(str2, "timeDisplayValue24h");
        Intrinsics.checkNotNullParameter(forecastedWaitTimeModelState, "state");
        this.forecastedWaitMinutes = i;
        this.percentage = i2;
        this.timeDisplayValue12h = str;
        this.timeDisplayValue24h = str2;
        this.timestamp = j;
        this.state = forecastedWaitTimeModelState;
        this.accessibility12h = str3;
        this.accessibility24h = str4;
    }

    public final int getForecastedWaitMinutes() {
        return this.forecastedWaitMinutes;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final String getTimeDisplayValue12h() {
        return this.timeDisplayValue12h;
    }

    public final String getTimeDisplayValue24h() {
        return this.timeDisplayValue24h;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public /* synthetic */ ForecastedWaitTimeModel(int i, int i2, String str, String str2, long j, ForecastedWaitTimeModelState forecastedWaitTimeModelState, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, j, (i3 & 32) != 0 ? ForecastedWaitTimeModelState.TIME_REMAINING : forecastedWaitTimeModelState, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? null : str4);
    }

    public final ForecastedWaitTimeModelState getState() {
        return this.state;
    }

    public final String getAccessibility12h() {
        return this.accessibility12h;
    }

    public final String getAccessibility24h() {
        return this.accessibility24h;
    }

    public final boolean isEnabled() {
        return this.state == ForecastedWaitTimeModelState.TIME_REMAINING;
    }
}
