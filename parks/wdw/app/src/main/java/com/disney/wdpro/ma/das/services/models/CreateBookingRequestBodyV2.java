package com.disney.wdpro.ma.das.services.models;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/CreateBookingRequestBodyV2;", _UrlKt.FRAGMENT_ENCODE_SET, "guestIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "bookingGuestId", "primaryGuestId", "experienceId", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getGuestIds", "()Ljava/util/List;", "getBookingGuestId", "()Ljava/lang/String;", "getPrimaryGuestId", "getExperienceId", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateBookingRequestBodyV2 {

    @NotNull
    private final String bookingGuestId;

    @NotNull
    private final LocalDateTime endDateTime;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String primaryGuestId;

    @NotNull
    private final LocalDateTime startDateTime;

    public CreateBookingRequestBodyV2(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str, "bookingGuestId");
        Intrinsics.checkNotNullParameter(str2, "primaryGuestId");
        Intrinsics.checkNotNullParameter(str3, "experienceId");
        Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
        this.guestIds = list;
        this.bookingGuestId = str;
        this.primaryGuestId = str2;
        this.experienceId = str3;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateBookingRequestBodyV2 copy$default(CreateBookingRequestBodyV2 createBookingRequestBodyV2, List list, String str, String str2, String str3, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = createBookingRequestBodyV2.guestIds;
        }
        if ((i & 2) != 0) {
            str = createBookingRequestBodyV2.bookingGuestId;
        }
        if ((i & 4) != 0) {
            str2 = createBookingRequestBodyV2.primaryGuestId;
        }
        if ((i & 8) != 0) {
            str3 = createBookingRequestBodyV2.experienceId;
        }
        if ((i & 16) != 0) {
            localDateTime = createBookingRequestBodyV2.startDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime2 = createBookingRequestBodyV2.endDateTime;
        }
        LocalDateTime localDateTime3 = localDateTime;
        LocalDateTime localDateTime4 = localDateTime2;
        return createBookingRequestBodyV2.copy(list, str, str2, str3, localDateTime3, localDateTime4);
    }

    @NotNull
    public final List<String> component1() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final CreateBookingRequestBodyV2 copy(@NotNull List<String> guestIds, @NotNull String bookingGuestId, @NotNull String primaryGuestId, @NotNull String experienceId, @NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        return new CreateBookingRequestBodyV2(guestIds, bookingGuestId, primaryGuestId, experienceId, startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateBookingRequestBodyV2)) {
            return false;
        }
        CreateBookingRequestBodyV2 createBookingRequestBodyV2 = (CreateBookingRequestBodyV2) other;
        return Intrinsics.areEqual(this.guestIds, createBookingRequestBodyV2.guestIds) && Intrinsics.areEqual(this.bookingGuestId, createBookingRequestBodyV2.bookingGuestId) && Intrinsics.areEqual(this.primaryGuestId, createBookingRequestBodyV2.primaryGuestId) && Intrinsics.areEqual(this.experienceId, createBookingRequestBodyV2.experienceId) && Intrinsics.areEqual(this.startDateTime, createBookingRequestBodyV2.startDateTime) && Intrinsics.areEqual(this.endDateTime, createBookingRequestBodyV2.endDateTime);
    }

    @NotNull
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        return (((((((((this.guestIds.hashCode() * 31) + this.bookingGuestId.hashCode()) * 31) + this.primaryGuestId.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateBookingRequestBodyV2(guestIds=" + this.guestIds + ", bookingGuestId=" + this.bookingGuestId + ", primaryGuestId=" + this.primaryGuestId + ", experienceId=" + this.experienceId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
