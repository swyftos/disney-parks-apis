package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u00012Bc\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003Ju\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "eligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "bannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "bundleBannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "premierBannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;)V", "getPreferredExperiences", "()Ljava/util/List;", "getExperiences", "getClosedExperiences", "getEligibility", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "getBannerDisplay", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "getBundleBannerDisplay", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "getPremierBannerDisplay", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "getFlexSelectionNavigation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexSelectionNavigationState", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperiences {

    @Nullable
    private final GeniePlusBannerDisplayDomainV2 bannerDisplay;

    @Nullable
    private final LightningLaneBundleBannerDisplay bundleBannerDisplay;

    @NotNull
    private final List<OrionClosedFacility> closedExperiences;

    @Nullable
    private final GeniePlusEligibility eligibility;

    @NotNull
    private final List<OrionExperience> experiences;

    @Nullable
    private final FlexSelectionNavigationState flexSelectionNavigation;

    @NotNull
    private final List<OrionExperience> preferredExperiences;

    @Nullable
    private final DomainLightningLanePremierBannerDisplay premierBannerDisplay;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_FLEX", "PAM_PURCHASE", "PAM_BOOKING", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FlexSelectionNavigationState {
        LEGACY_FLEX,
        PAM_PURCHASE,
        PAM_BOOKING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FlexSelectionNavigationState> getEntries() {
            return $ENTRIES;
        }
    }

    public OrionExperiences(@NotNull List<OrionExperience> list, @NotNull List<OrionExperience> list2, @NotNull List<OrionClosedFacility> list3, @Nullable GeniePlusEligibility geniePlusEligibility, @Nullable GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2, @Nullable LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay, @Nullable DomainLightningLanePremierBannerDisplay domainLightningLanePremierBannerDisplay, @Nullable FlexSelectionNavigationState flexSelectionNavigationState) {
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "experiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
        this.preferredExperiences = list;
        this.experiences = list2;
        this.closedExperiences = list3;
        this.eligibility = geniePlusEligibility;
        this.bannerDisplay = geniePlusBannerDisplayDomainV2;
        this.bundleBannerDisplay = lightningLaneBundleBannerDisplay;
        this.premierBannerDisplay = domainLightningLanePremierBannerDisplay;
        this.flexSelectionNavigation = flexSelectionNavigationState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionExperiences copy$default(OrionExperiences orionExperiences, List list, List list2, List list3, GeniePlusEligibility geniePlusEligibility, GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2, LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay, DomainLightningLanePremierBannerDisplay domainLightningLanePremierBannerDisplay, FlexSelectionNavigationState flexSelectionNavigationState, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionExperiences.preferredExperiences;
        }
        if ((i & 2) != 0) {
            list2 = orionExperiences.experiences;
        }
        if ((i & 4) != 0) {
            list3 = orionExperiences.closedExperiences;
        }
        if ((i & 8) != 0) {
            geniePlusEligibility = orionExperiences.eligibility;
        }
        if ((i & 16) != 0) {
            geniePlusBannerDisplayDomainV2 = orionExperiences.bannerDisplay;
        }
        if ((i & 32) != 0) {
            lightningLaneBundleBannerDisplay = orionExperiences.bundleBannerDisplay;
        }
        if ((i & 64) != 0) {
            domainLightningLanePremierBannerDisplay = orionExperiences.premierBannerDisplay;
        }
        if ((i & 128) != 0) {
            flexSelectionNavigationState = orionExperiences.flexSelectionNavigation;
        }
        DomainLightningLanePremierBannerDisplay domainLightningLanePremierBannerDisplay2 = domainLightningLanePremierBannerDisplay;
        FlexSelectionNavigationState flexSelectionNavigationState2 = flexSelectionNavigationState;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV3 = geniePlusBannerDisplayDomainV2;
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay2 = lightningLaneBundleBannerDisplay;
        return orionExperiences.copy(list, list2, list3, geniePlusEligibility, geniePlusBannerDisplayDomainV3, lightningLaneBundleBannerDisplay2, domainLightningLanePremierBannerDisplay2, flexSelectionNavigationState2);
    }

    @NotNull
    public final List<OrionExperience> component1() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<OrionExperience> component2() {
        return this.experiences;
    }

    @NotNull
    public final List<OrionClosedFacility> component3() {
        return this.closedExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GeniePlusEligibility getEligibility() {
        return this.eligibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GeniePlusBannerDisplayDomainV2 getBannerDisplay() {
        return this.bannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LightningLaneBundleBannerDisplay getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DomainLightningLanePremierBannerDisplay getPremierBannerDisplay() {
        return this.premierBannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    public final OrionExperiences copy(@NotNull List<OrionExperience> preferredExperiences, @NotNull List<OrionExperience> experiences, @NotNull List<OrionClosedFacility> closedExperiences, @Nullable GeniePlusEligibility eligibility, @Nullable GeniePlusBannerDisplayDomainV2 bannerDisplay, @Nullable LightningLaneBundleBannerDisplay bundleBannerDisplay, @Nullable DomainLightningLanePremierBannerDisplay premierBannerDisplay, @Nullable FlexSelectionNavigationState flexSelectionNavigation) {
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
        return new OrionExperiences(preferredExperiences, experiences, closedExperiences, eligibility, bannerDisplay, bundleBannerDisplay, premierBannerDisplay, flexSelectionNavigation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperiences)) {
            return false;
        }
        OrionExperiences orionExperiences = (OrionExperiences) other;
        return Intrinsics.areEqual(this.preferredExperiences, orionExperiences.preferredExperiences) && Intrinsics.areEqual(this.experiences, orionExperiences.experiences) && Intrinsics.areEqual(this.closedExperiences, orionExperiences.closedExperiences) && Intrinsics.areEqual(this.eligibility, orionExperiences.eligibility) && Intrinsics.areEqual(this.bannerDisplay, orionExperiences.bannerDisplay) && Intrinsics.areEqual(this.bundleBannerDisplay, orionExperiences.bundleBannerDisplay) && Intrinsics.areEqual(this.premierBannerDisplay, orionExperiences.premierBannerDisplay) && this.flexSelectionNavigation == orionExperiences.flexSelectionNavigation;
    }

    @Nullable
    public final GeniePlusBannerDisplayDomainV2 getBannerDisplay() {
        return this.bannerDisplay;
    }

    @Nullable
    public final LightningLaneBundleBannerDisplay getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @NotNull
    public final List<OrionClosedFacility> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final GeniePlusEligibility getEligibility() {
        return this.eligibility;
    }

    @NotNull
    public final List<OrionExperience> getExperiences() {
        return this.experiences;
    }

    @Nullable
    public final FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    public final List<OrionExperience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    @Nullable
    public final DomainLightningLanePremierBannerDisplay getPremierBannerDisplay() {
        return this.premierBannerDisplay;
    }

    public int hashCode() {
        int iHashCode = ((((this.preferredExperiences.hashCode() * 31) + this.experiences.hashCode()) * 31) + this.closedExperiences.hashCode()) * 31;
        GeniePlusEligibility geniePlusEligibility = this.eligibility;
        int iHashCode2 = (iHashCode + (geniePlusEligibility == null ? 0 : geniePlusEligibility.hashCode())) * 31;
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = this.bannerDisplay;
        int iHashCode3 = (iHashCode2 + (geniePlusBannerDisplayDomainV2 == null ? 0 : geniePlusBannerDisplayDomainV2.hashCode())) * 31;
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay = this.bundleBannerDisplay;
        int iHashCode4 = (iHashCode3 + (lightningLaneBundleBannerDisplay == null ? 0 : lightningLaneBundleBannerDisplay.hashCode())) * 31;
        DomainLightningLanePremierBannerDisplay domainLightningLanePremierBannerDisplay = this.premierBannerDisplay;
        int iHashCode5 = (iHashCode4 + (domainLightningLanePremierBannerDisplay == null ? 0 : domainLightningLanePremierBannerDisplay.hashCode())) * 31;
        FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        return iHashCode5 + (flexSelectionNavigationState != null ? flexSelectionNavigationState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionExperiences(preferredExperiences=" + this.preferredExperiences + ", experiences=" + this.experiences + ", closedExperiences=" + this.closedExperiences + ", eligibility=" + this.eligibility + ", bannerDisplay=" + this.bannerDisplay + ", bundleBannerDisplay=" + this.bundleBannerDisplay + ", premierBannerDisplay=" + this.premierBannerDisplay + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ")";
    }
}
