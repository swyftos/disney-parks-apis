package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyBundleProduct;", "", "parks", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyBundleProduct$Parks;", "products", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct;", "available", "", "subtotal", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyBundleProduct$Parks;Ljava/util/List;ZF)V", "getParks", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyBundleProduct$Parks;", "getProducts", "()Ljava/util/List;", "getAvailable", "()Z", "getSubtotal", "()F", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Parks", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyBundleProduct {
    private final boolean available;

    @NotNull
    private final Parks parks;

    @NotNull
    private final List<BundleExperienceProduct> products;
    private final float subtotal;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyBundleProduct$Parks;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public PlanningModifyBundleProduct(@NotNull Parks parks, @NotNull List<BundleExperienceProduct> list, boolean z, float f) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(list, "products");
        this.parks = parks;
        this.products = list;
        this.available = z;
        this.subtotal = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyBundleProduct copy$default(PlanningModifyBundleProduct planningModifyBundleProduct, Parks parks, List list, boolean z, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            parks = planningModifyBundleProduct.parks;
        }
        if ((i & 2) != 0) {
            list = planningModifyBundleProduct.products;
        }
        if ((i & 4) != 0) {
            z = planningModifyBundleProduct.available;
        }
        if ((i & 8) != 0) {
            f = planningModifyBundleProduct.subtotal;
        }
        return planningModifyBundleProduct.copy(parks, list, z, f);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parks getParks() {
        return this.parks;
    }

    @NotNull
    public final List<BundleExperienceProduct> component2() {
        return this.products;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final PlanningModifyBundleProduct copy(@NotNull Parks parks, @NotNull List<BundleExperienceProduct> products, boolean available, float subtotal) {
        Intrinsics.checkNotNullParameter(parks, "parks");
        Intrinsics.checkNotNullParameter(products, "products");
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
        return this.parks == planningModifyBundleProduct.parks && Intrinsics.areEqual(this.products, planningModifyBundleProduct.products) && this.available == planningModifyBundleProduct.available && Float.compare(this.subtotal, planningModifyBundleProduct.subtotal) == 0;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final Parks getParks() {
        return this.parks;
    }

    @NotNull
    public final List<BundleExperienceProduct> getProducts() {
        return this.products;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        return (((((this.parks.hashCode() * 31) + this.products.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + Float.hashCode(this.subtotal);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyBundleProduct(parks=" + this.parks + ", products=" + this.products + ", available=" + this.available + ", subtotal=" + this.subtotal + ")";
    }
}
