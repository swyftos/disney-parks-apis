package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceResponseV2;", "", "eligibility", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "bannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience;", "availableExperiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedExperience;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEligibility", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "getBannerDisplay", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceResponseV2 {

    @Nullable
    private final List<Experience> availableExperiences;

    @Nullable
    private final GeniePlusBannerDisplayV2 bannerDisplay;

    @Nullable
    private final List<ClosedExperience> closedExperiences;

    @Nullable
    private final EligibilityV2 eligibility;

    @Nullable
    private final List<Experience> preferredExperiences;

    public ExperienceResponseV2(@Nullable EligibilityV2 eligibilityV2, @Nullable GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, @Nullable List<Experience> list, @Nullable List<Experience> list2, @Nullable List<ClosedExperience> list3) {
        this.eligibility = eligibilityV2;
        this.bannerDisplay = geniePlusBannerDisplayV2;
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExperienceResponseV2 copy$default(ExperienceResponseV2 experienceResponseV2, EligibilityV2 eligibilityV2, GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            eligibilityV2 = experienceResponseV2.eligibility;
        }
        if ((i & 2) != 0) {
            geniePlusBannerDisplayV2 = experienceResponseV2.bannerDisplay;
        }
        if ((i & 4) != 0) {
            list = experienceResponseV2.preferredExperiences;
        }
        if ((i & 8) != 0) {
            list2 = experienceResponseV2.availableExperiences;
        }
        if ((i & 16) != 0) {
            list3 = experienceResponseV2.closedExperiences;
        }
        List list4 = list3;
        List list5 = list;
        return experienceResponseV2.copy(eligibilityV2, geniePlusBannerDisplayV2, list5, list2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EligibilityV2 getEligibility() {
        return this.eligibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeniePlusBannerDisplayV2 getBannerDisplay() {
        return this.bannerDisplay;
    }

    @Nullable
    public final List<Experience> component3() {
        return this.preferredExperiences;
    }

    @Nullable
    public final List<Experience> component4() {
        return this.availableExperiences;
    }

    @Nullable
    public final List<ClosedExperience> component5() {
        return this.closedExperiences;
    }

    @NotNull
    public final ExperienceResponseV2 copy(@Nullable EligibilityV2 eligibility, @Nullable GeniePlusBannerDisplayV2 bannerDisplay, @Nullable List<Experience> preferredExperiences, @Nullable List<Experience> availableExperiences, @Nullable List<ClosedExperience> closedExperiences) {
        return new ExperienceResponseV2(eligibility, bannerDisplay, preferredExperiences, availableExperiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceResponseV2)) {
            return false;
        }
        ExperienceResponseV2 experienceResponseV2 = (ExperienceResponseV2) other;
        return Intrinsics.areEqual(this.eligibility, experienceResponseV2.eligibility) && Intrinsics.areEqual(this.bannerDisplay, experienceResponseV2.bannerDisplay) && Intrinsics.areEqual(this.preferredExperiences, experienceResponseV2.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, experienceResponseV2.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, experienceResponseV2.closedExperiences);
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
    public final List<ClosedExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final EligibilityV2 getEligibility() {
        return this.eligibility;
    }

    @Nullable
    public final List<Experience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        EligibilityV2 eligibilityV2 = this.eligibility;
        int iHashCode = (eligibilityV2 == null ? 0 : eligibilityV2.hashCode()) * 31;
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2 = this.bannerDisplay;
        int iHashCode2 = (iHashCode + (geniePlusBannerDisplayV2 == null ? 0 : geniePlusBannerDisplayV2.hashCode())) * 31;
        List<Experience> list = this.preferredExperiences;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Experience> list2 = this.availableExperiences;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ClosedExperience> list3 = this.closedExperiences;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceResponseV2(eligibility=" + this.eligibility + ", bannerDisplay=" + this.bannerDisplay + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
