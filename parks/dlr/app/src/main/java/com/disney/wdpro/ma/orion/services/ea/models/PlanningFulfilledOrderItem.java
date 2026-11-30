package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningFulfilledOrderItem;", "", "id", "", "date", "Ljava/time/LocalDate;", "planningProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;", "guestIds", "", "pricePer", "", "subtotal", "experiences", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningFulfilledProductExperience;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;Ljava/util/List;FFLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()F", "getSubtotal", "getExperiences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledOrderItem {

    @NotNull
    private final LocalDate date;

    @Nullable
    private final List<PlanningFulfilledProductExperience> experiences;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String id;

    @NotNull
    private final PlanningOrderProduct planningProduct;
    private final float pricePer;
    private final float subtotal;

    public PlanningFulfilledOrderItem(@NotNull String str, @NotNull LocalDate localDate, @NotNull PlanningOrderProduct planningOrderProduct, @NotNull List<String> list, float f, float f2, @Nullable List<PlanningFulfilledProductExperience> list2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(planningOrderProduct, "planningProduct");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        this.id = str;
        this.date = localDate;
        this.planningProduct = planningOrderProduct;
        this.guestIds = list;
        this.pricePer = f;
        this.subtotal = f2;
        this.experiences = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningFulfilledOrderItem copy$default(PlanningFulfilledOrderItem planningFulfilledOrderItem, String str, LocalDate localDate, PlanningOrderProduct planningOrderProduct, List list, float f, float f2, List list2, int i, Object obj) {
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
            list2 = planningFulfilledOrderItem.experiences;
        }
        float f3 = f2;
        List list3 = list2;
        float f4 = f;
        PlanningOrderProduct planningOrderProduct2 = planningOrderProduct;
        return planningFulfilledOrderItem.copy(str, localDate, planningOrderProduct2, list, f4, f3, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    @NotNull
    public final List<String> component4() {
        return this.guestIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperience> component7() {
        return this.experiences;
    }

    @NotNull
    public final PlanningFulfilledOrderItem copy(@NotNull String id, @NotNull LocalDate date, @NotNull PlanningOrderProduct planningProduct, @NotNull List<String> guestIds, float pricePer, float subtotal, @Nullable List<PlanningFulfilledProductExperience> experiences) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(planningProduct, "planningProduct");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        return new PlanningFulfilledOrderItem(id, date, planningProduct, guestIds, pricePer, subtotal, experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledOrderItem)) {
            return false;
        }
        PlanningFulfilledOrderItem planningFulfilledOrderItem = (PlanningFulfilledOrderItem) other;
        return Intrinsics.areEqual(this.id, planningFulfilledOrderItem.id) && Intrinsics.areEqual(this.date, planningFulfilledOrderItem.date) && Intrinsics.areEqual(this.planningProduct, planningFulfilledOrderItem.planningProduct) && Intrinsics.areEqual(this.guestIds, planningFulfilledOrderItem.guestIds) && Float.compare(this.pricePer, planningFulfilledOrderItem.pricePer) == 0 && Float.compare(this.subtotal, planningFulfilledOrderItem.subtotal) == 0 && Intrinsics.areEqual(this.experiences, planningFulfilledOrderItem.experiences);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningFulfilledProductExperience> getExperiences() {
        return this.experiences;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.planningProduct.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + Float.hashCode(this.subtotal)) * 31;
        List<PlanningFulfilledProductExperience> list = this.experiences;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledOrderItem(id=" + this.id + ", date=" + this.date + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", subtotal=" + this.subtotal + ", experiences=" + this.experiences + ")";
    }
}
