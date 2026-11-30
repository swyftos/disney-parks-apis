package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003Jz\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrderItem;", "", "id", "", "date", "Ljava/time/LocalDate;", "planningProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "guestIds", "", "pricePer", "", "subtotal", "total", "experiences", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledProductExperience;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSubtotal", "getTotal", "getExperiences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrderItem;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledOrderItem {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<PlanningFulfilledProductExperience> experiences;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String id;

    @Nullable
    private final PlanningOrderProduct planningProduct;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final Float subtotal;

    @Nullable
    private final Float total;

    public PlanningFulfilledOrderItem(@Nullable String str, @Nullable LocalDate localDate, @Nullable PlanningOrderProduct planningOrderProduct, @Nullable List<String> list, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable List<PlanningFulfilledProductExperience> list2) {
        this.id = str;
        this.date = localDate;
        this.planningProduct = planningOrderProduct;
        this.guestIds = list;
        this.pricePer = f;
        this.subtotal = f2;
        this.total = f3;
        this.experiences = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningFulfilledOrderItem copy$default(PlanningFulfilledOrderItem planningFulfilledOrderItem, String str, LocalDate localDate, PlanningOrderProduct planningOrderProduct, List list, Float f, Float f2, Float f3, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningFulfilledOrderItem.id;
        }
        if ((i & 2) != 0) {
            localDate = planningFulfilledOrderItem.date;
        }
        if ((i & 4) != 0) {
            planningOrderProduct = planningFulfilledOrderItem.planningProduct;
        }
        if ((i & 8) != 0) {
            list = planningFulfilledOrderItem.guestIds;
        }
        if ((i & 16) != 0) {
            f = planningFulfilledOrderItem.pricePer;
        }
        if ((i & 32) != 0) {
            f2 = planningFulfilledOrderItem.subtotal;
        }
        if ((i & 64) != 0) {
            f3 = planningFulfilledOrderItem.total;
        }
        if ((i & 128) != 0) {
            list2 = planningFulfilledOrderItem.experiences;
        }
        Float f4 = f3;
        List list3 = list2;
        Float f5 = f;
        Float f6 = f2;
        return planningFulfilledOrderItem.copy(str, localDate, planningOrderProduct, list, f5, f6, f4, list3);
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
    public final PlanningOrderProduct getPlanningProduct() {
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
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getTotal() {
        return this.total;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperience> component8() {
        return this.experiences;
    }

    @NotNull
    public final PlanningFulfilledOrderItem copy(@Nullable String id, @Nullable LocalDate date, @Nullable PlanningOrderProduct planningProduct, @Nullable List<String> guestIds, @Nullable Float pricePer, @Nullable Float subtotal, @Nullable Float total, @Nullable List<PlanningFulfilledProductExperience> experiences) {
        return new PlanningFulfilledOrderItem(id, date, planningProduct, guestIds, pricePer, subtotal, total, experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledOrderItem)) {
            return false;
        }
        PlanningFulfilledOrderItem planningFulfilledOrderItem = (PlanningFulfilledOrderItem) other;
        return Intrinsics.areEqual(this.id, planningFulfilledOrderItem.id) && Intrinsics.areEqual(this.date, planningFulfilledOrderItem.date) && Intrinsics.areEqual(this.planningProduct, planningFulfilledOrderItem.planningProduct) && Intrinsics.areEqual(this.guestIds, planningFulfilledOrderItem.guestIds) && Intrinsics.areEqual(this.pricePer, planningFulfilledOrderItem.pricePer) && Intrinsics.areEqual(this.subtotal, planningFulfilledOrderItem.subtotal) && Intrinsics.areEqual(this.total, planningFulfilledOrderItem.total) && Intrinsics.areEqual(this.experiences, planningFulfilledOrderItem.experiences);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperience> getExperiences() {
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
    public final PlanningOrderProduct getPlanningProduct() {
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

    @Nullable
    public final Float getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        PlanningOrderProduct planningOrderProduct = this.planningProduct;
        int iHashCode3 = (iHashCode2 + (planningOrderProduct == null ? 0 : planningOrderProduct.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.subtotal;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.total;
        int iHashCode7 = (iHashCode6 + (f3 == null ? 0 : f3.hashCode())) * 31;
        List<PlanningFulfilledProductExperience> list2 = this.experiences;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledOrderItem(id=" + this.id + ", date=" + this.date + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", subtotal=" + this.subtotal + ", total=" + this.total + ", experiences=" + this.experiences + ")";
    }
}
