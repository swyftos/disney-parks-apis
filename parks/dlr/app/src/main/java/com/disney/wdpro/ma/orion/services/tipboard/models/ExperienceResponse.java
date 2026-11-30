package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceResponse;", "", "eligibility", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/Eligibility;", "bannerDisplay", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/GeniePlusBannerDisplay;", "preferredExperiences", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/Experience;", "availableExperiences", "closedExperiences", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ClosedExperience;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/Eligibility;Lcom/disney/wdpro/ma/orion/services/tipboard/models/GeniePlusBannerDisplay;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEligibility", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/Eligibility;", "getBannerDisplay", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/GeniePlusBannerDisplay;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceResponse {

    @NotNull
    private final List<Experience> availableExperiences;

    @Nullable
    private final GeniePlusBannerDisplay bannerDisplay;

    @NotNull
    private final List<ClosedExperience> closedExperiences;

    @Nullable
    private final Eligibility eligibility;

    @NotNull
    private final List<Experience> preferredExperiences;

    public ExperienceResponse(@Nullable Eligibility eligibility, @Nullable GeniePlusBannerDisplay geniePlusBannerDisplay, @NotNull List<Experience> list, @NotNull List<Experience> list2, @NotNull List<ClosedExperience> list3) {
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "availableExperiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
        this.eligibility = eligibility;
        this.bannerDisplay = geniePlusBannerDisplay;
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExperienceResponse copy$default(ExperienceResponse experienceResponse, Eligibility eligibility, GeniePlusBannerDisplay geniePlusBannerDisplay, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            eligibility = experienceResponse.eligibility;
        }
        if ((i & 2) != 0) {
            geniePlusBannerDisplay = experienceResponse.bannerDisplay;
        }
        if ((i & 4) != 0) {
            list = experienceResponse.preferredExperiences;
        }
        if ((i & 8) != 0) {
            list2 = experienceResponse.availableExperiences;
        }
        if ((i & 16) != 0) {
            list3 = experienceResponse.closedExperiences;
        }
        List list4 = list3;
        List list5 = list;
        return experienceResponse.copy(eligibility, geniePlusBannerDisplay, list5, list2, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Eligibility getEligibility() {
        return this.eligibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeniePlusBannerDisplay getBannerDisplay() {
        return this.bannerDisplay;
    }

    @NotNull
    public final List<Experience> component3() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<Experience> component4() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<ClosedExperience> component5() {
        return this.closedExperiences;
    }

    @NotNull
    public final ExperienceResponse copy(@Nullable Eligibility eligibility, @Nullable GeniePlusBannerDisplay bannerDisplay, @NotNull List<Experience> preferredExperiences, @NotNull List<Experience> availableExperiences, @NotNull List<ClosedExperience> closedExperiences) {
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(availableExperiences, "availableExperiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
        return new ExperienceResponse(eligibility, bannerDisplay, preferredExperiences, availableExperiences, closedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceResponse)) {
            return false;
        }
        ExperienceResponse experienceResponse = (ExperienceResponse) other;
        return Intrinsics.areEqual(this.eligibility, experienceResponse.eligibility) && Intrinsics.areEqual(this.bannerDisplay, experienceResponse.bannerDisplay) && Intrinsics.areEqual(this.preferredExperiences, experienceResponse.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, experienceResponse.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, experienceResponse.closedExperiences);
    }

    @NotNull
    public final List<Experience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @Nullable
    public final GeniePlusBannerDisplay getBannerDisplay() {
        return this.bannerDisplay;
    }

    @NotNull
    public final List<ClosedExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @Nullable
    public final Eligibility getEligibility() {
        return this.eligibility;
    }

    @NotNull
    public final List<Experience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        Eligibility eligibility = this.eligibility;
        int iHashCode = (eligibility == null ? 0 : eligibility.hashCode()) * 31;
        GeniePlusBannerDisplay geniePlusBannerDisplay = this.bannerDisplay;
        return ((((((iHashCode + (geniePlusBannerDisplay != null ? geniePlusBannerDisplay.hashCode() : 0)) * 31) + this.preferredExperiences.hashCode()) * 31) + this.availableExperiences.hashCode()) * 31) + this.closedExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceResponse(eligibility=" + this.eligibility + ", bannerDisplay=" + this.bannerDisplay + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ")";
    }
}
