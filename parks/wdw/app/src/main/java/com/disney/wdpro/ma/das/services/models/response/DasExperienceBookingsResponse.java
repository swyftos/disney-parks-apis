package com.disney.wdpro.ma.das.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/DasExperienceBookingsResponse;", _UrlKt.FRAGMENT_ENCODE_SET, "experienceId", _UrlKt.FRAGMENT_ENCODE_SET, "bookings", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/response/DasBookingEntitlementResponse;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getExperienceId", "()Ljava/lang/String;", "getBookings", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasExperienceBookingsResponse {

    @Nullable
    private final List<DasBookingEntitlementResponse> bookings;

    @Nullable
    private final String experienceId;

    public DasExperienceBookingsResponse(@Nullable String str, @Nullable List<DasBookingEntitlementResponse> list) {
        this.experienceId = str;
        this.bookings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasExperienceBookingsResponse copy$default(DasExperienceBookingsResponse dasExperienceBookingsResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasExperienceBookingsResponse.experienceId;
        }
        if ((i & 2) != 0) {
            list = dasExperienceBookingsResponse.bookings;
        }
        return dasExperienceBookingsResponse.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<DasBookingEntitlementResponse> component2() {
        return this.bookings;
    }

    @NotNull
    public final DasExperienceBookingsResponse copy(@Nullable String experienceId, @Nullable List<DasBookingEntitlementResponse> bookings) {
        return new DasExperienceBookingsResponse(experienceId, bookings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasExperienceBookingsResponse)) {
            return false;
        }
        DasExperienceBookingsResponse dasExperienceBookingsResponse = (DasExperienceBookingsResponse) other;
        return Intrinsics.areEqual(this.experienceId, dasExperienceBookingsResponse.experienceId) && Intrinsics.areEqual(this.bookings, dasExperienceBookingsResponse.bookings);
    }

    @Nullable
    public final List<DasBookingEntitlementResponse> getBookings() {
        return this.bookings;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    public int hashCode() {
        String str = this.experienceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DasBookingEntitlementResponse> list = this.bookings;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasExperienceBookingsResponse(experienceId=" + this.experienceId + ", bookings=" + this.bookings + ")";
    }
}
