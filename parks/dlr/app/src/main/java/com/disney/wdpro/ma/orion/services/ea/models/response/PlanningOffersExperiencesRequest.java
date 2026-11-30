package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003Jc\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffersExperiencesRequest;", "", "date", "Ljava/time/LocalDate;", "targetedTime", "", "experienceIds", "", "guestIds", "parkId", "ignoredBookedExperienceIds", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getTargetedTime", "()Ljava/lang/String;", "getExperienceIds", "()Ljava/util/List;", "getGuestIds", "getParkId", "getIgnoredBookedExperienceIds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOffersExperiencesRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> experienceIds;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final List<String> ignoredBookedExperienceIds;

    @Nullable
    private final String parkId;

    @Nullable
    private final String targetedTime;

    public PlanningOffersExperiencesRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable List<String> list3) {
        this.date = localDate;
        this.targetedTime = str;
        this.experienceIds = list;
        this.guestIds = list2;
        this.parkId = str2;
        this.ignoredBookedExperienceIds = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOffersExperiencesRequest copy$default(PlanningOffersExperiencesRequest planningOffersExperiencesRequest, LocalDate localDate, String str, List list, List list2, String str2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningOffersExperiencesRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningOffersExperiencesRequest.targetedTime;
        }
        if ((i & 4) != 0) {
            list = planningOffersExperiencesRequest.experienceIds;
        }
        if ((i & 8) != 0) {
            list2 = planningOffersExperiencesRequest.guestIds;
        }
        if ((i & 16) != 0) {
            str2 = planningOffersExperiencesRequest.parkId;
        }
        if ((i & 32) != 0) {
            list3 = planningOffersExperiencesRequest.ignoredBookedExperienceIds;
        }
        String str3 = str2;
        List list4 = list3;
        return planningOffersExperiencesRequest.copy(localDate, str, list, list2, str3, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetedTime() {
        return this.targetedTime;
    }

    @Nullable
    public final List<String> component3() {
        return this.experienceIds;
    }

    @Nullable
    public final List<String> component4() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final List<String> component6() {
        return this.ignoredBookedExperienceIds;
    }

    @NotNull
    public final PlanningOffersExperiencesRequest copy(@Nullable LocalDate date, @Nullable String targetedTime, @Nullable List<String> experienceIds, @Nullable List<String> guestIds, @Nullable String parkId, @Nullable List<String> ignoredBookedExperienceIds) {
        return new PlanningOffersExperiencesRequest(date, targetedTime, experienceIds, guestIds, parkId, ignoredBookedExperienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOffersExperiencesRequest)) {
            return false;
        }
        PlanningOffersExperiencesRequest planningOffersExperiencesRequest = (PlanningOffersExperiencesRequest) other;
        return Intrinsics.areEqual(this.date, planningOffersExperiencesRequest.date) && Intrinsics.areEqual(this.targetedTime, planningOffersExperiencesRequest.targetedTime) && Intrinsics.areEqual(this.experienceIds, planningOffersExperiencesRequest.experienceIds) && Intrinsics.areEqual(this.guestIds, planningOffersExperiencesRequest.guestIds) && Intrinsics.areEqual(this.parkId, planningOffersExperiencesRequest.parkId) && Intrinsics.areEqual(this.ignoredBookedExperienceIds, planningOffersExperiencesRequest.ignoredBookedExperienceIds);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getExperienceIds() {
        return this.experienceIds;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final List<String> getIgnoredBookedExperienceIds() {
        return this.ignoredBookedExperienceIds;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getTargetedTime() {
        return this.targetedTime;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.targetedTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.experienceIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.guestIds;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.parkId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list3 = this.ignoredBookedExperienceIds;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOffersExperiencesRequest(date=" + this.date + ", targetedTime=" + this.targetedTime + ", experienceIds=" + this.experienceIds + ", guestIds=" + this.guestIds + ", parkId=" + this.parkId + ", ignoredBookedExperienceIds=" + this.ignoredBookedExperienceIds + ")";
    }
}
