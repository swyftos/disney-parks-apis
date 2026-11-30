package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/PricingInfo;", "", "pricePer", "", "displayPricePer", "", "<init>", "(FLjava/lang/String;)V", "getPricePer", "()F", "getDisplayPricePer", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingInfo {

    @NotNull
    private final String displayPricePer;
    private final float pricePer;

    public PricingInfo(float f, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "displayPricePer");
        this.pricePer = f;
        this.displayPricePer = str;
    }

    public static /* synthetic */ PricingInfo copy$default(PricingInfo pricingInfo, float f, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = pricingInfo.pricePer;
        }
        if ((i & 2) != 0) {
            str = pricingInfo.displayPricePer;
        }
        return pricingInfo.copy(f, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final PricingInfo copy(float pricePer, @NotNull String displayPricePer) {
        Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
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
        return Float.compare(this.pricePer, pricingInfo.pricePer) == 0 && Intrinsics.areEqual(this.displayPricePer, pricingInfo.displayPricePer);
    }

    @NotNull
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    public int hashCode() {
        return (Float.hashCode(this.pricePer) * 31) + this.displayPricePer.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricingInfo(pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ")";
    }
}
