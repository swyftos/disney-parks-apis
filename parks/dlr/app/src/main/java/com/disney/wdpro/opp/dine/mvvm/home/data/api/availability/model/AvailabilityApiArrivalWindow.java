package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startDateTime", "endDateTime", "earlyGracePeriod", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getEarlyGracePeriod", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLateGracePeriod", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailabilityApiArrivalWindow implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final Integer earlyGracePeriod;

    @Nullable
    private final String endDateTime;

    @Nullable
    private final String id;

    @Nullable
    private final Integer lateGracePeriod;

    @Nullable
    private final String startDateTime;

    public AvailabilityApiArrivalWindow(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2) {
        this.id = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.earlyGracePeriod = num;
        this.lateGracePeriod = num2;
    }

    public static /* synthetic */ AvailabilityApiArrivalWindow copy$default(AvailabilityApiArrivalWindow availabilityApiArrivalWindow, String str, String str2, String str3, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availabilityApiArrivalWindow.id;
        }
        if ((i & 2) != 0) {
            str2 = availabilityApiArrivalWindow.startDateTime;
        }
        if ((i & 4) != 0) {
            str3 = availabilityApiArrivalWindow.endDateTime;
        }
        if ((i & 8) != 0) {
            num = availabilityApiArrivalWindow.earlyGracePeriod;
        }
        if ((i & 16) != 0) {
            num2 = availabilityApiArrivalWindow.lateGracePeriod;
        }
        Integer num3 = num2;
        String str4 = str3;
        return availabilityApiArrivalWindow.copy(str, str2, str4, num, num3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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
    public final Integer getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final AvailabilityApiArrivalWindow copy(@Nullable String id, @Nullable String startDateTime, @Nullable String endDateTime, @Nullable Integer earlyGracePeriod, @Nullable Integer lateGracePeriod) {
        return new AvailabilityApiArrivalWindow(id, startDateTime, endDateTime, earlyGracePeriod, lateGracePeriod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityApiArrivalWindow)) {
            return false;
        }
        AvailabilityApiArrivalWindow availabilityApiArrivalWindow = (AvailabilityApiArrivalWindow) other;
        return Intrinsics.areEqual(this.id, availabilityApiArrivalWindow.id) && Intrinsics.areEqual(this.startDateTime, availabilityApiArrivalWindow.startDateTime) && Intrinsics.areEqual(this.endDateTime, availabilityApiArrivalWindow.endDateTime) && Intrinsics.areEqual(this.earlyGracePeriod, availabilityApiArrivalWindow.earlyGracePeriod) && Intrinsics.areEqual(this.lateGracePeriod, availabilityApiArrivalWindow.lateGracePeriod);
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
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @Nullable
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.earlyGracePeriod;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lateGracePeriod;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AvailabilityApiArrivalWindow(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }
}
