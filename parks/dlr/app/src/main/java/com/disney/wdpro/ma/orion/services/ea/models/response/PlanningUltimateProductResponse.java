package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\\\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateProductResponse;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "parkIds", "", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvailable", "getParkIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningUltimateProductResponse;", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningUltimateProductResponse {

    @Nullable
    private final Boolean available;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final Float price;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    @Nullable
    private final Boolean requiresPayment;

    public PlanningUltimateProductResponse(@Nullable Float f, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<String> list) {
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = bool;
        this.available = bool2;
        this.parkIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningUltimateProductResponse copy$default(PlanningUltimateProductResponse planningUltimateProductResponse, Float f, String str, String str2, Boolean bool, Boolean bool2, List list, int i, Object obj) {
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
            bool = planningUltimateProductResponse.requiresPayment;
        }
        if ((i & 16) != 0) {
            bool2 = planningUltimateProductResponse.available;
        }
        if ((i & 32) != 0) {
            list = planningUltimateProductResponse.parkIds;
        }
        Boolean bool3 = bool2;
        List list2 = list;
        return planningUltimateProductResponse.copy(f, str, str2, bool, bool3, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final List<String> component6() {
        return this.parkIds;
    }

    @NotNull
    public final PlanningUltimateProductResponse copy(@Nullable Float price, @Nullable String productId, @Nullable String productContentId, @Nullable Boolean requiresPayment, @Nullable Boolean available, @Nullable List<String> parkIds) {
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
        return Intrinsics.areEqual(this.price, planningUltimateProductResponse.price) && Intrinsics.areEqual(this.productId, planningUltimateProductResponse.productId) && Intrinsics.areEqual(this.productContentId, planningUltimateProductResponse.productContentId) && Intrinsics.areEqual(this.requiresPayment, planningUltimateProductResponse.requiresPayment) && Intrinsics.areEqual(this.available, planningUltimateProductResponse.available) && Intrinsics.areEqual(this.parkIds, planningUltimateProductResponse.parkIds);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final Boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    public int hashCode() {
        Float f = this.price;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productContentId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.requiresPayment;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.available;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list = this.parkIds;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningUltimateProductResponse(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", parkIds=" + this.parkIds + ")";
    }
}
