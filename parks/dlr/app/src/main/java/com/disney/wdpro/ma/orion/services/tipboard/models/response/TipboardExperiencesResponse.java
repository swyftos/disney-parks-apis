package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u00012Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rHÆ\u0003J{\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001f¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "", "bundleBannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;", "premierBannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;", "eligibility", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "bannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience;", "availableExperiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedExperience;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBundleBannerDisplay", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;", "getPremierBannerDisplay", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePremierBannerDisplay;", "getFlexSelectionNavigation", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;", "getEligibility", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "getBannerDisplay", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexSelectionNavigation", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TipboardExperiencesResponse {

    @Nullable
    private final List<Experience> availableExperiences;

    @Nullable
    private final GeniePlusBannerDisplayV2 bannerDisplay;

    @Nullable
    private final LightningLaneBannerDisplay bundleBannerDisplay;

    @Nullable
    private final List<ClosedExperience> closedExperiences;

    @Nullable
    private final EligibilityV2 eligibility;

    @Nullable
    private final FlexSelectionNavigation flexSelectionNavigation;

    @Nullable
    private final List<Experience> preferredExperiences;

    @Nullable
    private final LightningLanePremierBannerDisplay premierBannerDisplay;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse$FlexSelectionNavigation;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_FLEX", "PAM_PURCHASE", "PAM_BOOKING", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FlexSelectionNavigation {
        LEGACY_FLEX,
        PAM_PURCHASE,
        PAM_BOOKING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FlexSelectionNavigation> getEntries() {
            return $ENTRIES;
        }
    }

    public TipboardExperiencesResponse(@Nullable LightningLaneBannerDisplay lightningLaneBannerDisplay, @Nullable LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay, @Nullable FlexSelectionNavigation flexSelectionNavigation, @Nullable EligibilityV2 eligibilityV2, @Nullable GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, @Nullable List<Experience> list, @Nullable List<Experience> list2, @Nullable List<ClosedExperience> list3) {
        this.bundleBannerDisplay = lightningLaneBannerDisplay;
        this.premierBannerDisplay = lightningLanePremierBannerDisplay;
        this.flexSelectionNavigation = flexSelectionNavigation;
        this.eligibility = eligibilityV2;
        this.bannerDisplay = geniePlusBannerDisplayV2;
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TipboardExperiencesResponse copy$default(TipboardExperiencesResponse tipboardExperiencesResponse, LightningLaneBannerDisplay lightningLaneBannerDisplay, LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay, FlexSelectionNavigation flexSelectionNavigation, EligibilityV2 eligibilityV2, GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            lightningLaneBannerDisplay = tipboardExperiencesResponse.bundleBannerDisplay;
        }
        if ((i & 2) != 0) {
            lightningLanePremierBannerDisplay = tipboardExperiencesResponse.premierBannerDisplay;
        }
        if ((i & 4) != 0) {
            flexSelectionNavigation = tipboardExperiencesResponse.flexSelectionNavigation;
        }
        if ((i & 8) != 0) {
            eligibilityV2 = tipboardExperiencesResponse.eligibility;
        }
        if ((i & 16) != 0) {
            geniePlusBannerDisplayV2 = tipboardExperiencesResponse.bannerDisplay;
        }
        if ((i & 32) != 0) {
            list = tipboardExperiencesResponse.preferredExperiences;
        }
        if ((i & 64) != 0) {
            list2 = tipboardExperiencesResponse.availableExperiences;
        }
        if ((i & 128) != 0) {
            list3 = tipboardExperiencesResponse.closedExperiences;
        }
        List list4 = list2;
        List list5 = list3;
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV3 = geniePlusBannerDisplayV2;
        List list6 = list;
        return tipboardExperiencesResponse.copy(lightningLaneBannerDisplay, lightningLanePremierBannerDisplay, flexSelectionNavigation, eligibilityV2, geniePlusBannerDisplayV3, list6, list4, list5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LightningLaneBannerDisplay getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightningLanePremierBannerDisplay getPremierBannerDisplay() {
        return this.premierBannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FlexSelectionNavigation getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EligibilityV2 getEligibility() {
        return this.eligibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GeniePlusBannerDisplayV2 getBannerDisplay() {
        return this.bannerDisplay;
    }

    @Nullable
    public final List<Experience> component6() {
        return this.preferredExperiences;
    }

    @Nullable
    public final List<Experience> component7() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ClosedExperience> component8() {
        return this.closedExperiences;
    }

    @NotNull
    public final TipboardExperiencesResponse copy(@Nullable LightningLaneBannerDisplay bundleBannerDisplay, @Nullable LightningLanePremierBannerDisplay premierBannerDisplay, @Nullable FlexSelectionNavigation flexSelectionNavigation, @Nullable EligibilityV2 eligibility, @Nullable GeniePlusBannerDisplayV2 bannerDisplay, @Nullable List<Experience> preferredExperiences, @Nullable List<Experience> availableExperiences, @Nullable List<ClosedExperience> closedExperiences) {
        return new TipboardExperiencesResponse(bundleBannerDisplay, premierBannerDisplay, flexSelectionNavigation, eligibility, bannerDisplay, preferredExperiences, availableExperiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipboardExperiencesResponse)) {
            return false;
        }
        TipboardExperiencesResponse tipboardExperiencesResponse = (TipboardExperiencesResponse) other;
        return Intrinsics.areEqual(this.bundleBannerDisplay, tipboardExperiencesResponse.bundleBannerDisplay) && Intrinsics.areEqual(this.premierBannerDisplay, tipboardExperiencesResponse.premierBannerDisplay) && this.flexSelectionNavigation == tipboardExperiencesResponse.flexSelectionNavigation && Intrinsics.areEqual(this.eligibility, tipboardExperiencesResponse.eligibility) && Intrinsics.areEqual(this.bannerDisplay, tipboardExperiencesResponse.bannerDisplay) && Intrinsics.areEqual(this.preferredExperiences, tipboardExperiencesResponse.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, tipboardExperiencesResponse.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, tipboardExperiencesResponse.closedExperiences);
    }

    @Nullable
    public final List<Experience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @Nullable
    public final GeniePlusBannerDisplayV2 getBannerDisplay() {
        return this.bannerDisplay;
    }

    @Nullable
    public final LightningLaneBannerDisplay getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @Nullable
    public final List<ClosedExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final EligibilityV2 getEligibility() {
        return this.eligibility;
    }

    @Nullable
    public final FlexSelectionNavigation getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @Nullable
    public final List<Experience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    @Nullable
    public final LightningLanePremierBannerDisplay getPremierBannerDisplay() {
        return this.premierBannerDisplay;
    }

    public int hashCode() {
        LightningLaneBannerDisplay lightningLaneBannerDisplay = this.bundleBannerDisplay;
        int iHashCode = (lightningLaneBannerDisplay == null ? 0 : lightningLaneBannerDisplay.hashCode()) * 31;
        LightningLanePremierBannerDisplay lightningLanePremierBannerDisplay = this.premierBannerDisplay;
        int iHashCode2 = (iHashCode + (lightningLanePremierBannerDisplay == null ? 0 : lightningLanePremierBannerDisplay.hashCode())) * 31;
        FlexSelectionNavigation flexSelectionNavigation = this.flexSelectionNavigation;
        int iHashCode3 = (iHashCode2 + (flexSelectionNavigation == null ? 0 : flexSelectionNavigation.hashCode())) * 31;
        EligibilityV2 eligibilityV2 = this.eligibility;
        int iHashCode4 = (iHashCode3 + (eligibilityV2 == null ? 0 : eligibilityV2.hashCode())) * 31;
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2 = this.bannerDisplay;
        int iHashCode5 = (iHashCode4 + (geniePlusBannerDisplayV2 == null ? 0 : geniePlusBannerDisplayV2.hashCode())) * 31;
        List<Experience> list = this.preferredExperiences;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<Experience> list2 = this.availableExperiences;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ClosedExperience> list3 = this.closedExperiences;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TipboardExperiencesResponse(bundleBannerDisplay=" + this.bundleBannerDisplay + ", premierBannerDisplay=" + this.premierBannerDisplay + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ", eligibility=" + this.eligibility + ", bannerDisplay=" + this.bannerDisplay + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
