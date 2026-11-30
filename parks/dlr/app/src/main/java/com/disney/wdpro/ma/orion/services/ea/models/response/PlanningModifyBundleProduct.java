package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JD\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct;", "", "parks", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct$Parks;", "products", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct;", "available", "", "subtotal", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct$Parks;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Float;)V", "getParks", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct$Parks;", "getProducts", "()Ljava/util/List;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSubtotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct$Parks;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Float;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct;", "equals", "other", "hashCode", "", "toString", "", "Parks", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyBundleProduct {

    @Nullable
    private final Boolean available;

    @Nullable
    private final Parks parks;

    @Nullable
    private final List<BundleExperienceProduct> products;

    @Nullable
    private final Float subtotal;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyBundleProduct$Parks;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public PlanningModifyBundleProduct(@Nullable Parks parks, @Nullable List<BundleExperienceProduct> list, @Nullable Boolean bool, @Nullable Float f) {
        this.parks = parks;
        this.products = list;
        this.available = bool;
        this.subtotal = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyBundleProduct copy$default(PlanningModifyBundleProduct planningModifyBundleProduct, Parks parks, List list, Boolean bool, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            parks = planningModifyBundleProduct.parks;
        }
        if ((i & 2) != 0) {
            list = planningModifyBundleProduct.products;
        }
        if ((i & 4) != 0) {
            bool = planningModifyBundleProduct.available;
        }
        if ((i & 8) != 0) {
            f = planningModifyBundleProduct.subtotal;
        }
        return planningModifyBundleProduct.copy(parks, list, bool, f);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parks getParks() {
        return this.parks;
    }

    @Nullable
    public final List<BundleExperienceProduct> component2() {
        return this.products;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final PlanningModifyBundleProduct copy(@Nullable Parks parks, @Nullable List<BundleExperienceProduct> products, @Nullable Boolean available, @Nullable Float subtotal) {
        return new PlanningModifyBundleProduct(parks, products, available, subtotal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyBundleProduct)) {
            return false;
        }
        PlanningModifyBundleProduct planningModifyBundleProduct = (PlanningModifyBundleProduct) other;
        return this.parks == planningModifyBundleProduct.parks && Intrinsics.areEqual(this.products, planningModifyBundleProduct.products) && Intrinsics.areEqual(this.available, planningModifyBundleProduct.available) && Intrinsics.areEqual(this.subtotal, planningModifyBundleProduct.subtotal);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final Parks getParks() {
        return this.parks;
    }

    @Nullable
    public final List<BundleExperienceProduct> getProducts() {
        return this.products;
    }

    @Nullable
    public final Float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        Parks parks = this.parks;
        int iHashCode = (parks == null ? 0 : parks.hashCode()) * 31;
        List<BundleExperienceProduct> list = this.products;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.available;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f = this.subtotal;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyBundleProduct(parks=" + this.parks + ", products=" + this.products + ", available=" + this.available + ", subtotal=" + this.subtotal + ")";
    }
}
