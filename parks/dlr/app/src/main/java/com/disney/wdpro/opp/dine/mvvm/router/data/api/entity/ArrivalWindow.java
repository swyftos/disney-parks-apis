package com.disney.wdpro.opp.dine.mvvm.router.data.api.entity;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "bookingId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startDateTime", "endDateTime", "timeZone", "earlyGracePeriod", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBookingId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getTimeZone", "getEarlyGracePeriod", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLateGracePeriod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindow implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final String bookingId;

    @Nullable
    private final Integer earlyGracePeriod;

    @Nullable
    private final String endDateTime;

    @Nullable
    private final Integer lateGracePeriod;

    @Nullable
    private final String startDateTime;

    @Nullable
    private final String timeZone;

    public ArrivalWindow(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2) {
        this.bookingId = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.timeZone = str4;
        this.earlyGracePeriod = num;
        this.lateGracePeriod = num2;
    }

    public static /* synthetic */ ArrivalWindow copy$default(ArrivalWindow arrivalWindow, String str, String str2, String str3, String str4, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arrivalWindow.bookingId;
        }
        if ((i & 2) != 0) {
            str2 = arrivalWindow.startDateTime;
        }
        if ((i & 4) != 0) {
            str3 = arrivalWindow.endDateTime;
        }
        if ((i & 8) != 0) {
            str4 = arrivalWindow.timeZone;
        }
        if ((i & 16) != 0) {
            num = arrivalWindow.earlyGracePeriod;
        }
        if ((i & 32) != 0) {
            num2 = arrivalWindow.lateGracePeriod;
        }
        Integer num3 = num;
        Integer num4 = num2;
        return arrivalWindow.copy(str, str2, str3, str4, num3, num4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimeZone() {
        return this.timeZone;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final ArrivalWindow copy(@Nullable String bookingId, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable String timeZone, @Nullable Integer earlyGracePeriod, @Nullable Integer lateGracePeriod) {
        return new ArrivalWindow(bookingId, startDateTime, endDateTime, timeZone, earlyGracePeriod, lateGracePeriod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindow)) {
            return false;
        }
        ArrivalWindow arrivalWindow = (ArrivalWindow) other;
        return Intrinsics.areEqual(this.bookingId, arrivalWindow.bookingId) && Intrinsics.areEqual(this.startDateTime, arrivalWindow.startDateTime) && Intrinsics.areEqual(this.endDateTime, arrivalWindow.endDateTime) && Intrinsics.areEqual(this.timeZone, arrivalWindow.timeZone) && Intrinsics.areEqual(this.earlyGracePeriod, arrivalWindow.earlyGracePeriod) && Intrinsics.areEqual(this.lateGracePeriod, arrivalWindow.lateGracePeriod);
    }

    @Nullable
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    public final Integer getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        String str = this.bookingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeZone;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.earlyGracePeriod;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lateGracePeriod;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArrivalWindow(bookingId=" + this.bookingId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", timeZone=" + this.timeZone + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }
}
