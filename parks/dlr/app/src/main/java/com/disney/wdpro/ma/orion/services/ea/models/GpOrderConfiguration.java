package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/GpOrderConfiguration;", "", "checkoutId", "", "pricingSummary", "Lcom/disney/wdpro/ma/orion/services/ea/models/PricingSummary;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PricingSummary;)V", "getCheckoutId", "()Ljava/lang/String;", "getPricingSummary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PricingSummary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GpOrderConfiguration {

    @NotNull
    private final String checkoutId;

    @NotNull
    private final PricingSummary pricingSummary;

    public GpOrderConfiguration(@NotNull String str, @NotNull PricingSummary pricingSummary) {
        Intrinsics.checkNotNullParameter(str, "checkoutId");
        Intrinsics.checkNotNullParameter(pricingSummary, "pricingSummary");
        this.checkoutId = str;
        this.pricingSummary = pricingSummary;
    }

    public static /* synthetic */ GpOrderConfiguration copy$default(GpOrderConfiguration gpOrderConfiguration, String str, PricingSummary pricingSummary, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gpOrderConfiguration.checkoutId;
        }
        if ((i & 2) != 0) {
            pricingSummary = gpOrderConfiguration.pricingSummary;
        }
        return gpOrderConfiguration.copy(str, pricingSummary);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCheckoutId() {
        return this.checkoutId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    @NotNull
    public final GpOrderConfiguration copy(@NotNull String checkoutId, @NotNull PricingSummary pricingSummary) {
        Intrinsics.checkNotNullParameter(checkoutId, "checkoutId");
        Intrinsics.checkNotNullParameter(pricingSummary, "pricingSummary");
        return new GpOrderConfiguration(checkoutId, pricingSummary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GpOrderConfiguration)) {
            return false;
        }
        GpOrderConfiguration gpOrderConfiguration = (GpOrderConfiguration) other;
        return Intrinsics.areEqual(this.checkoutId, gpOrderConfiguration.checkoutId) && Intrinsics.areEqual(this.pricingSummary, gpOrderConfiguration.pricingSummary);
    }

    @NotNull
    public final String getCheckoutId() {
        return this.checkoutId;
    }

    @NotNull
    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    public int hashCode() {
        return (this.checkoutId.hashCode() * 31) + this.pricingSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "GpOrderConfiguration(checkoutId=" + this.checkoutId + ", pricingSummary=" + this.pricingSummary + ")";
    }
}
