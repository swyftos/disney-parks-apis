package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subtotal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "diningPlanTotal", "reviewOrderSummaryCTA", "addMoreItemsCTA", "modifyOrderCTA", "doubleEntitlementDisclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubtotal", "()Ljava/lang/String;", "getDiningPlanTotal", "getReviewOrderSummaryCTA", "getAddMoreItemsCTA", "getModifyOrderCTA", "getDoubleEntitlementDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanCartFooterCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String addMoreItemsCTA;

    @NotNull
    private final String diningPlanTotal;

    @NotNull
    private final String doubleEntitlementDisclaimer;

    @NotNull
    private final String modifyOrderCTA;

    @NotNull
    private final String reviewOrderSummaryCTA;

    @NotNull
    private final String subtotal;

    public DinePlanCartFooterCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "subtotal");
        Intrinsics.checkNotNullParameter(str2, "diningPlanTotal");
        Intrinsics.checkNotNullParameter(str3, "reviewOrderSummaryCTA");
        Intrinsics.checkNotNullParameter(str4, "addMoreItemsCTA");
        Intrinsics.checkNotNullParameter(str5, "modifyOrderCTA");
        Intrinsics.checkNotNullParameter(str6, "doubleEntitlementDisclaimer");
        this.subtotal = str;
        this.diningPlanTotal = str2;
        this.reviewOrderSummaryCTA = str3;
        this.addMoreItemsCTA = str4;
        this.modifyOrderCTA = str5;
        this.doubleEntitlementDisclaimer = str6;
    }

    public static /* synthetic */ DinePlanCartFooterCopyModel copy$default(DinePlanCartFooterCopyModel dinePlanCartFooterCopyModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dinePlanCartFooterCopyModel.subtotal;
        }
        if ((i & 2) != 0) {
            str2 = dinePlanCartFooterCopyModel.diningPlanTotal;
        }
        if ((i & 4) != 0) {
            str3 = dinePlanCartFooterCopyModel.reviewOrderSummaryCTA;
        }
        if ((i & 8) != 0) {
            str4 = dinePlanCartFooterCopyModel.addMoreItemsCTA;
        }
        if ((i & 16) != 0) {
            str5 = dinePlanCartFooterCopyModel.modifyOrderCTA;
        }
        if ((i & 32) != 0) {
            str6 = dinePlanCartFooterCopyModel.doubleEntitlementDisclaimer;
        }
        String str7 = str5;
        String str8 = str6;
        return dinePlanCartFooterCopyModel.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiningPlanTotal() {
        return this.diningPlanTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReviewOrderSummaryCTA() {
        return this.reviewOrderSummaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddMoreItemsCTA() {
        return this.addMoreItemsCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModifyOrderCTA() {
        return this.modifyOrderCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDoubleEntitlementDisclaimer() {
        return this.doubleEntitlementDisclaimer;
    }

    @NotNull
    public final DinePlanCartFooterCopyModel copy(@NotNull String subtotal, @NotNull String diningPlanTotal, @NotNull String reviewOrderSummaryCTA, @NotNull String addMoreItemsCTA, @NotNull String modifyOrderCTA, @NotNull String doubleEntitlementDisclaimer) {
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(diningPlanTotal, "diningPlanTotal");
        Intrinsics.checkNotNullParameter(reviewOrderSummaryCTA, "reviewOrderSummaryCTA");
        Intrinsics.checkNotNullParameter(addMoreItemsCTA, "addMoreItemsCTA");
        Intrinsics.checkNotNullParameter(modifyOrderCTA, "modifyOrderCTA");
        Intrinsics.checkNotNullParameter(doubleEntitlementDisclaimer, "doubleEntitlementDisclaimer");
        return new DinePlanCartFooterCopyModel(subtotal, diningPlanTotal, reviewOrderSummaryCTA, addMoreItemsCTA, modifyOrderCTA, doubleEntitlementDisclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanCartFooterCopyModel)) {
            return false;
        }
        DinePlanCartFooterCopyModel dinePlanCartFooterCopyModel = (DinePlanCartFooterCopyModel) other;
        return Intrinsics.areEqual(this.subtotal, dinePlanCartFooterCopyModel.subtotal) && Intrinsics.areEqual(this.diningPlanTotal, dinePlanCartFooterCopyModel.diningPlanTotal) && Intrinsics.areEqual(this.reviewOrderSummaryCTA, dinePlanCartFooterCopyModel.reviewOrderSummaryCTA) && Intrinsics.areEqual(this.addMoreItemsCTA, dinePlanCartFooterCopyModel.addMoreItemsCTA) && Intrinsics.areEqual(this.modifyOrderCTA, dinePlanCartFooterCopyModel.modifyOrderCTA) && Intrinsics.areEqual(this.doubleEntitlementDisclaimer, dinePlanCartFooterCopyModel.doubleEntitlementDisclaimer);
    }

    @NotNull
    public final String getAddMoreItemsCTA() {
        return this.addMoreItemsCTA;
    }

    @NotNull
    public final String getDiningPlanTotal() {
        return this.diningPlanTotal;
    }

    @NotNull
    public final String getDoubleEntitlementDisclaimer() {
        return this.doubleEntitlementDisclaimer;
    }

    @NotNull
    public final String getModifyOrderCTA() {
        return this.modifyOrderCTA;
    }

    @NotNull
    public final String getReviewOrderSummaryCTA() {
        return this.reviewOrderSummaryCTA;
    }

    @NotNull
    public final String getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        return (((((((((this.subtotal.hashCode() * 31) + this.diningPlanTotal.hashCode()) * 31) + this.reviewOrderSummaryCTA.hashCode()) * 31) + this.addMoreItemsCTA.hashCode()) * 31) + this.modifyOrderCTA.hashCode()) * 31) + this.doubleEntitlementDisclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanCartFooterCopyModel(subtotal=" + this.subtotal + ", diningPlanTotal=" + this.diningPlanTotal + ", reviewOrderSummaryCTA=" + this.reviewOrderSummaryCTA + ", addMoreItemsCTA=" + this.addMoreItemsCTA + ", modifyOrderCTA=" + this.modifyOrderCTA + ", doubleEntitlementDisclaimer=" + this.doubleEntitlementDisclaimer + ")";
    }
}
