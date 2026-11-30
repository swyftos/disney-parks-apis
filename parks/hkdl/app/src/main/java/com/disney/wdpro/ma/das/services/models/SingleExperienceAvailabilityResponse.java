package com.disney.wdpro.ma.das.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/SingleExperienceAvailabilityResponse;", "", "experience", "Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability;", "<init>", "(Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability;)V", "getExperience", "()Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SingleExperienceAvailabilityResponse {
    private final ExperienceAvailability experience;

    public SingleExperienceAvailabilityResponse(ExperienceAvailability experienceAvailability) {
        Intrinsics.checkNotNullParameter(experienceAvailability, "experience");
        this.experience = experienceAvailability;
    }

    public static /* synthetic */ SingleExperienceAvailabilityResponse copy$default(SingleExperienceAvailabilityResponse singleExperienceAvailabilityResponse, ExperienceAvailability experienceAvailability, int i, Object obj) {
        if ((i & 1) != 0) {
            experienceAvailability = singleExperienceAvailabilityResponse.experience;
        }
        return singleExperienceAvailabilityResponse.copy(experienceAvailability);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExperienceAvailability getExperience() {
        return this.experience;
    }

    public final SingleExperienceAvailabilityResponse copy(ExperienceAvailability experience) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        return new SingleExperienceAvailabilityResponse(experience);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SingleExperienceAvailabilityResponse) && Intrinsics.areEqual(this.experience, ((SingleExperienceAvailabilityResponse) other).experience);
    }

    public final ExperienceAvailability getExperience() {
        return this.experience;
    }

    public int hashCode() {
        return this.experience.hashCode();
    }

    public String toString() {
        return "SingleExperienceAvailabilityResponse(experience=" + this.experience + ")";
    }
}
