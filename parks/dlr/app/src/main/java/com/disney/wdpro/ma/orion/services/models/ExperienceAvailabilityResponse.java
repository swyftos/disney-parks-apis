package com.disney.wdpro.ma.orion.services.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/ExperienceAvailabilityResponse;", "", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/services/models/Experience;", "availableExperiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/models/ClosedExperience;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailabilityResponse {

    @NotNull
    private final List<Experience> availableExperiences;

    @NotNull
    private final List<ClosedExperience> closedExperiences;

    @NotNull
    private final List<Experience> preferredExperiences;

    public ExperienceAvailabilityResponse(@NotNull List<Experience> list, @NotNull List<Experience> list2, @NotNull List<ClosedExperience> list3) {
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "availableExperiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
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

    @NotNull
    public final List<Experience> component1() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<Experience> component2() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<ClosedExperience> component3() {
        return this.closedExperiences;
    }

    @NotNull
    public final ExperienceAvailabilityResponse copy(@NotNull List<Experience> preferredExperiences, @NotNull List<Experience> availableExperiences, @NotNull List<ClosedExperience> closedExperiences) {
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(availableExperiences, "availableExperiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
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

    @NotNull
    public final List<Experience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<ClosedExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @NotNull
    public final List<Experience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        return (((this.preferredExperiences.hashCode() * 31) + this.availableExperiences.hashCode()) * 31) + this.closedExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailabilityResponse(preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
