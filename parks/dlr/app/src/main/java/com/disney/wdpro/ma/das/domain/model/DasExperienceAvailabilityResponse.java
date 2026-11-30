package com.disney.wdpro.ma.das.domain.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", "available", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "nextAvailableStartDateTime", "Ljava/time/LocalDateTime;", "nextAvailableEndDateTime", "showTimeSchedule", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "experienceEndsBeforeParkClose", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;Z)V", "getFacilityId", "()Ljava/lang/String;", "getType", "getAvailable", "()Z", "getNextAvailableStartDateTime", "()Ljava/time/LocalDateTime;", "getNextAvailableEndDateTime", "getShowTimeSchedule", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "getExperienceEndsBeforeParkClose", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasExperienceAvailabilityResponse {
    private final boolean available;
    private final boolean experienceEndsBeforeParkClose;

    @NotNull
    private final String facilityId;

    @NotNull
    private final LocalDateTime nextAvailableEndDateTime;

    @NotNull
    private final LocalDateTime nextAvailableStartDateTime;

    @Nullable
    private final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule;

    @NotNull
    private final String type;

    public DasExperienceAvailabilityResponse(@NotNull String str, @NotNull String str2, boolean z, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z2) {
        Intrinsics.checkNotNullParameter(str, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(localDateTime, "nextAvailableStartDateTime");
        Intrinsics.checkNotNullParameter(localDateTime2, "nextAvailableEndDateTime");
        this.facilityId = str;
        this.type = str2;
        this.available = z;
        this.nextAvailableStartDateTime = localDateTime;
        this.nextAvailableEndDateTime = localDateTime2;
        this.showTimeSchedule = showTimeSchedule;
        this.experienceEndsBeforeParkClose = z2;
    }

    public static /* synthetic */ DasExperienceAvailabilityResponse copy$default(DasExperienceAvailabilityResponse dasExperienceAvailabilityResponse, String str, String str2, boolean z, LocalDateTime localDateTime, LocalDateTime localDateTime2, SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasExperienceAvailabilityResponse.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = dasExperienceAvailabilityResponse.type;
        }
        if ((i & 4) != 0) {
            z = dasExperienceAvailabilityResponse.available;
        }
        if ((i & 8) != 0) {
            localDateTime = dasExperienceAvailabilityResponse.nextAvailableStartDateTime;
        }
        if ((i & 16) != 0) {
            localDateTime2 = dasExperienceAvailabilityResponse.nextAvailableEndDateTime;
        }
        if ((i & 32) != 0) {
            showTimeSchedule = dasExperienceAvailabilityResponse.showTimeSchedule;
        }
        if ((i & 64) != 0) {
            z2 = dasExperienceAvailabilityResponse.experienceEndsBeforeParkClose;
        }
        SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule2 = showTimeSchedule;
        boolean z3 = z2;
        LocalDateTime localDateTime3 = localDateTime2;
        boolean z4 = z;
        return dasExperienceAvailabilityResponse.copy(str, str2, z4, localDateTime, localDateTime3, showTimeSchedule2, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTimeSchedule() {
        return this.showTimeSchedule;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final DasExperienceAvailabilityResponse copy(@NotNull String facilityId, @NotNull String type, boolean available, @NotNull LocalDateTime nextAvailableStartDateTime, @NotNull LocalDateTime nextAvailableEndDateTime, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean experienceEndsBeforeParkClose) {
        Intrinsics.checkNotNullParameter(facilityId, ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nextAvailableStartDateTime, "nextAvailableStartDateTime");
        Intrinsics.checkNotNullParameter(nextAvailableEndDateTime, "nextAvailableEndDateTime");
        return new DasExperienceAvailabilityResponse(facilityId, type, available, nextAvailableStartDateTime, nextAvailableEndDateTime, showTimeSchedule, experienceEndsBeforeParkClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasExperienceAvailabilityResponse)) {
            return false;
        }
        DasExperienceAvailabilityResponse dasExperienceAvailabilityResponse = (DasExperienceAvailabilityResponse) other;
        return Intrinsics.areEqual(this.facilityId, dasExperienceAvailabilityResponse.facilityId) && Intrinsics.areEqual(this.type, dasExperienceAvailabilityResponse.type) && this.available == dasExperienceAvailabilityResponse.available && Intrinsics.areEqual(this.nextAvailableStartDateTime, dasExperienceAvailabilityResponse.nextAvailableStartDateTime) && Intrinsics.areEqual(this.nextAvailableEndDateTime, dasExperienceAvailabilityResponse.nextAvailableEndDateTime) && Intrinsics.areEqual(this.showTimeSchedule, dasExperienceAvailabilityResponse.showTimeSchedule) && this.experienceEndsBeforeParkClose == dasExperienceAvailabilityResponse.experienceEndsBeforeParkClose;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @NotNull
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @Nullable
    public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTimeSchedule() {
        return this.showTimeSchedule;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.facilityId.hashCode() * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + this.nextAvailableStartDateTime.hashCode()) * 31) + this.nextAvailableEndDateTime.hashCode()) * 31;
        SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule = this.showTimeSchedule;
        return ((iHashCode + (showTimeSchedule == null ? 0 : showTimeSchedule.hashCode())) * 31) + Boolean.hashCode(this.experienceEndsBeforeParkClose);
    }

    @NotNull
    public String toString() {
        return "DasExperienceAvailabilityResponse(facilityId=" + this.facilityId + ", type=" + this.type + ", available=" + this.available + ", nextAvailableStartDateTime=" + this.nextAvailableStartDateTime + ", nextAvailableEndDateTime=" + this.nextAvailableEndDateTime + ", showTimeSchedule=" + this.showTimeSchedule + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
    }
}
