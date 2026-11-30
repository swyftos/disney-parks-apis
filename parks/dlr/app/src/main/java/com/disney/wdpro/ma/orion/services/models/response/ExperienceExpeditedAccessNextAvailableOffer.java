package com.disney.wdpro.ma.orion.services.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccessNextAvailableOffer;", "", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceExpeditedAccessNextAvailableOffer {

    @Nullable
    private final LocalTime endTime;

    @Nullable
    private final LocalTime startTime;

    public ExperienceExpeditedAccessNextAvailableOffer(@Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
        this.startTime = localTime;
        this.endTime = localTime2;
    }

    public static /* synthetic */ ExperienceExpeditedAccessNextAvailableOffer copy$default(ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = experienceExpeditedAccessNextAvailableOffer.startTime;
        }
        if ((i & 2) != 0) {
            localTime2 = experienceExpeditedAccessNextAvailableOffer.endTime;
        }
        return experienceExpeditedAccessNextAvailableOffer.copy(localTime, localTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final ExperienceExpeditedAccessNextAvailableOffer copy(@Nullable LocalTime startTime, @Nullable LocalTime endTime) {
        return new ExperienceExpeditedAccessNextAvailableOffer(startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceExpeditedAccessNextAvailableOffer)) {
            return false;
        }
        ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer = (ExperienceExpeditedAccessNextAvailableOffer) other;
        return Intrinsics.areEqual(this.startTime, experienceExpeditedAccessNextAvailableOffer.startTime) && Intrinsics.areEqual(this.endTime, experienceExpeditedAccessNextAvailableOffer.endTime);
    }

    @Nullable
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        LocalTime localTime = this.startTime;
        int iHashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        LocalTime localTime2 = this.endTime;
        return iHashCode + (localTime2 != null ? localTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceExpeditedAccessNextAvailableOffer(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
