package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningUltimateProductResponse;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "parkIds", "", "<init>", "(FLjava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "getPrice", "()F", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Z", "getAvailable", "getParkIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningUltimateProductResponse {
    private final boolean available;

    @NotNull
    private final List<String> parkIds;
    private final float price;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;
    private final boolean requiresPayment;

    public PlanningUltimateProductResponse(float f, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(list, "parkIds");
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = z;
        this.available = z2;
        this.parkIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningUltimateProductResponse copy$default(PlanningUltimateProductResponse planningUltimateProductResponse, float f, String str, String str2, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            f = planningUltimateProductResponse.price;
        }
        if ((i & 2) != 0) {
            str = planningUltimateProductResponse.productId;
        }
        if ((i & 4) != 0) {
            str2 = planningUltimateProductResponse.productContentId;
        }
        if ((i & 8) != 0) {
            z = planningUltimateProductResponse.requiresPayment;
        }
        if ((i & 16) != 0) {
            z2 = planningUltimateProductResponse.available;
        }
        if ((i & 32) != 0) {
            list = planningUltimateProductResponse.parkIds;
        }
        boolean z3 = z2;
        List list2 = list;
        return planningUltimateProductResponse.copy(f, str, str2, z, z3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final List<String> component6() {
        return this.parkIds;
    }

    @NotNull
    public final PlanningUltimateProductResponse copy(float price, @NotNull String productId, @NotNull String productContentId, boolean requiresPayment, boolean available, @NotNull List<String> parkIds) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        return new PlanningUltimateProductResponse(price, productId, productContentId, requiresPayment, available, parkIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningUltimateProductResponse)) {
            return false;
        }
        PlanningUltimateProductResponse planningUltimateProductResponse = (PlanningUltimateProductResponse) other;
        return Float.compare(this.price, planningUltimateProductResponse.price) == 0 && Intrinsics.areEqual(this.productId, planningUltimateProductResponse.productId) && Intrinsics.areEqual(this.productContentId, planningUltimateProductResponse.productContentId) && this.requiresPayment == planningUltimateProductResponse.requiresPayment && this.available == planningUltimateProductResponse.available && Intrinsics.areEqual(this.parkIds, planningUltimateProductResponse.parkIds);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.price) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + Boolean.hashCode(this.requiresPayment)) * 31) + Boolean.hashCode(this.available)) * 31) + this.parkIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningUltimateProductResponse(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", parkIds=" + this.parkIds + ")";
    }
}
