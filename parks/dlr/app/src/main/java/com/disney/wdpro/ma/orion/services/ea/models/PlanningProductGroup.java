package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup;", "", "parks", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup$Parks;", "bundleExperienceProducts", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct;", "individualExperienceProducts", "Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct;", "available", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup$Parks;Ljava/util/List;Ljava/util/List;Z)V", "getParks", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup$Parks;", "getBundleExperienceProducts", "()Ljava/util/List;", "getIndividualExperienceProducts", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Parks", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningProductGroup {
    private final boolean available;

    @NotNull
    private final List<BundleExperienceProduct> bundleExperienceProducts;

    @NotNull
    private final List<ExperienceProduct> individualExperienceProducts;

    @NotNull
    private final Parks parks;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningProductGroup$Parks;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Parks {
        MAGIC_KINGDOM,
        EPCOT,
        HOLLYWOOD_STUDIOS,
        ANIMAL_KINGDOM,
        DISNEYLAND,
        CALIFORNIA_ADVENTURE_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Parks> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningProductGroup(@NotNull Parks parks, @NotNull List<BundleExperienceProduct> list, @NotNull List<ExperienceProduct> list2, boolean z) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(list, "bundleExperienceProducts");
        Intrinsics.checkNotNullParameter(list2, "individualExperienceProducts");
        this.parks = parks;
        this.bundleExperienceProducts = list;
        this.individualExperienceProducts = list2;
        this.available = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningProductGroup copy$default(PlanningProductGroup planningProductGroup, Parks parks, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            parks = planningProductGroup.parks;
        }
        if ((i & 2) != 0) {
            list = planningProductGroup.bundleExperienceProducts;
        }
        if ((i & 4) != 0) {
            list2 = planningProductGroup.individualExperienceProducts;
        }
        if ((i & 8) != 0) {
            z = planningProductGroup.available;
        }
        return planningProductGroup.copy(parks, list, list2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parks getParks() {
        return this.parks;
    }

    @NotNull
    public final List<BundleExperienceProduct> component2() {
        return this.bundleExperienceProducts;
    }

    @NotNull
    public final List<ExperienceProduct> component3() {
        return this.individualExperienceProducts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final PlanningProductGroup copy(@NotNull Parks parks, @NotNull List<BundleExperienceProduct> bundleExperienceProducts, @NotNull List<ExperienceProduct> individualExperienceProducts, boolean available) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(bundleExperienceProducts, "bundleExperienceProducts");
        Intrinsics.checkNotNullParameter(individualExperienceProducts, "individualExperienceProducts");
        return new PlanningProductGroup(parks, bundleExperienceProducts, individualExperienceProducts, available);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningProductGroup)) {
            return false;
        }
        PlanningProductGroup planningProductGroup = (PlanningProductGroup) other;
        return this.parks == planningProductGroup.parks && Intrinsics.areEqual(this.bundleExperienceProducts, planningProductGroup.bundleExperienceProducts) && Intrinsics.areEqual(this.individualExperienceProducts, planningProductGroup.individualExperienceProducts) && this.available == planningProductGroup.available;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final List<BundleExperienceProduct> getBundleExperienceProducts() {
        return this.bundleExperienceProducts;
    }

    @NotNull
    public final List<ExperienceProduct> getIndividualExperienceProducts() {
        return this.individualExperienceProducts;
    }

    @NotNull
    public final Parks getParks() {
        return this.parks;
    }

    public int hashCode() {
        return (((((this.parks.hashCode() * 31) + this.bundleExperienceProducts.hashCode()) * 31) + this.individualExperienceProducts.hashCode()) * 31) + Boolean.hashCode(this.available);
    }

    @NotNull
    public String toString() {
        return "PlanningProductGroup(parks=" + this.parks + ", bundleExperienceProducts=" + this.bundleExperienceProducts + ", individualExperienceProducts=" + this.individualExperienceProducts + ", available=" + this.available + ")";
    }
}
