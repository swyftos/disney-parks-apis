package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "", "currentExperience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "preferredExperiences", "", "experiences", "closedExperiences", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurrentExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "getPreferredExperiences", "()Ljava/util/List;", "getExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModificationExperiences {

    @NotNull
    private final List<OrionModificationExperience> closedExperiences;

    @Nullable
    private final OrionModificationExperience currentExperience;

    @NotNull
    private final List<OrionModificationExperience> experiences;

    @NotNull
    private final List<OrionModificationExperience> preferredExperiences;

    public OrionModificationExperiences(@Nullable OrionModificationExperience orionModificationExperience, @NotNull List<OrionModificationExperience> list, @NotNull List<OrionModificationExperience> list2, @NotNull List<OrionModificationExperience> list3) {
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "experiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
        this.currentExperience = orionModificationExperience;
        this.preferredExperiences = list;
        this.experiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionModificationExperiences copy$default(OrionModificationExperiences orionModificationExperiences, OrionModificationExperience orionModificationExperience, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            orionModificationExperience = orionModificationExperiences.currentExperience;
        }
        if ((i & 2) != 0) {
            list = orionModificationExperiences.preferredExperiences;
        }
        if ((i & 4) != 0) {
            list2 = orionModificationExperiences.experiences;
        }
        if ((i & 8) != 0) {
            list3 = orionModificationExperiences.closedExperiences;
        }
        return orionModificationExperiences.copy(orionModificationExperience, list, list2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<OrionModificationExperience> component2() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<OrionModificationExperience> component3() {
        return this.experiences;
    }

    @NotNull
    public final List<OrionModificationExperience> component4() {
        return this.closedExperiences;
    }

    @NotNull
    public final OrionModificationExperiences copy(@Nullable OrionModificationExperience currentExperience, @NotNull List<OrionModificationExperience> preferredExperiences, @NotNull List<OrionModificationExperience> experiences, @NotNull List<OrionModificationExperience> closedExperiences) {
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
        return new OrionModificationExperiences(currentExperience, preferredExperiences, experiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModificationExperiences)) {
            return false;
        }
        OrionModificationExperiences orionModificationExperiences = (OrionModificationExperiences) other;
        return Intrinsics.areEqual(this.currentExperience, orionModificationExperiences.currentExperience) && Intrinsics.areEqual(this.preferredExperiences, orionModificationExperiences.preferredExperiences) && Intrinsics.areEqual(this.experiences, orionModificationExperiences.experiences) && Intrinsics.areEqual(this.closedExperiences, orionModificationExperiences.closedExperiences);
    }

    @NotNull
    public final List<OrionModificationExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final OrionModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<OrionModificationExperience> getExperiences() {
        return this.experiences;
    }

    @NotNull
    public final List<OrionModificationExperience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        OrionModificationExperience orionModificationExperience = this.currentExperience;
        return ((((((orionModificationExperience == null ? 0 : orionModificationExperience.hashCode()) * 31) + this.preferredExperiences.hashCode()) * 31) + this.experiences.hashCode()) * 31) + this.closedExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionModificationExperiences(currentExperience=" + this.currentExperience + ", preferredExperiences=" + this.preferredExperiences + ", experiences=" + this.experiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
