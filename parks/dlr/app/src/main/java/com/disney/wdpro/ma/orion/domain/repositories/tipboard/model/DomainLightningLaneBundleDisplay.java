package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%BU\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003Jc\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay;", "", "combinedEligibleGuestIds", "", "", "nextRedeemableExperiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainRedeemableExperience;", "facilityName", "parkName", "bundleStackDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "guestAvatars", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;Ljava/util/List;)V", "getCombinedEligibleGuestIds", "()Ljava/util/List;", "getNextRedeemableExperiences", "getFacilityName", "()Ljava/lang/String;", "getParkName", "getBundleStackDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "getGuestAvatars", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "DomainBundleStackDisplayState", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DomainLightningLaneBundleDisplay {

    @Nullable
    private final DomainBundleStackDisplayState bundleStackDisplayState;

    @Nullable
    private final List<String> combinedEligibleGuestIds;

    @Nullable
    private final String facilityName;

    @Nullable
    private final List<MAAssetType> guestAvatars;

    @Nullable
    private final List<DomainRedeemableExperience> nextRedeemableExperiences;

    @Nullable
    private final String parkName;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "NOT_AVAILABLE", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DomainBundleStackDisplayState {
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        NOT_AVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DomainBundleStackDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    public DomainLightningLaneBundleDisplay(@Nullable List<String> list, @Nullable List<DomainRedeemableExperience> list2, @Nullable String str, @Nullable String str2, @Nullable DomainBundleStackDisplayState domainBundleStackDisplayState, @Nullable List<? extends MAAssetType> list3) {
        this.combinedEligibleGuestIds = list;
        this.nextRedeemableExperiences = list2;
        this.facilityName = str;
        this.parkName = str2;
        this.bundleStackDisplayState = domainBundleStackDisplayState;
        this.guestAvatars = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainLightningLaneBundleDisplay copy$default(DomainLightningLaneBundleDisplay domainLightningLaneBundleDisplay, List list, List list2, String str, String str2, DomainBundleStackDisplayState domainBundleStackDisplayState, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = domainLightningLaneBundleDisplay.combinedEligibleGuestIds;
        }
        if ((i & 2) != 0) {
            list2 = domainLightningLaneBundleDisplay.nextRedeemableExperiences;
        }
        if ((i & 4) != 0) {
            str = domainLightningLaneBundleDisplay.facilityName;
        }
        if ((i & 8) != 0) {
            str2 = domainLightningLaneBundleDisplay.parkName;
        }
        if ((i & 16) != 0) {
            domainBundleStackDisplayState = domainLightningLaneBundleDisplay.bundleStackDisplayState;
        }
        if ((i & 32) != 0) {
            list3 = domainLightningLaneBundleDisplay.guestAvatars;
        }
        DomainBundleStackDisplayState domainBundleStackDisplayState2 = domainBundleStackDisplayState;
        List list4 = list3;
        return domainLightningLaneBundleDisplay.copy(list, list2, str, str2, domainBundleStackDisplayState2, list4);
    }

    @Nullable
    public final List<String> component1() {
        return this.combinedEligibleGuestIds;
    }

    @Nullable
    public final List<DomainRedeemableExperience> component2() {
        return this.nextRedeemableExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DomainBundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @Nullable
    public final List<MAAssetType> component6() {
        return this.guestAvatars;
    }

    @NotNull
    public final DomainLightningLaneBundleDisplay copy(@Nullable List<String> combinedEligibleGuestIds, @Nullable List<DomainRedeemableExperience> nextRedeemableExperiences, @Nullable String facilityName, @Nullable String parkName, @Nullable DomainBundleStackDisplayState bundleStackDisplayState, @Nullable List<? extends MAAssetType> guestAvatars) {
        return new DomainLightningLaneBundleDisplay(combinedEligibleGuestIds, nextRedeemableExperiences, facilityName, parkName, bundleStackDisplayState, guestAvatars);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainLightningLaneBundleDisplay)) {
            return false;
        }
        DomainLightningLaneBundleDisplay domainLightningLaneBundleDisplay = (DomainLightningLaneBundleDisplay) other;
        return Intrinsics.areEqual(this.combinedEligibleGuestIds, domainLightningLaneBundleDisplay.combinedEligibleGuestIds) && Intrinsics.areEqual(this.nextRedeemableExperiences, domainLightningLaneBundleDisplay.nextRedeemableExperiences) && Intrinsics.areEqual(this.facilityName, domainLightningLaneBundleDisplay.facilityName) && Intrinsics.areEqual(this.parkName, domainLightningLaneBundleDisplay.parkName) && this.bundleStackDisplayState == domainLightningLaneBundleDisplay.bundleStackDisplayState && Intrinsics.areEqual(this.guestAvatars, domainLightningLaneBundleDisplay.guestAvatars);
    }

    @Nullable
    public final DomainBundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @Nullable
    public final List<String> getCombinedEligibleGuestIds() {
        return this.combinedEligibleGuestIds;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<MAAssetType> getGuestAvatars() {
        return this.guestAvatars;
    }

    @Nullable
    public final List<DomainRedeemableExperience> getNextRedeemableExperiences() {
        return this.nextRedeemableExperiences;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        List<String> list = this.combinedEligibleGuestIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<DomainRedeemableExperience> list2 = this.nextRedeemableExperiences;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.facilityName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parkName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DomainBundleStackDisplayState domainBundleStackDisplayState = this.bundleStackDisplayState;
        int iHashCode5 = (iHashCode4 + (domainBundleStackDisplayState == null ? 0 : domainBundleStackDisplayState.hashCode())) * 31;
        List<MAAssetType> list3 = this.guestAvatars;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DomainLightningLaneBundleDisplay(combinedEligibleGuestIds=" + this.combinedEligibleGuestIds + ", nextRedeemableExperiences=" + this.nextRedeemableExperiences + ", facilityName=" + this.facilityName + ", parkName=" + this.parkName + ", bundleStackDisplayState=" + this.bundleStackDisplayState + ", guestAvatars=" + this.guestAvatars + ")";
    }
}
