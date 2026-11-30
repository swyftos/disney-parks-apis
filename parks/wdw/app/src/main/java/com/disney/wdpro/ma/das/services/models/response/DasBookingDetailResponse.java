package com.disney.wdpro.ma.das.services.models.response;

import com.disney.wdpro.ma.das.ui.di.DasDeepLinkingModule;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001cJh\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/DasBookingDetailResponse;", _UrlKt.FRAGMENT_ENCODE_SET, DasDeepLinkingModule.BOOKING_ID_KEY, _UrlKt.FRAGMENT_ENCODE_SET, "experienceId", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "showTime", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookingShowTimeResponse;", "entitlements", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "experienceEndsBeforeParkClose", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/DasBookingShowTimeResponse;Ljava/util/List;Ljava/lang/Boolean;)V", "getBookingId", "()Ljava/lang/String;", "getExperienceId", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getShowTime", "()Lcom/disney/wdpro/ma/das/services/models/response/DasBookingShowTimeResponse;", "getEntitlements", "()Ljava/util/List;", "getExperienceEndsBeforeParkClose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/DasBookingShowTimeResponse;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/das/services/models/response/DasBookingDetailResponse;", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasBookingDetailResponse {

    @Nullable
    private final String bookingId;

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final List<DasEntitlementResponse> entitlements;

    @Nullable
    private final Boolean experienceEndsBeforeParkClose;

    @Nullable
    private final String experienceId;

    @Nullable
    private final DasBookingShowTimeResponse showTime;

    @Nullable
    private final LocalDateTime startDateTime;

    public DasBookingDetailResponse(@Nullable String str, @Nullable String str2, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable DasBookingShowTimeResponse dasBookingShowTimeResponse, @Nullable List<DasEntitlementResponse> list, @Nullable Boolean bool) {
        this.bookingId = str;
        this.experienceId = str2;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.showTime = dasBookingShowTimeResponse;
        this.entitlements = list;
        this.experienceEndsBeforeParkClose = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasBookingDetailResponse copy$default(DasBookingDetailResponse dasBookingDetailResponse, String str, String str2, LocalDateTime localDateTime, LocalDateTime localDateTime2, DasBookingShowTimeResponse dasBookingShowTimeResponse, List list, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasBookingDetailResponse.bookingId;
        }
        if ((i & 2) != 0) {
            str2 = dasBookingDetailResponse.experienceId;
        }
        if ((i & 4) != 0) {
            localDateTime = dasBookingDetailResponse.startDateTime;
        }
        if ((i & 8) != 0) {
            localDateTime2 = dasBookingDetailResponse.endDateTime;
        }
        if ((i & 16) != 0) {
            dasBookingShowTimeResponse = dasBookingDetailResponse.showTime;
        }
        if ((i & 32) != 0) {
            list = dasBookingDetailResponse.entitlements;
        }
        if ((i & 64) != 0) {
            bool = dasBookingDetailResponse.experienceEndsBeforeParkClose;
        }
        List list2 = list;
        Boolean bool2 = bool;
        DasBookingShowTimeResponse dasBookingShowTimeResponse2 = dasBookingShowTimeResponse;
        LocalDateTime localDateTime3 = localDateTime;
        return dasBookingDetailResponse.copy(str, str2, localDateTime3, localDateTime2, dasBookingShowTimeResponse2, list2, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DasBookingShowTimeResponse getShowTime() {
        return this.showTime;
    }

    @Nullable
    public final List<DasEntitlementResponse> component6() {
        return this.entitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final DasBookingDetailResponse copy(@Nullable String bookingId, @Nullable String experienceId, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable DasBookingShowTimeResponse showTime, @Nullable List<DasEntitlementResponse> entitlements, @Nullable Boolean experienceEndsBeforeParkClose) {
        return new DasBookingDetailResponse(bookingId, experienceId, startDateTime, endDateTime, showTime, entitlements, experienceEndsBeforeParkClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasBookingDetailResponse)) {
            return false;
        }
        DasBookingDetailResponse dasBookingDetailResponse = (DasBookingDetailResponse) other;
        return Intrinsics.areEqual(this.bookingId, dasBookingDetailResponse.bookingId) && Intrinsics.areEqual(this.experienceId, dasBookingDetailResponse.experienceId) && Intrinsics.areEqual(this.startDateTime, dasBookingDetailResponse.startDateTime) && Intrinsics.areEqual(this.endDateTime, dasBookingDetailResponse.endDateTime) && Intrinsics.areEqual(this.showTime, dasBookingDetailResponse.showTime) && Intrinsics.areEqual(this.entitlements, dasBookingDetailResponse.entitlements) && Intrinsics.areEqual(this.experienceEndsBeforeParkClose, dasBookingDetailResponse.experienceEndsBeforeParkClose);
    }

    @Nullable
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final List<DasEntitlementResponse> getEntitlements() {
        return this.entitlements;
    }

    @Nullable
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final DasBookingShowTimeResponse getShowTime() {
        return this.showTime;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.bookingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.experienceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        DasBookingShowTimeResponse dasBookingShowTimeResponse = this.showTime;
        int iHashCode5 = (iHashCode4 + (dasBookingShowTimeResponse == null ? 0 : dasBookingShowTimeResponse.hashCode())) * 31;
        List<DasEntitlementResponse> list = this.entitlements;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.experienceEndsBeforeParkClose;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasBookingDetailResponse(bookingId=" + this.bookingId + ", experienceId=" + this.experienceId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", showTime=" + this.showTime + ", entitlements=" + this.entitlements + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
    }

    public /* synthetic */ DasBookingDetailResponse(String str, String str2, LocalDateTime localDateTime, LocalDateTime localDateTime2, DasBookingShowTimeResponse dasBookingShowTimeResponse, List list, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, localDateTime, localDateTime2, dasBookingShowTimeResponse, list, (i & 64) != 0 ? null : bool);
    }
}
