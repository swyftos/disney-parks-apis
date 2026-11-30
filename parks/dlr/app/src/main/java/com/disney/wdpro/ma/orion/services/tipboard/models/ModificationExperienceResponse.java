package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ModificationExperienceResponse;", "", "currentExperience", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ModificationExperience;", "preferredExperiences", "", "availableExperiences", "closedExperiences", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/ModificationExperience;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurrentExperience", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ModificationExperience;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationExperienceResponse {

    @NotNull
    private final List<ModificationExperience> availableExperiences;

    @NotNull
    private final List<ModificationExperience> closedExperiences;

    @NotNull
    private final ModificationExperience currentExperience;

    @NotNull
    private final List<ModificationExperience> preferredExperiences;

    public ModificationExperienceResponse(@NotNull ModificationExperience modificationExperience, @NotNull List<ModificationExperience> list, @NotNull List<ModificationExperience> list2, @NotNull List<ModificationExperience> list3) {
        Intrinsics.checkNotNullParameter(modificationExperience, "currentExperience");
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "availableExperiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<ModificationExperience> component2() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<ModificationExperience> component3() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<ModificationExperience> component4() {
        return this.closedExperiences;
    }

    @NotNull
    public final ModificationExperienceResponse copy(@NotNull ModificationExperience currentExperience, @NotNull List<ModificationExperience> preferredExperiences, @NotNull List<ModificationExperience> availableExperiences, @NotNull List<ModificationExperience> closedExperiences) {
        Intrinsics.checkNotNullParameter(currentExperience, "currentExperience");
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(availableExperiences, "availableExperiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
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

    @NotNull
    public final List<ModificationExperience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<ModificationExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @NotNull
    public final ModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<ModificationExperience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        return (((((this.currentExperience.hashCode() * 31) + this.preferredExperiences.hashCode()) * 31) + this.availableExperiences.hashCode()) * 31) + this.closedExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModificationExperienceResponse(currentExperience=" + this.currentExperience + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
