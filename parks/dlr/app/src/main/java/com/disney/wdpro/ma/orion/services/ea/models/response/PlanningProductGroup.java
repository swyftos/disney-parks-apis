package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup;", "", "parks", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup$Parks;", "bundleExperienceProducts", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct;", "individualExperienceProducts", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ExperienceProduct;", "available", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup$Parks;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "getParks", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup$Parks;", "getBundleExperienceProducts", "()Ljava/util/List;", "getIndividualExperienceProducts", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup$Parks;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup;", "equals", "other", "hashCode", "", "toString", "", "Parks", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningProductGroup {

    @Nullable
    private final Boolean available;

    @Nullable
    private final List<BundleExperienceProduct> bundleExperienceProducts;

    @Nullable
    private final List<ExperienceProduct> individualExperienceProducts;

    @Nullable
    private final Parks parks;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningProductGroup$Parks;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public PlanningProductGroup(@Nullable Parks parks, @Nullable List<BundleExperienceProduct> list, @Nullable List<ExperienceProduct> list2, @Nullable Boolean bool) {
        this.parks = parks;
        this.bundleExperienceProducts = list;
        this.individualExperienceProducts = list2;
        this.available = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningProductGroup copy$default(PlanningProductGroup planningProductGroup, Parks parks, List list, List list2, Boolean bool, int i, Object obj) {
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
            bool = planningProductGroup.available;
        }
        return planningProductGroup.copy(parks, list, list2, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parks getParks() {
        return this.parks;
    }

    @Nullable
    public final List<BundleExperienceProduct> component2() {
        return this.bundleExperienceProducts;
    }

    @Nullable
    public final List<ExperienceProduct> component3() {
        return this.individualExperienceProducts;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final PlanningProductGroup copy(@Nullable Parks parks, @Nullable List<BundleExperienceProduct> bundleExperienceProducts, @Nullable List<ExperienceProduct> individualExperienceProducts, @Nullable Boolean available) {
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
        return this.parks == planningProductGroup.parks && Intrinsics.areEqual(this.bundleExperienceProducts, planningProductGroup.bundleExperienceProducts) && Intrinsics.areEqual(this.individualExperienceProducts, planningProductGroup.individualExperienceProducts) && Intrinsics.areEqual(this.available, planningProductGroup.available);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final List<BundleExperienceProduct> getBundleExperienceProducts() {
        return this.bundleExperienceProducts;
    }

    @Nullable
    public final List<ExperienceProduct> getIndividualExperienceProducts() {
        return this.individualExperienceProducts;
    }

    @Nullable
    public final Parks getParks() {
        return this.parks;
    }

    public int hashCode() {
        Parks parks = this.parks;
        int iHashCode = (parks == null ? 0 : parks.hashCode()) * 31;
        List<BundleExperienceProduct> list = this.bundleExperienceProducts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ExperienceProduct> list2 = this.individualExperienceProducts;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.available;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningProductGroup(parks=" + this.parks + ", bundleExperienceProducts=" + this.bundleExperienceProducts + ", individualExperienceProducts=" + this.individualExperienceProducts + ", available=" + this.available + ")";
    }
}
