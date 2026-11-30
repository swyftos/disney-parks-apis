package com.disney.wdpro.ma.das.services.models;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/EntertainmentDetails;", _UrlKt.FRAGMENT_ENCODE_SET, "locationId", _UrlKt.FRAGMENT_ENCODE_SET, "showStartDateTime", "Ljava/time/LocalDateTime;", "showEndDateTime", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getLocationId", "()Ljava/lang/String;", "getShowStartDateTime", "()Ljava/time/LocalDateTime;", "getShowEndDateTime", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EntertainmentDetails {

    @NotNull
    private final String locationId;

    @NotNull
    private final LocalDateTime showEndDateTime;

    @NotNull
    private final LocalDateTime showStartDateTime;

    public EntertainmentDetails(@NotNull String str, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(str, "locationId");
        Intrinsics.checkNotNullParameter(localDateTime, "showStartDateTime");
        Intrinsics.checkNotNullParameter(localDateTime2, "showEndDateTime");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getShowStartDateTime() {
        return this.showStartDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getShowEndDateTime() {
        return this.showEndDateTime;
    }

    @NotNull
    public final EntertainmentDetails copy(@NotNull String locationId, @NotNull LocalDateTime showStartDateTime, @NotNull LocalDateTime showEndDateTime) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(showStartDateTime, "showStartDateTime");
        Intrinsics.checkNotNullParameter(showEndDateTime, "showEndDateTime");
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

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final LocalDateTime getShowEndDateTime() {
        return this.showEndDateTime;
    }

    @NotNull
    public final LocalDateTime getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public int hashCode() {
        return (((this.locationId.hashCode() * 31) + this.showStartDateTime.hashCode()) * 31) + this.showEndDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "EntertainmentDetails(locationId=" + this.locationId + ", showStartDateTime=" + this.showStartDateTime + ", showEndDateTime=" + this.showEndDateTime + ")";
    }
}
