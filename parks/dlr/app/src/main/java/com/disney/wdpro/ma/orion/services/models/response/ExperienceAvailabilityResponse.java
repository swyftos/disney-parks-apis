package com.disney.wdpro.ma.orion.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J?\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceAvailabilityResponse;", "", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/services/models/response/Experience;", "availableExperiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailabilityResponse {

    @Nullable
    private final List<Experience> availableExperiences;

    @Nullable
    private final List<ClosedExperience> closedExperiences;

    @Nullable
    private final List<Experience> preferredExperiences;

    public ExperienceAvailabilityResponse(@Nullable List<Experience> list, @Nullable List<Experience> list2, @Nullable List<ClosedExperience> list3) {
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExperienceAvailabilityResponse copy$default(ExperienceAvailabilityResponse experienceAvailabilityResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = experienceAvailabilityResponse.preferredExperiences;
        }
        if ((i & 2) != 0) {
            list2 = experienceAvailabilityResponse.availableExperiences;
        }
        if ((i & 4) != 0) {
            list3 = experienceAvailabilityResponse.closedExperiences;
        }
        return experienceAvailabilityResponse.copy(list, list2, list3);
    }

    @Nullable
    public final List<Experience> component1() {
        return this.preferredExperiences;
    }

    @Nullable
    public final List<Experience> component2() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ClosedExperience> component3() {
        return this.closedExperiences;
    }

    @NotNull
    public final ExperienceAvailabilityResponse copy(@Nullable List<Experience> preferredExperiences, @Nullable List<Experience> availableExperiences, @Nullable List<ClosedExperience> closedExperiences) {
        return new ExperienceAvailabilityResponse(preferredExperiences, availableExperiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceAvailabilityResponse)) {
            return false;
        }
        ExperienceAvailabilityResponse experienceAvailabilityResponse = (ExperienceAvailabilityResponse) other;
        return Intrinsics.areEqual(this.preferredExperiences, experienceAvailabilityResponse.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, experienceAvailabilityResponse.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, experienceAvailabilityResponse.closedExperiences);
    }

    @Nullable
    public final List<Experience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ClosedExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final List<Experience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        List<Experience> list = this.preferredExperiences;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Experience> list2 = this.availableExperiences;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ClosedExperience> list3 = this.closedExperiences;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailabilityResponse(preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
