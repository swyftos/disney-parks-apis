package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/CreateBookingRequestBody;", _UrlKt.FRAGMENT_ENCODE_SET, "guestIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "bookingGuestId", "primaryGuestId", "experienceId", "startTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getGuestIds", "()Ljava/util/List;", "getBookingGuestId", "()Ljava/lang/String;", "getPrimaryGuestId", "getExperienceId", "getStartTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateBookingRequestBody {

    @Nullable
    private final String bookingGuestId;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final LocalTime startTime;

    public CreateBookingRequestBody(@Nullable List<String> list, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LocalTime localTime) {
        this.guestIds = list;
        this.bookingGuestId = str;
        this.primaryGuestId = str2;
        this.experienceId = str3;
        this.startTime = localTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateBookingRequestBody copy$default(CreateBookingRequestBody createBookingRequestBody, List list, String str, String str2, String str3, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            list = createBookingRequestBody.guestIds;
        }
        if ((i & 2) != 0) {
            str = createBookingRequestBody.bookingGuestId;
        }
        if ((i & 4) != 0) {
            str2 = createBookingRequestBody.primaryGuestId;
        }
        if ((i & 8) != 0) {
            str3 = createBookingRequestBody.experienceId;
        }
        if ((i & 16) != 0) {
            localTime = createBookingRequestBody.startTime;
        }
        LocalTime localTime2 = localTime;
        String str4 = str2;
        return createBookingRequestBody.copy(list, str, str4, str3, localTime2);
    }

    @Nullable
    public final List<String> component1() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final CreateBookingRequestBody copy(@Nullable List<String> guestIds, @Nullable String bookingGuestId, @Nullable String primaryGuestId, @Nullable String experienceId, @Nullable LocalTime startTime) {
        return new CreateBookingRequestBody(guestIds, bookingGuestId, primaryGuestId, experienceId, startTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateBookingRequestBody)) {
            return false;
        }
        CreateBookingRequestBody createBookingRequestBody = (CreateBookingRequestBody) other;
        return Intrinsics.areEqual(this.guestIds, createBookingRequestBody.guestIds) && Intrinsics.areEqual(this.bookingGuestId, createBookingRequestBody.bookingGuestId) && Intrinsics.areEqual(this.primaryGuestId, createBookingRequestBody.primaryGuestId) && Intrinsics.areEqual(this.experienceId, createBookingRequestBody.experienceId) && Intrinsics.areEqual(this.startTime, createBookingRequestBody.startTime);
    }

    @Nullable
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        List<String> list = this.guestIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.bookingGuestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.primaryGuestId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.experienceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalTime localTime = this.startTime;
        return iHashCode4 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateBookingRequestBody(guestIds=" + this.guestIds + ", bookingGuestId=" + this.bookingGuestId + ", primaryGuestId=" + this.primaryGuestId + ", experienceId=" + this.experienceId + ", startTime=" + this.startTime + ")";
    }
}
