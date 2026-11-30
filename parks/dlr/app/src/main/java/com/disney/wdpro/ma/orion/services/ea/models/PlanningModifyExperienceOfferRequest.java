package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyExperienceOfferRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "parkId", "originalExperienceId", "originalEntitlementId", "experienceId", "targetedTime", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "getOriginalExperienceId", "getOriginalEntitlementId", "getExperienceId", "getTargetedTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyExperienceOfferRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String originalEntitlementId;

    @NotNull
    private final String originalExperienceId;

    @NotNull
    private final String parkId;

    @NotNull
    private final String targetedTime;

    public PlanningModifyExperienceOfferRequest(@NotNull LocalDate localDate, @NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(str2, "originalExperienceId");
        Intrinsics.checkNotNullParameter(str3, "originalEntitlementId");
        Intrinsics.checkNotNullParameter(str4, "experienceId");
        Intrinsics.checkNotNullParameter(str5, "targetedTime");
        this.date = localDate;
        this.guestIds = list;
        this.parkId = str;
        this.originalExperienceId = str2;
        this.originalEntitlementId = str3;
        this.experienceId = str4;
        this.targetedTime = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyExperienceOfferRequest copy$default(PlanningModifyExperienceOfferRequest planningModifyExperienceOfferRequest, LocalDate localDate, List list, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyExperienceOfferRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningModifyExperienceOfferRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str = planningModifyExperienceOfferRequest.parkId;
        }
        if ((i & 8) != 0) {
            str2 = planningModifyExperienceOfferRequest.originalExperienceId;
        }
        if ((i & 16) != 0) {
            str3 = planningModifyExperienceOfferRequest.originalEntitlementId;
        }
        if ((i & 32) != 0) {
            str4 = planningModifyExperienceOfferRequest.experienceId;
        }
        if ((i & 64) != 0) {
            str5 = planningModifyExperienceOfferRequest.targetedTime;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str;
        return planningModifyExperienceOfferRequest.copy(localDate, list, str9, str2, str8, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOriginalEntitlementId() {
        return this.originalEntitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTargetedTime() {
        return this.targetedTime;
    }

    @NotNull
    public final PlanningModifyExperienceOfferRequest copy(@NotNull LocalDate date, @NotNull List<String> guestIds, @NotNull String parkId, @NotNull String originalExperienceId, @NotNull String originalEntitlementId, @NotNull String experienceId, @NotNull String targetedTime) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(originalExperienceId, "originalExperienceId");
        Intrinsics.checkNotNullParameter(originalEntitlementId, "originalEntitlementId");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(targetedTime, "targetedTime");
        return new PlanningModifyExperienceOfferRequest(date, guestIds, parkId, originalExperienceId, originalEntitlementId, experienceId, targetedTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyExperienceOfferRequest)) {
            return false;
        }
        PlanningModifyExperienceOfferRequest planningModifyExperienceOfferRequest = (PlanningModifyExperienceOfferRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyExperienceOfferRequest.date) && Intrinsics.areEqual(this.guestIds, planningModifyExperienceOfferRequest.guestIds) && Intrinsics.areEqual(this.parkId, planningModifyExperienceOfferRequest.parkId) && Intrinsics.areEqual(this.originalExperienceId, planningModifyExperienceOfferRequest.originalExperienceId) && Intrinsics.areEqual(this.originalEntitlementId, planningModifyExperienceOfferRequest.originalEntitlementId) && Intrinsics.areEqual(this.experienceId, planningModifyExperienceOfferRequest.experienceId) && Intrinsics.areEqual(this.targetedTime, planningModifyExperienceOfferRequest.targetedTime);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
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
    public final String getOriginalEntitlementId() {
        return this.originalEntitlementId;
    }

    @NotNull
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getTargetedTime() {
        return this.targetedTime;
    }

    public int hashCode() {
        return (((((((((((this.date.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.originalExperienceId.hashCode()) * 31) + this.originalEntitlementId.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.targetedTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyExperienceOfferRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", parkId=" + this.parkId + ", originalExperienceId=" + this.originalExperienceId + ", originalEntitlementId=" + this.originalEntitlementId + ", experienceId=" + this.experienceId + ", targetedTime=" + this.targetedTime + ")";
    }
}
