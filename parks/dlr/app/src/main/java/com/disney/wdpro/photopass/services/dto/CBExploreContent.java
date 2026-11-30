package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "Ljava/io/Serializable;", "exploreCTACarousel", "Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;", "openCarouselCTA", "exploreCTAFooter", "exploreScreen", "Lcom/disney/wdpro/photopass/services/dto/CBExploreScreenDocument;", "restrictionsScreen", "Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDocument;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;Lcom/disney/wdpro/photopass/services/dto/CBExploreScreenDocument;Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDocument;)V", "getExploreCTACarousel", "()Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;", "getOpenCarouselCTA", "getExploreCTAFooter", "getExploreScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBExploreScreenDocument;", "getRestrictionsScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDocument;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBExploreContent implements Serializable {

    @Nullable
    private final CBExploreCta exploreCTACarousel;

    @Nullable
    private final CBExploreCta exploreCTAFooter;

    @Nullable
    private final CBExploreScreenDocument exploreScreen;

    @Nullable
    private final CBExploreCta openCarouselCTA;

    @Nullable
    private final CBRestrictionsDocument restrictionsScreen;

    @JsonCreator
    public CBExploreContent() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBExploreContent copy$default(CBExploreContent cBExploreContent, CBExploreCta cBExploreCta, CBExploreCta cBExploreCta2, CBExploreCta cBExploreCta3, CBExploreScreenDocument cBExploreScreenDocument, CBRestrictionsDocument cBRestrictionsDocument, int i, Object obj) {
        if ((i & 1) != 0) {
            cBExploreCta = cBExploreContent.exploreCTACarousel;
        }
        if ((i & 2) != 0) {
            cBExploreCta2 = cBExploreContent.openCarouselCTA;
        }
        if ((i & 4) != 0) {
            cBExploreCta3 = cBExploreContent.exploreCTAFooter;
        }
        if ((i & 8) != 0) {
            cBExploreScreenDocument = cBExploreContent.exploreScreen;
        }
        if ((i & 16) != 0) {
            cBRestrictionsDocument = cBExploreContent.restrictionsScreen;
        }
        CBRestrictionsDocument cBRestrictionsDocument2 = cBRestrictionsDocument;
        CBExploreCta cBExploreCta4 = cBExploreCta3;
        return cBExploreContent.copy(cBExploreCta, cBExploreCta2, cBExploreCta4, cBExploreScreenDocument, cBRestrictionsDocument2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBExploreCta getExploreCTACarousel() {
        return this.exploreCTACarousel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBExploreCta getOpenCarouselCTA() {
        return this.openCarouselCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBExploreCta getExploreCTAFooter() {
        return this.exploreCTAFooter;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBExploreScreenDocument getExploreScreen() {
        return this.exploreScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBRestrictionsDocument getRestrictionsScreen() {
        return this.restrictionsScreen;
    }

    @NotNull
    public final CBExploreContent copy(@JsonProperty("exploreCTACarousel") @Nullable CBExploreCta exploreCTACarousel, @JsonProperty("openCarouselCTA") @Nullable CBExploreCta openCarouselCTA, @JsonProperty("exploreCTAFooter") @Nullable CBExploreCta exploreCTAFooter, @JsonProperty("exploreScreen") @Nullable CBExploreScreenDocument exploreScreen, @JsonProperty("restrictionsScreen") @Nullable CBRestrictionsDocument restrictionsScreen) {
        return new CBExploreContent(exploreCTACarousel, openCarouselCTA, exploreCTAFooter, exploreScreen, restrictionsScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBExploreContent)) {
            return false;
        }
        CBExploreContent cBExploreContent = (CBExploreContent) other;
        return Intrinsics.areEqual(this.exploreCTACarousel, cBExploreContent.exploreCTACarousel) && Intrinsics.areEqual(this.openCarouselCTA, cBExploreContent.openCarouselCTA) && Intrinsics.areEqual(this.exploreCTAFooter, cBExploreContent.exploreCTAFooter) && Intrinsics.areEqual(this.exploreScreen, cBExploreContent.exploreScreen) && Intrinsics.areEqual(this.restrictionsScreen, cBExploreContent.restrictionsScreen);
    }

    @Nullable
    public final CBExploreCta getExploreCTACarousel() {
        return this.exploreCTACarousel;
    }

    @Nullable
    public final CBExploreCta getExploreCTAFooter() {
        return this.exploreCTAFooter;
    }

    @Nullable
    public final CBExploreScreenDocument getExploreScreen() {
        return this.exploreScreen;
    }

    @Nullable
    public final CBExploreCta getOpenCarouselCTA() {
        return this.openCarouselCTA;
    }

    @Nullable
    public final CBRestrictionsDocument getRestrictionsScreen() {
        return this.restrictionsScreen;
    }

    public int hashCode() {
        CBExploreCta cBExploreCta = this.exploreCTACarousel;
        int iHashCode = (cBExploreCta == null ? 0 : cBExploreCta.hashCode()) * 31;
        CBExploreCta cBExploreCta2 = this.openCarouselCTA;
        int iHashCode2 = (iHashCode + (cBExploreCta2 == null ? 0 : cBExploreCta2.hashCode())) * 31;
        CBExploreCta cBExploreCta3 = this.exploreCTAFooter;
        int iHashCode3 = (iHashCode2 + (cBExploreCta3 == null ? 0 : cBExploreCta3.hashCode())) * 31;
        CBExploreScreenDocument cBExploreScreenDocument = this.exploreScreen;
        int iHashCode4 = (iHashCode3 + (cBExploreScreenDocument == null ? 0 : cBExploreScreenDocument.hashCode())) * 31;
        CBRestrictionsDocument cBRestrictionsDocument = this.restrictionsScreen;
        return iHashCode4 + (cBRestrictionsDocument != null ? cBRestrictionsDocument.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBExploreContent(exploreCTACarousel=" + this.exploreCTACarousel + ", openCarouselCTA=" + this.openCarouselCTA + ", exploreCTAFooter=" + this.exploreCTAFooter + ", exploreScreen=" + this.exploreScreen + ", restrictionsScreen=" + this.restrictionsScreen + ")";
    }

    @JsonCreator
    public CBExploreContent(@JsonProperty("exploreCTACarousel") @Nullable CBExploreCta cBExploreCta, @JsonProperty("openCarouselCTA") @Nullable CBExploreCta cBExploreCta2, @JsonProperty("exploreCTAFooter") @Nullable CBExploreCta cBExploreCta3, @JsonProperty("exploreScreen") @Nullable CBExploreScreenDocument cBExploreScreenDocument, @JsonProperty("restrictionsScreen") @Nullable CBRestrictionsDocument cBRestrictionsDocument) {
        this.exploreCTACarousel = cBExploreCta;
        this.openCarouselCTA = cBExploreCta2;
        this.exploreCTAFooter = cBExploreCta3;
        this.exploreScreen = cBExploreScreenDocument;
        this.restrictionsScreen = cBRestrictionsDocument;
    }

    public /* synthetic */ CBExploreContent(CBExploreCta cBExploreCta, CBExploreCta cBExploreCta2, CBExploreCta cBExploreCta3, CBExploreScreenDocument cBExploreScreenDocument, CBRestrictionsDocument cBRestrictionsDocument, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBExploreCta, (i & 2) != 0 ? null : cBExploreCta2, (i & 4) != 0 ? null : cBExploreCta3, (i & 8) != 0 ? null : cBExploreScreenDocument, (i & 16) != 0 ? null : cBRestrictionsDocument);
    }
}
