package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningExperiencesResponse;", "", "experiences", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningExperience;", "<init>", "(Ljava/util/List;)V", "getExperiences", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningExperiencesResponse {

    @Nullable
    private final List<PlanningExperience> experiences;

    public PlanningExperiencesResponse(@Nullable List<PlanningExperience> list) {
        this.experiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningExperiencesResponse copy$default(PlanningExperiencesResponse planningExperiencesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningExperiencesResponse.experiences;
        }
        return planningExperiencesResponse.copy(list);
    }

    @Nullable
    public final List<PlanningExperience> component1() {
        return this.experiences;
    }

    @NotNull
    public final PlanningExperiencesResponse copy(@Nullable List<PlanningExperience> experiences) {
        return new PlanningExperiencesResponse(experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlanningExperiencesResponse) && Intrinsics.areEqual(this.experiences, ((PlanningExperiencesResponse) other).experiences);
    }

    @Nullable
    public final List<PlanningExperience> getExperiences() {
        return this.experiences;
    }

    public int hashCode() {
        List<PlanningExperience> list = this.experiences;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningExperiencesResponse(experiences=" + this.experiences + ")";
    }
}
