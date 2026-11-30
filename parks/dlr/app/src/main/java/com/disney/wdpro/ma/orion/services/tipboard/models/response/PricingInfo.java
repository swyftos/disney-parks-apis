package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "", "pricePer", "", "displayPricePer", "", "<init>", "(Ljava/lang/Float;Ljava/lang/String;)V", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingInfo {

    @Nullable
    private final String displayPricePer;

    @Nullable
    private final Float pricePer;

    public PricingInfo(@Nullable Float f, @Nullable String str) {
        this.pricePer = f;
        this.displayPricePer = str;
    }

    public static /* synthetic */ PricingInfo copy$default(PricingInfo pricingInfo, Float f, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = pricingInfo.pricePer;
        }
        if ((i & 2) != 0) {
            str = pricingInfo.displayPricePer;
        }
        return pricingInfo.copy(f, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final PricingInfo copy(@Nullable Float pricePer, @Nullable String displayPricePer) {
        return new PricingInfo(pricePer, displayPricePer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingInfo)) {
            return false;
        }
        PricingInfo pricingInfo = (PricingInfo) other;
        return Intrinsics.areEqual(this.pricePer, pricingInfo.pricePer) && Intrinsics.areEqual(this.displayPricePer, pricingInfo.displayPricePer);
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    public int hashCode() {
        Float f = this.pricePer;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.displayPricePer;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PricingInfo(pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ")";
    }
}
