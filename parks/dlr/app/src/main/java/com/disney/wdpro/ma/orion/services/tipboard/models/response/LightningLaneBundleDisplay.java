package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay;", "", "combinedEligibleGuestIds", "", "", "nextRedeemableExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RedeemableExperience;", "bundleStackDisplayState", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;)V", "getCombinedEligibleGuestIds", "()Ljava/util/List;", "getNextRedeemableExperiences", "getBundleStackDisplayState", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "BundleStackDisplayState", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLaneBundleDisplay {

    @Nullable
    private final BundleStackDisplayState bundleStackDisplayState;

    @Nullable
    private final List<String> combinedEligibleGuestIds;

    @Nullable
    private final List<RedeemableExperience> nextRedeemableExperiences;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay$BundleStackDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "NOT_AVAILABLE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BundleStackDisplayState {
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        NOT_AVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BundleStackDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    public LightningLaneBundleDisplay(@Nullable List<String> list, @Nullable List<RedeemableExperience> list2, @Nullable BundleStackDisplayState bundleStackDisplayState) {
        this.combinedEligibleGuestIds = list;
        this.nextRedeemableExperiences = list2;
        this.bundleStackDisplayState = bundleStackDisplayState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightningLaneBundleDisplay copy$default(LightningLaneBundleDisplay lightningLaneBundleDisplay, List list, List list2, BundleStackDisplayState bundleStackDisplayState, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lightningLaneBundleDisplay.combinedEligibleGuestIds;
        }
        if ((i & 2) != 0) {
            list2 = lightningLaneBundleDisplay.nextRedeemableExperiences;
        }
        if ((i & 4) != 0) {
            bundleStackDisplayState = lightningLaneBundleDisplay.bundleStackDisplayState;
        }
        return lightningLaneBundleDisplay.copy(list, list2, bundleStackDisplayState);
    }

    @Nullable
    public final List<String> component1() {
        return this.combinedEligibleGuestIds;
    }

    @Nullable
    public final List<RedeemableExperience> component2() {
        return this.nextRedeemableExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @NotNull
    public final LightningLaneBundleDisplay copy(@Nullable List<String> combinedEligibleGuestIds, @Nullable List<RedeemableExperience> nextRedeemableExperiences, @Nullable BundleStackDisplayState bundleStackDisplayState) {
        return new LightningLaneBundleDisplay(combinedEligibleGuestIds, nextRedeemableExperiences, bundleStackDisplayState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLaneBundleDisplay)) {
            return false;
        }
        LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) other;
        return Intrinsics.areEqual(this.combinedEligibleGuestIds, lightningLaneBundleDisplay.combinedEligibleGuestIds) && Intrinsics.areEqual(this.nextRedeemableExperiences, lightningLaneBundleDisplay.nextRedeemableExperiences) && this.bundleStackDisplayState == lightningLaneBundleDisplay.bundleStackDisplayState;
    }

    @Nullable
    public final BundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @Nullable
    public final List<String> getCombinedEligibleGuestIds() {
        return this.combinedEligibleGuestIds;
    }

    @Nullable
    public final List<RedeemableExperience> getNextRedeemableExperiences() {
        return this.nextRedeemableExperiences;
    }

    public int hashCode() {
        List<String> list = this.combinedEligibleGuestIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<RedeemableExperience> list2 = this.nextRedeemableExperiences;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        BundleStackDisplayState bundleStackDisplayState = this.bundleStackDisplayState;
        return iHashCode2 + (bundleStackDisplayState != null ? bundleStackDisplayState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LightningLaneBundleDisplay(combinedEligibleGuestIds=" + this.combinedEligibleGuestIds + ", nextRedeemableExperiences=" + this.nextRedeemableExperiences + ", bundleStackDisplayState=" + this.bundleStackDisplayState + ")";
    }
}
