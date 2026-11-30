package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOriginalBookedExperience;", "", "facilityId", "", "guestIds", "", "date", "Ljava/time/LocalDate;", "redemptionStartTime", "redemptionEndTime", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getDate", "()Ljava/time/LocalDate;", "getRedemptionStartTime", "getRedemptionEndTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOriginalBookedExperience {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String redemptionEndTime;

    @Nullable
    private final String redemptionStartTime;

    public PlanningOriginalBookedExperience(@Nullable String str, @Nullable List<String> list, @Nullable LocalDate localDate, @Nullable String str2, @Nullable String str3) {
        this.facilityId = str;
        this.guestIds = list;
        this.date = localDate;
        this.redemptionStartTime = str2;
        this.redemptionEndTime = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOriginalBookedExperience copy$default(PlanningOriginalBookedExperience planningOriginalBookedExperience, String str, List list, LocalDate localDate, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOriginalBookedExperience.facilityId;
        }
        if ((i & 2) != 0) {
            list = planningOriginalBookedExperience.guestIds;
        }
        if ((i & 4) != 0) {
            localDate = planningOriginalBookedExperience.date;
        }
        if ((i & 8) != 0) {
            str2 = planningOriginalBookedExperience.redemptionStartTime;
        }
        if ((i & 16) != 0) {
            str3 = planningOriginalBookedExperience.redemptionEndTime;
        }
        String str4 = str3;
        LocalDate localDate2 = localDate;
        return planningOriginalBookedExperience.copy(str, list, localDate2, str2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedemptionStartTime() {
        return this.redemptionStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRedemptionEndTime() {
        return this.redemptionEndTime;
    }

    @NotNull
    public final PlanningOriginalBookedExperience copy(@Nullable String facilityId, @Nullable List<String> guestIds, @Nullable LocalDate date, @Nullable String redemptionStartTime, @Nullable String redemptionEndTime) {
        return new PlanningOriginalBookedExperience(facilityId, guestIds, date, redemptionStartTime, redemptionEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOriginalBookedExperience)) {
            return false;
        }
        PlanningOriginalBookedExperience planningOriginalBookedExperience = (PlanningOriginalBookedExperience) other;
        return Intrinsics.areEqual(this.facilityId, planningOriginalBookedExperience.facilityId) && Intrinsics.areEqual(this.guestIds, planningOriginalBookedExperience.guestIds) && Intrinsics.areEqual(this.date, planningOriginalBookedExperience.date) && Intrinsics.areEqual(this.redemptionStartTime, planningOriginalBookedExperience.redemptionStartTime) && Intrinsics.areEqual(this.redemptionEndTime, planningOriginalBookedExperience.redemptionEndTime);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getRedemptionEndTime() {
        return this.redemptionEndTime;
    }

    @Nullable
    public final String getRedemptionStartTime() {
        return this.redemptionStartTime;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LocalDate localDate = this.date;
        int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        String str2 = this.redemptionStartTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.redemptionEndTime;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOriginalBookedExperience(facilityId=" + this.facilityId + ", guestIds=" + this.guestIds + ", date=" + this.date + ", redemptionStartTime=" + this.redemptionStartTime + ", redemptionEndTime=" + this.redemptionEndTime + ")";
    }
}
