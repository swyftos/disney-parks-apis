package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/EntertainmentDetails;", _UrlKt.FRAGMENT_ENCODE_SET, "locationId", _UrlKt.FRAGMENT_ENCODE_SET, "showStartDateTime", "Ljava/time/LocalDateTime;", "showEndDateTime", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getLocationId", "()Ljava/lang/String;", "getShowStartDateTime", "()Ljava/time/LocalDateTime;", "getShowEndDateTime", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EntertainmentDetails {

    @Nullable
    private final String locationId;

    @Nullable
    private final LocalDateTime showEndDateTime;

    @Nullable
    private final LocalDateTime showStartDateTime;

    public EntertainmentDetails(@Nullable String str, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        this.locationId = str;
        this.showStartDateTime = localDateTime;
        this.showEndDateTime = localDateTime2;
    }

    public static /* synthetic */ EntertainmentDetails copy$default(EntertainmentDetails entertainmentDetails, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entertainmentDetails.locationId;
        }
        if ((i & 2) != 0) {
            localDateTime = entertainmentDetails.showStartDateTime;
        }
        if ((i & 4) != 0) {
            localDateTime2 = entertainmentDetails.showEndDateTime;
        }
        return entertainmentDetails.copy(str, localDateTime, localDateTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getShowStartDateTime() {
        return this.showStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getShowEndDateTime() {
        return this.showEndDateTime;
    }

    @NotNull
    public final EntertainmentDetails copy(@Nullable String locationId, @Nullable LocalDateTime showStartDateTime, @Nullable LocalDateTime showEndDateTime) {
        return new EntertainmentDetails(locationId, showStartDateTime, showEndDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentDetails)) {
            return false;
        }
        EntertainmentDetails entertainmentDetails = (EntertainmentDetails) other;
        return Intrinsics.areEqual(this.locationId, entertainmentDetails.locationId) && Intrinsics.areEqual(this.showStartDateTime, entertainmentDetails.showStartDateTime) && Intrinsics.areEqual(this.showEndDateTime, entertainmentDetails.showEndDateTime);
    }

    @Nullable
    public final String getLocationId() {
        return this.locationId;
    }

    @Nullable
    public final LocalDateTime getShowEndDateTime() {
        return this.showEndDateTime;
    }

    @Nullable
    public final LocalDateTime getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public int hashCode() {
        String str = this.locationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDateTime localDateTime = this.showStartDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.showEndDateTime;
        return iHashCode2 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntertainmentDetails(locationId=" + this.locationId + ", showStartDateTime=" + this.showStartDateTime + ", showEndDateTime=" + this.showEndDateTime + ")";
    }
}
