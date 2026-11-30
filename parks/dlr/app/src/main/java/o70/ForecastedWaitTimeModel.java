package o70;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: o70.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b'\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lo70/a;", "", "", "forecastedWaitMinutes", "percentage", "", "timeDisplayValue12h", "timeDisplayValue24h", "", "timestamp", "Lo70/b;", "state", "accessibility12h", "accessibility24h", "<init>", "(IILjava/lang/String;Ljava/lang/String;JLo70/b;Ljava/lang/String;Ljava/lang/String;)V", "", "h", "()Z", "g", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "c", "d", "Ljava/lang/String;", "e", "f", "J", "getTimestamp", "()J", "Lo70/b;", "getState", "()Lo70/b;", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ForecastedWaitTimeModel {
    public static final int $stable = 0;

    @Nullable
    private final String accessibility12h;

    @Nullable
    private final String accessibility24h;
    private final int forecastedWaitMinutes;
    private final int percentage;

    @NotNull
    private final b state;

    @NotNull
    private final String timeDisplayValue12h;

    @NotNull
    private final String timeDisplayValue24h;
    private final long timestamp;

    public ForecastedWaitTimeModel(int i, int i2, @NotNull String str, @NotNull String str2, long j, @NotNull b bVar, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "timeDisplayValue12h");
        Intrinsics.checkNotNullParameter(str2, "timeDisplayValue24h");
        Intrinsics.checkNotNullParameter(bVar, "state");
        this.forecastedWaitMinutes = i;
        this.percentage = i2;
        this.timeDisplayValue12h = str;
        this.timeDisplayValue24h = str2;
        this.timestamp = j;
        this.state = bVar;
        this.accessibility12h = str3;
        this.accessibility24h = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibility12h() {
        return this.accessibility12h;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAccessibility24h() {
        return this.accessibility24h;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getForecastedWaitMinutes() {
        return this.forecastedWaitMinutes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTimeDisplayValue12h() {
        return this.timeDisplayValue12h;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForecastedWaitTimeModel)) {
            return false;
        }
        ForecastedWaitTimeModel forecastedWaitTimeModel = (ForecastedWaitTimeModel) other;
        return this.forecastedWaitMinutes == forecastedWaitTimeModel.forecastedWaitMinutes && this.percentage == forecastedWaitTimeModel.percentage && Intrinsics.areEqual(this.timeDisplayValue12h, forecastedWaitTimeModel.timeDisplayValue12h) && Intrinsics.areEqual(this.timeDisplayValue24h, forecastedWaitTimeModel.timeDisplayValue24h) && this.timestamp == forecastedWaitTimeModel.timestamp && this.state == forecastedWaitTimeModel.state && Intrinsics.areEqual(this.accessibility12h, forecastedWaitTimeModel.accessibility12h) && Intrinsics.areEqual(this.accessibility24h, forecastedWaitTimeModel.accessibility24h);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTimeDisplayValue24h() {
        return this.timeDisplayValue24h;
    }

    public final boolean g() {
        return this.state == b.TIME_REMAINING;
    }

    public final boolean h() {
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.forecastedWaitMinutes) * 31) + Integer.hashCode(this.percentage)) * 31) + this.timeDisplayValue12h.hashCode()) * 31) + this.timeDisplayValue24h.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.state.hashCode()) * 31;
        String str = this.accessibility12h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility24h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ForecastedWaitTimeModel(forecastedWaitMinutes=" + this.forecastedWaitMinutes + ", percentage=" + this.percentage + ", timeDisplayValue12h=" + this.timeDisplayValue12h + ", timeDisplayValue24h=" + this.timeDisplayValue24h + ", timestamp=" + this.timestamp + ", state=" + this.state + ", accessibility12h=" + this.accessibility12h + ", accessibility24h=" + this.accessibility24h + ")";
    }
}
