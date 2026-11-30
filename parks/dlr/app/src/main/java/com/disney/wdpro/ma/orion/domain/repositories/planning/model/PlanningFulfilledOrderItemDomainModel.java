package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003Jn\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningFulfilledOrderItemDomainModel;", "", "id", "", "date", "Ljava/time/LocalDate;", "planningProduct", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", EADetailsManagerImpl.GUEST_IDS, "", "pricePer", "", "subtotal", "experiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningFulfilledProductExperienceDomainModel;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSubtotal", "getExperiences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningFulfilledOrderItemDomainModel;", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledOrderItemDomainModel {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<PlanningFulfilledProductExperienceDomainModel> experiences;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String id;

    @Nullable
    private final PlanningOrderProductDomainModel planningProduct;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final Float subtotal;

    public PlanningFulfilledOrderItemDomainModel(@Nullable String str, @Nullable LocalDate localDate, @Nullable PlanningOrderProductDomainModel planningOrderProductDomainModel, @Nullable List<String> list, @Nullable Float f, @Nullable Float f2, @Nullable List<PlanningFulfilledProductExperienceDomainModel> list2) {
        this.id = str;
        this.date = localDate;
        this.planningProduct = planningOrderProductDomainModel;
        this.guestIds = list;
        this.pricePer = f;
        this.subtotal = f2;
        this.experiences = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningFulfilledOrderItemDomainModel copy$default(PlanningFulfilledOrderItemDomainModel planningFulfilledOrderItemDomainModel, String str, LocalDate localDate, PlanningOrderProductDomainModel planningOrderProductDomainModel, List list, Float f, Float f2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningFulfilledOrderItemDomainModel.id;
        }
        if ((i & 2) != 0) {
            localDate = planningFulfilledOrderItemDomainModel.date;
        }
        if ((i & 4) != 0) {
            planningOrderProductDomainModel = planningFulfilledOrderItemDomainModel.planningProduct;
        }
        if ((i & 8) != 0) {
            list = planningFulfilledOrderItemDomainModel.guestIds;
        }
        if ((i & 16) != 0) {
            f = planningFulfilledOrderItemDomainModel.pricePer;
        }
        if ((i & 32) != 0) {
            f2 = planningFulfilledOrderItemDomainModel.subtotal;
        }
        if ((i & 64) != 0) {
            list2 = planningFulfilledOrderItemDomainModel.experiences;
        }
        Float f3 = f2;
        List list3 = list2;
        Float f4 = f;
        PlanningOrderProductDomainModel planningOrderProductDomainModel2 = planningOrderProductDomainModel;
        return planningFulfilledOrderItemDomainModel.copy(str, localDate, planningOrderProductDomainModel2, list, f4, f3, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningOrderProductDomainModel getPlanningProduct() {
        return this.planningProduct;
    }

    @Nullable
    public final List<String> component4() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperienceDomainModel> component7() {
        return this.experiences;
    }

    @NotNull
    public final PlanningFulfilledOrderItemDomainModel copy(@Nullable String id, @Nullable LocalDate date, @Nullable PlanningOrderProductDomainModel planningProduct, @Nullable List<String> guestIds, @Nullable Float pricePer, @Nullable Float subtotal, @Nullable List<PlanningFulfilledProductExperienceDomainModel> experiences) {
        return new PlanningFulfilledOrderItemDomainModel(id, date, planningProduct, guestIds, pricePer, subtotal, experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledOrderItemDomainModel)) {
            return false;
        }
        PlanningFulfilledOrderItemDomainModel planningFulfilledOrderItemDomainModel = (PlanningFulfilledOrderItemDomainModel) other;
        return Intrinsics.areEqual(this.id, planningFulfilledOrderItemDomainModel.id) && Intrinsics.areEqual(this.date, planningFulfilledOrderItemDomainModel.date) && Intrinsics.areEqual(this.planningProduct, planningFulfilledOrderItemDomainModel.planningProduct) && Intrinsics.areEqual(this.guestIds, planningFulfilledOrderItemDomainModel.guestIds) && Intrinsics.areEqual(this.pricePer, planningFulfilledOrderItemDomainModel.pricePer) && Intrinsics.areEqual(this.subtotal, planningFulfilledOrderItemDomainModel.subtotal) && Intrinsics.areEqual(this.experiences, planningFulfilledOrderItemDomainModel.experiences);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperienceDomainModel> getExperiences() {
        return this.experiences;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PlanningOrderProductDomainModel getPlanningProduct() {
        return this.planningProduct;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final Float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        PlanningOrderProductDomainModel planningOrderProductDomainModel = this.planningProduct;
        int iHashCode3 = (iHashCode2 + (planningOrderProductDomainModel == null ? 0 : planningOrderProductDomainModel.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.subtotal;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        List<PlanningFulfilledProductExperienceDomainModel> list2 = this.experiences;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledOrderItemDomainModel(id=" + this.id + ", date=" + this.date + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", subtotal=" + this.subtotal + ", experiences=" + this.experiences + ")";
    }
}
