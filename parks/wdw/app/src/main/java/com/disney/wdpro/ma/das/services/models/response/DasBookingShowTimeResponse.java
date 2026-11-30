package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/DasBookingShowTimeResponse;", _UrlKt.FRAGMENT_ENCODE_SET, "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasBookingShowTimeResponse {

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final LocalDateTime startDateTime;

    public DasBookingShowTimeResponse(@Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
    }

    public static /* synthetic */ DasBookingShowTimeResponse copy$default(DasBookingShowTimeResponse dasBookingShowTimeResponse, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = dasBookingShowTimeResponse.startDateTime;
        }
        if ((i & 2) != 0) {
            localDateTime2 = dasBookingShowTimeResponse.endDateTime;
        }
        return dasBookingShowTimeResponse.copy(localDateTime, localDateTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final DasBookingShowTimeResponse copy(@Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        return new DasBookingShowTimeResponse(startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasBookingShowTimeResponse)) {
            return false;
        }
        DasBookingShowTimeResponse dasBookingShowTimeResponse = (DasBookingShowTimeResponse) other;
        return Intrinsics.areEqual(this.startDateTime, dasBookingShowTimeResponse.startDateTime) && Intrinsics.areEqual(this.endDateTime, dasBookingShowTimeResponse.endDateTime);
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        return iHashCode + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasBookingShowTimeResponse(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
