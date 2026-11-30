package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u001b\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003Jy\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/Eligibility;", "", "isGeniePlusAvailableForPurchase", "", "guestsWithGeniePlus", "", "", "combinedGeniePlusParkIds", "guestsToGeniePlusParkIds", "", "hasGeniePlusForDifferentPark", "geniePlusPricingInfo", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/PricingInfo;", "flexEligibilityWindows", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/FlexEligibilityWindow;", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/util/Map;ZLcom/disney/wdpro/ma/orion/services/tipboard/models/PricingInfo;Ljava/util/List;)V", "()Z", "getGuestsWithGeniePlus", "()Ljava/util/List;", "getCombinedGeniePlusParkIds", "getGuestsToGeniePlusParkIds", "()Ljava/util/Map;", "getHasGeniePlusForDifferentPark", "getGeniePlusPricingInfo", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/PricingInfo;", "getFlexEligibilityWindows", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Eligibility {

    @NotNull
    private final List<String> combinedGeniePlusParkIds;

    @Nullable
    private final List<FlexEligibilityWindow> flexEligibilityWindows;

    @Nullable
    private final PricingInfo geniePlusPricingInfo;

    @NotNull
    private final Map<String, List<String>> guestsToGeniePlusParkIds;

    @Nullable
    private final List<String> guestsWithGeniePlus;
    private final boolean hasGeniePlusForDifferentPark;
    private final boolean isGeniePlusAvailableForPurchase;

    /* JADX WARN: Multi-variable type inference failed */
    public Eligibility(boolean z, @Nullable List<String> list, @NotNull List<String> list2, @NotNull Map<String, ? extends List<String>> map, boolean z2, @Nullable PricingInfo pricingInfo, @Nullable List<FlexEligibilityWindow> list3) {
        Intrinsics.checkNotNullParameter(list2, "combinedGeniePlusParkIds");
        Intrinsics.checkNotNullParameter(map, "guestsToGeniePlusParkIds");
        this.isGeniePlusAvailableForPurchase = z;
        this.guestsWithGeniePlus = list;
        this.combinedGeniePlusParkIds = list2;
        this.guestsToGeniePlusParkIds = map;
        this.hasGeniePlusForDifferentPark = z2;
        this.geniePlusPricingInfo = pricingInfo;
        this.flexEligibilityWindows = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Eligibility copy$default(Eligibility eligibility, boolean z, List list, List list2, Map map, boolean z2, PricingInfo pricingInfo, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = eligibility.isGeniePlusAvailableForPurchase;
        }
        if ((i & 2) != 0) {
            list = eligibility.guestsWithGeniePlus;
        }
        if ((i & 4) != 0) {
            list2 = eligibility.combinedGeniePlusParkIds;
        }
        if ((i & 8) != 0) {
            map = eligibility.guestsToGeniePlusParkIds;
        }
        if ((i & 16) != 0) {
            z2 = eligibility.hasGeniePlusForDifferentPark;
        }
        if ((i & 32) != 0) {
            pricingInfo = eligibility.geniePlusPricingInfo;
        }
        if ((i & 64) != 0) {
            list3 = eligibility.flexEligibilityWindows;
        }
        PricingInfo pricingInfo2 = pricingInfo;
        List list4 = list3;
        boolean z3 = z2;
        List list5 = list2;
        return eligibility.copy(z, list, list5, map, z3, pricingInfo2, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestsWithGeniePlus;
    }

    @NotNull
    public final List<String> component3() {
        return this.combinedGeniePlusParkIds;
    }

    @NotNull
    public final Map<String, List<String>> component4() {
        return this.guestsToGeniePlusParkIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasGeniePlusForDifferentPark() {
        return this.hasGeniePlusForDifferentPark;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PricingInfo getGeniePlusPricingInfo() {
        return this.geniePlusPricingInfo;
    }

    @Nullable
    public final List<FlexEligibilityWindow> component7() {
        return this.flexEligibilityWindows;
    }

    @NotNull
    public final Eligibility copy(boolean isGeniePlusAvailableForPurchase, @Nullable List<String> guestsWithGeniePlus, @NotNull List<String> combinedGeniePlusParkIds, @NotNull Map<String, ? extends List<String>> guestsToGeniePlusParkIds, boolean hasGeniePlusForDifferentPark, @Nullable PricingInfo geniePlusPricingInfo, @Nullable List<FlexEligibilityWindow> flexEligibilityWindows) {
        Intrinsics.checkNotNullParameter(combinedGeniePlusParkIds, "combinedGeniePlusParkIds");
        Intrinsics.checkNotNullParameter(guestsToGeniePlusParkIds, "guestsToGeniePlusParkIds");
        return new Eligibility(isGeniePlusAvailableForPurchase, guestsWithGeniePlus, combinedGeniePlusParkIds, guestsToGeniePlusParkIds, hasGeniePlusForDifferentPark, geniePlusPricingInfo, flexEligibilityWindows);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Eligibility)) {
            return false;
        }
        Eligibility eligibility = (Eligibility) other;
        return this.isGeniePlusAvailableForPurchase == eligibility.isGeniePlusAvailableForPurchase && Intrinsics.areEqual(this.guestsWithGeniePlus, eligibility.guestsWithGeniePlus) && Intrinsics.areEqual(this.combinedGeniePlusParkIds, eligibility.combinedGeniePlusParkIds) && Intrinsics.areEqual(this.guestsToGeniePlusParkIds, eligibility.guestsToGeniePlusParkIds) && this.hasGeniePlusForDifferentPark == eligibility.hasGeniePlusForDifferentPark && Intrinsics.areEqual(this.geniePlusPricingInfo, eligibility.geniePlusPricingInfo) && Intrinsics.areEqual(this.flexEligibilityWindows, eligibility.flexEligibilityWindows);
    }

    @NotNull
    public final List<String> getCombinedGeniePlusParkIds() {
        return this.combinedGeniePlusParkIds;
    }

    @Nullable
    public final List<FlexEligibilityWindow> getFlexEligibilityWindows() {
        return this.flexEligibilityWindows;
    }

    @Nullable
    public final PricingInfo getGeniePlusPricingInfo() {
        return this.geniePlusPricingInfo;
    }

    @NotNull
    public final Map<String, List<String>> getGuestsToGeniePlusParkIds() {
        return this.guestsToGeniePlusParkIds;
    }

    @Nullable
    public final List<String> getGuestsWithGeniePlus() {
        return this.guestsWithGeniePlus;
    }

    public final boolean getHasGeniePlusForDifferentPark() {
        return this.hasGeniePlusForDifferentPark;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isGeniePlusAvailableForPurchase) * 31;
        List<String> list = this.guestsWithGeniePlus;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.combinedGeniePlusParkIds.hashCode()) * 31) + this.guestsToGeniePlusParkIds.hashCode()) * 31) + Boolean.hashCode(this.hasGeniePlusForDifferentPark)) * 31;
        PricingInfo pricingInfo = this.geniePlusPricingInfo;
        int iHashCode3 = (iHashCode2 + (pricingInfo == null ? 0 : pricingInfo.hashCode())) * 31;
        List<FlexEligibilityWindow> list2 = this.flexEligibilityWindows;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @NotNull
    public String toString() {
        return "Eligibility(isGeniePlusAvailableForPurchase=" + this.isGeniePlusAvailableForPurchase + ", guestsWithGeniePlus=" + this.guestsWithGeniePlus + ", combinedGeniePlusParkIds=" + this.combinedGeniePlusParkIds + ", guestsToGeniePlusParkIds=" + this.guestsToGeniePlusParkIds + ", hasGeniePlusForDifferentPark=" + this.hasGeniePlusForDifferentPark + ", geniePlusPricingInfo=" + this.geniePlusPricingInfo + ", flexEligibilityWindows=" + this.flexEligibilityWindows + ")";
    }
}
