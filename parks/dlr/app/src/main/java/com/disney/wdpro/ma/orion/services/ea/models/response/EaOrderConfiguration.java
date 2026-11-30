package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/EaOrderConfiguration;", "", "basketId", "", "pricingSummary", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingSummary;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingSummary;)V", "getBasketId", "()Ljava/lang/String;", "getPricingSummary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PricingSummary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EaOrderConfiguration {

    @Nullable
    private final String basketId;

    @Nullable
    private final PricingSummary pricingSummary;

    public EaOrderConfiguration(@Nullable String str, @Nullable PricingSummary pricingSummary) {
        this.basketId = str;
        this.pricingSummary = pricingSummary;
    }

    public static /* synthetic */ EaOrderConfiguration copy$default(EaOrderConfiguration eaOrderConfiguration, String str, PricingSummary pricingSummary, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eaOrderConfiguration.basketId;
        }
        if ((i & 2) != 0) {
            pricingSummary = eaOrderConfiguration.pricingSummary;
        }
        return eaOrderConfiguration.copy(str, pricingSummary);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBasketId() {
        return this.basketId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    @NotNull
    public final EaOrderConfiguration copy(@Nullable String basketId, @Nullable PricingSummary pricingSummary) {
        return new EaOrderConfiguration(basketId, pricingSummary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EaOrderConfiguration)) {
            return false;
        }
        EaOrderConfiguration eaOrderConfiguration = (EaOrderConfiguration) other;
        return Intrinsics.areEqual(this.basketId, eaOrderConfiguration.basketId) && Intrinsics.areEqual(this.pricingSummary, eaOrderConfiguration.pricingSummary);
    }

    @Nullable
    public final String getBasketId() {
        return this.basketId;
    }

    @Nullable
    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    public int hashCode() {
        String str = this.basketId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PricingSummary pricingSummary = this.pricingSummary;
        return iHashCode + (pricingSummary != null ? pricingSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EaOrderConfiguration(basketId=" + this.basketId + ", pricingSummary=" + this.pricingSummary + ")";
    }
}
