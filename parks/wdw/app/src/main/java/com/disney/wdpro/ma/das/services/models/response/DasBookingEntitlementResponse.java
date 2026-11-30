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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JP\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/DasBookingEntitlementResponse;", _UrlKt.FRAGMENT_ENCODE_SET, DasDeepLinkingModule.BOOKING_ID_KEY, _UrlKt.FRAGMENT_ENCODE_SET, "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "experienceEndsBeforeParkClose", _UrlKt.FRAGMENT_ENCODE_SET, "entitlements", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/lang/Boolean;Ljava/util/List;)V", "getBookingId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getExperienceEndsBeforeParkClose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEntitlements", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/ma/das/services/models/response/DasBookingEntitlementResponse;", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasBookingEntitlementResponse {

    @Nullable
    private final String bookingId;

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final List<DasEntitlementResponse> entitlements;

    @Nullable
    private final Boolean experienceEndsBeforeParkClose;

    @Nullable
    private final LocalDateTime startDateTime;

    public DasBookingEntitlementResponse(@Nullable String str, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable Boolean bool, @Nullable List<DasEntitlementResponse> list) {
        this.bookingId = str;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.experienceEndsBeforeParkClose = bool;
        this.entitlements = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasBookingEntitlementResponse copy$default(DasBookingEntitlementResponse dasBookingEntitlementResponse, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasBookingEntitlementResponse.bookingId;
        }
        if ((i & 2) != 0) {
            localDateTime = dasBookingEntitlementResponse.startDateTime;
        }
        if ((i & 4) != 0) {
            localDateTime2 = dasBookingEntitlementResponse.endDateTime;
        }
        if ((i & 8) != 0) {
            bool = dasBookingEntitlementResponse.experienceEndsBeforeParkClose;
        }
        if ((i & 16) != 0) {
            list = dasBookingEntitlementResponse.entitlements;
        }
        List list2 = list;
        LocalDateTime localDateTime3 = localDateTime2;
        return dasBookingEntitlementResponse.copy(str, localDateTime, localDateTime3, bool, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final List<DasEntitlementResponse> component5() {
        return this.entitlements;
    }

    @NotNull
    public final DasBookingEntitlementResponse copy(@Nullable String bookingId, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable Boolean experienceEndsBeforeParkClose, @Nullable List<DasEntitlementResponse> entitlements) {
        return new DasBookingEntitlementResponse(bookingId, startDateTime, endDateTime, experienceEndsBeforeParkClose, entitlements);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasBookingEntitlementResponse)) {
            return false;
        }
        DasBookingEntitlementResponse dasBookingEntitlementResponse = (DasBookingEntitlementResponse) other;
        return Intrinsics.areEqual(this.bookingId, dasBookingEntitlementResponse.bookingId) && Intrinsics.areEqual(this.startDateTime, dasBookingEntitlementResponse.startDateTime) && Intrinsics.areEqual(this.endDateTime, dasBookingEntitlementResponse.endDateTime) && Intrinsics.areEqual(this.experienceEndsBeforeParkClose, dasBookingEntitlementResponse.experienceEndsBeforeParkClose) && Intrinsics.areEqual(this.entitlements, dasBookingEntitlementResponse.entitlements);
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
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.bookingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        Boolean bool = this.experienceEndsBeforeParkClose;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<DasEntitlementResponse> list = this.entitlements;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DasBookingEntitlementResponse(bookingId=" + this.bookingId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ", entitlements=" + this.entitlements + ")";
    }

    public /* synthetic */ DasBookingEntitlementResponse(String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, localDateTime, localDateTime2, (i & 8) != 0 ? null : bool, list);
    }
}
