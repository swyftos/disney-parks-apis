package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseExperiencesResponse;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuest;", "currentExperienceProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct;", "experiences", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct;Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "getCurrentExperienceProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct;", "getExperiences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseExperiencesResponse {

    @Nullable
    private final ModExperienceProduct currentExperienceProduct;

    @Nullable
    private final List<ModExperienceProduct> experiences;

    @Nullable
    private final List<PlanningGuest> guests;

    public PlanningModifyPurchaseExperiencesResponse(@Nullable List<PlanningGuest> list, @Nullable ModExperienceProduct modExperienceProduct, @Nullable List<ModExperienceProduct> list2) {
        this.guests = list;
        this.currentExperienceProduct = modExperienceProduct;
        this.experiences = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseExperiencesResponse copy$default(PlanningModifyPurchaseExperiencesResponse planningModifyPurchaseExperiencesResponse, List list, ModExperienceProduct modExperienceProduct, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningModifyPurchaseExperiencesResponse.guests;
        }
        if ((i & 2) != 0) {
            modExperienceProduct = planningModifyPurchaseExperiencesResponse.currentExperienceProduct;
        }
        if ((i & 4) != 0) {
            list2 = planningModifyPurchaseExperiencesResponse.experiences;
        }
        return planningModifyPurchaseExperiencesResponse.copy(list, modExperienceProduct, list2);
    }

    @Nullable
    public final List<PlanningGuest> component1() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModExperienceProduct getCurrentExperienceProduct() {
        return this.currentExperienceProduct;
    }

    @Nullable
    public final List<ModExperienceProduct> component3() {
        return this.experiences;
    }

    @NotNull
    public final PlanningModifyPurchaseExperiencesResponse copy(@Nullable List<PlanningGuest> guests, @Nullable ModExperienceProduct currentExperienceProduct, @Nullable List<ModExperienceProduct> experiences) {
        return new PlanningModifyPurchaseExperiencesResponse(guests, currentExperienceProduct, experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseExperiencesResponse)) {
            return false;
        }
        PlanningModifyPurchaseExperiencesResponse planningModifyPurchaseExperiencesResponse = (PlanningModifyPurchaseExperiencesResponse) other;
        return Intrinsics.areEqual(this.guests, planningModifyPurchaseExperiencesResponse.guests) && Intrinsics.areEqual(this.currentExperienceProduct, planningModifyPurchaseExperiencesResponse.currentExperienceProduct) && Intrinsics.areEqual(this.experiences, planningModifyPurchaseExperiencesResponse.experiences);
    }

    @Nullable
    public final ModExperienceProduct getCurrentExperienceProduct() {
        return this.currentExperienceProduct;
    }

    @Nullable
    public final List<ModExperienceProduct> getExperiences() {
        return this.experiences;
    }

    @Nullable
    public final List<PlanningGuest> getGuests() {
        return this.guests;
    }

    public int hashCode() {
        List<PlanningGuest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ModExperienceProduct modExperienceProduct = this.currentExperienceProduct;
        int iHashCode2 = (iHashCode + (modExperienceProduct == null ? 0 : modExperienceProduct.hashCode())) * 31;
        List<ModExperienceProduct> list2 = this.experiences;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseExperiencesResponse(guests=" + this.guests + ", currentExperienceProduct=" + this.currentExperienceProduct + ", experiences=" + this.experiences + ")";
    }
}
