package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u001d\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u000bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0003J\u0092\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0002\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "", "isGeniePlusAvailableForPurchase", "", "purchaseAvailabilityStartDateTime", "Ljava/time/LocalDateTime;", "guestsWithGeniePlus", "", "", "combinedGeniePlusParkIds", "guestsToGeniePlusParkIds", "", "hasGeniePlusForDifferentPark", "geniePlusPricingInfo", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "flexEligibilityWindows", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityWindow;", "<init>", "(Ljava/lang/Boolean;Ljava/time/LocalDateTime;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;Ljava/util/List;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPurchaseAvailabilityStartDateTime", "()Ljava/time/LocalDateTime;", "getGuestsWithGeniePlus", "()Ljava/util/List;", "getCombinedGeniePlusParkIds", "getGuestsToGeniePlusParkIds", "()Ljava/util/Map;", "getHasGeniePlusForDifferentPark", "getGeniePlusPricingInfo", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;", "getFlexEligibilityWindows", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Boolean;Ljava/time/LocalDateTime;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PricingInfo;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusEligibility {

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

    @Nullable
    private final LocalDateTime purchaseAvailabilityStartDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public GeniePlusEligibility(@Nullable Boolean bool, @Nullable LocalDateTime localDateTime, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Map<String, ? extends List<String>> map, @Nullable Boolean bool2, @Nullable PricingInfo pricingInfo, @Nullable List<FlexEligibilityWindow> list3) {
        this.isGeniePlusAvailableForPurchase = bool;
        this.purchaseAvailabilityStartDateTime = localDateTime;
        this.guestsWithGeniePlus = list;
        this.combinedGeniePlusParkIds = list2;
        this.guestsToGeniePlusParkIds = map;
        this.hasGeniePlusForDifferentPark = bool2;
        this.geniePlusPricingInfo = pricingInfo;
        this.flexEligibilityWindows = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusEligibility copy$default(GeniePlusEligibility geniePlusEligibility, Boolean bool, LocalDateTime localDateTime, List list, List list2, Map map, Boolean bool2, PricingInfo pricingInfo, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = geniePlusEligibility.isGeniePlusAvailableForPurchase;
        }
        if ((i & 2) != 0) {
            localDateTime = geniePlusEligibility.purchaseAvailabilityStartDateTime;
        }
        if ((i & 4) != 0) {
            list = geniePlusEligibility.guestsWithGeniePlus;
        }
        if ((i & 8) != 0) {
            list2 = geniePlusEligibility.combinedGeniePlusParkIds;
        }
        if ((i & 16) != 0) {
            map = geniePlusEligibility.guestsToGeniePlusParkIds;
        }
        if ((i & 32) != 0) {
            bool2 = geniePlusEligibility.hasGeniePlusForDifferentPark;
        }
        if ((i & 64) != 0) {
            pricingInfo = geniePlusEligibility.geniePlusPricingInfo;
        }
        if ((i & 128) != 0) {
            list3 = geniePlusEligibility.flexEligibilityWindows;
        }
        PricingInfo pricingInfo2 = pricingInfo;
        List list4 = list3;
        Map map2 = map;
        Boolean bool3 = bool2;
        return geniePlusEligibility.copy(bool, localDateTime, list, list2, map2, bool3, pricingInfo2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getPurchaseAvailabilityStartDateTime() {
        return this.purchaseAvailabilityStartDateTime;
    }

    @Nullable
    public final List<String> component3() {
        return this.guestsWithGeniePlus;
    }

    @Nullable
    public final List<String> component4() {
        return this.combinedGeniePlusParkIds;
    }

    @Nullable
    public final Map<String, List<String>> component5() {
        return this.guestsToGeniePlusParkIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasGeniePlusForDifferentPark() {
        return this.hasGeniePlusForDifferentPark;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PricingInfo getGeniePlusPricingInfo() {
        return this.geniePlusPricingInfo;
    }

    @Nullable
    public final List<FlexEligibilityWindow> component8() {
        return this.flexEligibilityWindows;
    }

    @NotNull
    public final GeniePlusEligibility copy(@Nullable Boolean isGeniePlusAvailableForPurchase, @Nullable LocalDateTime purchaseAvailabilityStartDateTime, @Nullable List<String> guestsWithGeniePlus, @Nullable List<String> combinedGeniePlusParkIds, @Nullable Map<String, ? extends List<String>> guestsToGeniePlusParkIds, @Nullable Boolean hasGeniePlusForDifferentPark, @Nullable PricingInfo geniePlusPricingInfo, @Nullable List<FlexEligibilityWindow> flexEligibilityWindows) {
        return new GeniePlusEligibility(isGeniePlusAvailableForPurchase, purchaseAvailabilityStartDateTime, guestsWithGeniePlus, combinedGeniePlusParkIds, guestsToGeniePlusParkIds, hasGeniePlusForDifferentPark, geniePlusPricingInfo, flexEligibilityWindows);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusEligibility)) {
            return false;
        }
        GeniePlusEligibility geniePlusEligibility = (GeniePlusEligibility) other;
        return Intrinsics.areEqual(this.isGeniePlusAvailableForPurchase, geniePlusEligibility.isGeniePlusAvailableForPurchase) && Intrinsics.areEqual(this.purchaseAvailabilityStartDateTime, geniePlusEligibility.purchaseAvailabilityStartDateTime) && Intrinsics.areEqual(this.guestsWithGeniePlus, geniePlusEligibility.guestsWithGeniePlus) && Intrinsics.areEqual(this.combinedGeniePlusParkIds, geniePlusEligibility.combinedGeniePlusParkIds) && Intrinsics.areEqual(this.guestsToGeniePlusParkIds, geniePlusEligibility.guestsToGeniePlusParkIds) && Intrinsics.areEqual(this.hasGeniePlusForDifferentPark, geniePlusEligibility.hasGeniePlusForDifferentPark) && Intrinsics.areEqual(this.geniePlusPricingInfo, geniePlusEligibility.geniePlusPricingInfo) && Intrinsics.areEqual(this.flexEligibilityWindows, geniePlusEligibility.flexEligibilityWindows);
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

    @Nullable
    public final LocalDateTime getPurchaseAvailabilityStartDateTime() {
        return this.purchaseAvailabilityStartDateTime;
    }

    public int hashCode() {
        Boolean bool = this.isGeniePlusAvailableForPurchase;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        LocalDateTime localDateTime = this.purchaseAvailabilityStartDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        List<String> list = this.guestsWithGeniePlus;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.combinedGeniePlusParkIds;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, List<String>> map = this.guestsToGeniePlusParkIds;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool2 = this.hasGeniePlusForDifferentPark;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        PricingInfo pricingInfo = this.geniePlusPricingInfo;
        int iHashCode7 = (iHashCode6 + (pricingInfo == null ? 0 : pricingInfo.hashCode())) * 31;
        List<FlexEligibilityWindow> list3 = this.flexEligibilityWindows;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @NotNull
    public String toString() {
        return "GeniePlusEligibility(isGeniePlusAvailableForPurchase=" + this.isGeniePlusAvailableForPurchase + ", purchaseAvailabilityStartDateTime=" + this.purchaseAvailabilityStartDateTime + ", guestsWithGeniePlus=" + this.guestsWithGeniePlus + ", combinedGeniePlusParkIds=" + this.combinedGeniePlusParkIds + ", guestsToGeniePlusParkIds=" + this.guestsToGeniePlusParkIds + ", hasGeniePlusForDifferentPark=" + this.hasGeniePlusForDifferentPark + ", geniePlusPricingInfo=" + this.geniePlusPricingInfo + ", flexEligibilityWindows=" + this.flexEligibilityWindows + ")";
    }
}
