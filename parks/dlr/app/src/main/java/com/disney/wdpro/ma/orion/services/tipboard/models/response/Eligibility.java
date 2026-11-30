package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u0086\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0002\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R%\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Eligibility;", "", "isGeniePlusAvailableForPurchase", "", "guestsWithGeniePlus", "", "", "combinedGeniePlusParkIds", "guestsToGeniePlusParkIds", "", "hasGeniePlusForDifferentPark", "geniePlusPricingInfo", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "flexEligibilityWindows", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityWindow;", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;Ljava/util/List;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGuestsWithGeniePlus", "()Ljava/util/List;", "getCombinedGeniePlusParkIds", "getGuestsToGeniePlusParkIds", "()Ljava/util/Map;", "getHasGeniePlusForDifferentPark", "getGeniePlusPricingInfo", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "getFlexEligibilityWindows", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Eligibility;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Eligibility {

    @Nullable
    private final List<String> combinedGeniePlusParkIds;

    @Nullable
    private final List<FlexEligibilityWindow> flexEligibilityWindows;

    @Nullable
    private final PricingInfo geniePlusPricingInfo;

    @Nullable
    private final Map<String, List<String>> guestsToGeniePlusParkIds;

    @Nullable
    private final List<String> guestsWithGeniePlus;

    @Nullable
    private final Boolean hasGeniePlusForDifferentPark;

    @Nullable
    private final Boolean isGeniePlusAvailableForPurchase;

    /* JADX WARN: Multi-variable type inference failed */
    public Eligibility(@Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Map<String, ? extends List<String>> map, @Nullable Boolean bool2, @Nullable PricingInfo pricingInfo, @Nullable List<FlexEligibilityWindow> list3) {
        this.isGeniePlusAvailableForPurchase = bool;
        this.guestsWithGeniePlus = list;
        this.combinedGeniePlusParkIds = list2;
        this.guestsToGeniePlusParkIds = map;
        this.hasGeniePlusForDifferentPark = bool2;
        this.geniePlusPricingInfo = pricingInfo;
        this.flexEligibilityWindows = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Eligibility copy$default(Eligibility eligibility, Boolean bool, List list, List list2, Map map, Boolean bool2, PricingInfo pricingInfo, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = eligibility.isGeniePlusAvailableForPurchase;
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
            bool2 = eligibility.hasGeniePlusForDifferentPark;
        }
        if ((i & 32) != 0) {
            pricingInfo = eligibility.geniePlusPricingInfo;
        }
        if ((i & 64) != 0) {
            list3 = eligibility.flexEligibilityWindows;
        }
        PricingInfo pricingInfo2 = pricingInfo;
        List list4 = list3;
        Boolean bool3 = bool2;
        List list5 = list2;
        return eligibility.copy(bool, list, list5, map, bool3, pricingInfo2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestsWithGeniePlus;
    }

    @Nullable
    public final List<String> component3() {
        return this.combinedGeniePlusParkIds;
    }

    @Nullable
    public final Map<String, List<String>> component4() {
        return this.guestsToGeniePlusParkIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHasGeniePlusForDifferentPark() {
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
    public final Eligibility copy(@Nullable Boolean isGeniePlusAvailableForPurchase, @Nullable List<String> guestsWithGeniePlus, @Nullable List<String> combinedGeniePlusParkIds, @Nullable Map<String, ? extends List<String>> guestsToGeniePlusParkIds, @Nullable Boolean hasGeniePlusForDifferentPark, @Nullable PricingInfo geniePlusPricingInfo, @Nullable List<FlexEligibilityWindow> flexEligibilityWindows) {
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
        return Intrinsics.areEqual(this.isGeniePlusAvailableForPurchase, eligibility.isGeniePlusAvailableForPurchase) && Intrinsics.areEqual(this.guestsWithGeniePlus, eligibility.guestsWithGeniePlus) && Intrinsics.areEqual(this.combinedGeniePlusParkIds, eligibility.combinedGeniePlusParkIds) && Intrinsics.areEqual(this.guestsToGeniePlusParkIds, eligibility.guestsToGeniePlusParkIds) && Intrinsics.areEqual(this.hasGeniePlusForDifferentPark, eligibility.hasGeniePlusForDifferentPark) && Intrinsics.areEqual(this.geniePlusPricingInfo, eligibility.geniePlusPricingInfo) && Intrinsics.areEqual(this.flexEligibilityWindows, eligibility.flexEligibilityWindows);
    }

    @Nullable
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

    @Nullable
    public final Map<String, List<String>> getGuestsToGeniePlusParkIds() {
        return this.guestsToGeniePlusParkIds;
    }

    @Nullable
    public final List<String> getGuestsWithGeniePlus() {
        return this.guestsWithGeniePlus;
    }

    @Nullable
    public final Boolean getHasGeniePlusForDifferentPark() {
        return this.hasGeniePlusForDifferentPark;
    }

    public int hashCode() {
        Boolean bool = this.isGeniePlusAvailableForPurchase;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.guestsWithGeniePlus;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.combinedGeniePlusParkIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, List<String>> map = this.guestsToGeniePlusParkIds;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool2 = this.hasGeniePlusForDifferentPark;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        PricingInfo pricingInfo = this.geniePlusPricingInfo;
        int iHashCode6 = (iHashCode5 + (pricingInfo == null ? 0 : pricingInfo.hashCode())) * 31;
        List<FlexEligibilityWindow> list3 = this.flexEligibilityWindows;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @NotNull
    public String toString() {
        return "Eligibility(isGeniePlusAvailableForPurchase=" + this.isGeniePlusAvailableForPurchase + ", guestsWithGeniePlus=" + this.guestsWithGeniePlus + ", combinedGeniePlusParkIds=" + this.combinedGeniePlusParkIds + ", guestsToGeniePlusParkIds=" + this.guestsToGeniePlusParkIds + ", hasGeniePlusForDifferentPark=" + this.hasGeniePlusForDifferentPark + ", geniePlusPricingInfo=" + this.geniePlusPricingInfo + ", flexEligibilityWindows=" + this.flexEligibilityWindows + ")";
    }
}
