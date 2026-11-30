package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003JK\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;", "", "currentExperience", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;", "preferredExperiences", "", "availableExperiences", "closedExperiences", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurrentExperience", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationExperienceResponse {

    @Nullable
    private final List<ModificationExperience> availableExperiences;

    @Nullable
    private final List<ModificationExperience> closedExperiences;

    @Nullable
    private final ModificationExperience currentExperience;

    @Nullable
    private final List<ModificationExperience> preferredExperiences;

    public ModificationExperienceResponse(@Nullable ModificationExperience modificationExperience, @Nullable List<ModificationExperience> list, @Nullable List<ModificationExperience> list2, @Nullable List<ModificationExperience> list3) {
        this.currentExperience = modificationExperience;
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationExperienceResponse copy$default(ModificationExperienceResponse modificationExperienceResponse, ModificationExperience modificationExperience, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            modificationExperience = modificationExperienceResponse.currentExperience;
        }
        if ((i & 2) != 0) {
            list = modificationExperienceResponse.preferredExperiences;
        }
        if ((i & 4) != 0) {
            list2 = modificationExperienceResponse.availableExperiences;
        }
        if ((i & 8) != 0) {
            list3 = modificationExperienceResponse.closedExperiences;
        }
        return modificationExperienceResponse.copy(modificationExperience, list, list2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @Nullable
    public final List<ModificationExperience> component2() {
        return this.preferredExperiences;
    }

    @Nullable
    public final List<ModificationExperience> component3() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ModificationExperience> component4() {
        return this.closedExperiences;
    }

    @NotNull
    public final ModificationExperienceResponse copy(@Nullable ModificationExperience currentExperience, @Nullable List<ModificationExperience> preferredExperiences, @Nullable List<ModificationExperience> availableExperiences, @Nullable List<ModificationExperience> closedExperiences) {
        return new ModificationExperienceResponse(currentExperience, preferredExperiences, availableExperiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationExperienceResponse)) {
            return false;
        }
        ModificationExperienceResponse modificationExperienceResponse = (ModificationExperienceResponse) other;
        return Intrinsics.areEqual(this.currentExperience, modificationExperienceResponse.currentExperience) && Intrinsics.areEqual(this.preferredExperiences, modificationExperienceResponse.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, modificationExperienceResponse.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, modificationExperienceResponse.closedExperiences);
    }

    @Nullable
    public final List<ModificationExperience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ModificationExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final ModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @Nullable
    public final List<ModificationExperience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        ModificationExperience modificationExperience = this.currentExperience;
        int iHashCode = (modificationExperience == null ? 0 : modificationExperience.hashCode()) * 31;
        List<ModificationExperience> list = this.preferredExperiences;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ModificationExperience> list2 = this.availableExperiences;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ModificationExperience> list3 = this.closedExperiences;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModificationExperienceResponse(currentExperience=" + this.currentExperience + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
