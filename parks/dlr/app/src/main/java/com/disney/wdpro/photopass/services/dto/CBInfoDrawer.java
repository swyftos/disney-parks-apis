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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u0010&\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBInfoDrawer;", "Ljava/io/Serializable;", "image", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "video", "name", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "affiliationTag", "Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "description", "location", "Lcom/disney/wdpro/photopass/services/dto/CBLocation;", "shareCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "tipsCTA", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBLocation;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getImage", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getVideo", "getName", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getAffiliationTag", "()Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "getDescription", "getLocation", "()Lcom/disney/wdpro/photopass/services/dto/CBLocation;", "getShareCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getTipsCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBInfoDrawer implements Serializable {

    @Nullable
    private final CBAffiliationTag affiliationTag;

    @Nullable
    private final CBText description;

    @Nullable
    private final CBMedia image;

    @Nullable
    private final CBLocation location;

    @Nullable
    private final CBText name;

    @Nullable
    private final CBCta shareCTA;

    @Nullable
    private final CBCta tipsCTA;

    @Nullable
    private final CBMedia video;

    @JsonCreator
    public CBInfoDrawer() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CBInfoDrawer copy$default(CBInfoDrawer cBInfoDrawer, CBMedia cBMedia, CBMedia cBMedia2, CBText cBText, CBAffiliationTag cBAffiliationTag, CBText cBText2, CBLocation cBLocation, CBCta cBCta, CBCta cBCta2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBInfoDrawer.image;
        }
        if ((i & 2) != 0) {
            cBMedia2 = cBInfoDrawer.video;
        }
        if ((i & 4) != 0) {
            cBText = cBInfoDrawer.name;
        }
        if ((i & 8) != 0) {
            cBAffiliationTag = cBInfoDrawer.affiliationTag;
        }
        if ((i & 16) != 0) {
            cBText2 = cBInfoDrawer.description;
        }
        if ((i & 32) != 0) {
            cBLocation = cBInfoDrawer.location;
        }
        if ((i & 64) != 0) {
            cBCta = cBInfoDrawer.shareCTA;
        }
        if ((i & 128) != 0) {
            cBCta2 = cBInfoDrawer.tipsCTA;
        }
        CBCta cBCta3 = cBCta;
        CBCta cBCta4 = cBCta2;
        CBText cBText3 = cBText2;
        CBLocation cBLocation2 = cBLocation;
        return cBInfoDrawer.copy(cBMedia, cBMedia2, cBText, cBAffiliationTag, cBText3, cBLocation2, cBCta3, cBCta4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getVideo() {
        return this.video;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBLocation getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBCta getTipsCTA() {
        return this.tipsCTA;
    }

    @NotNull
    public final CBInfoDrawer copy(@JsonProperty("image") @Nullable CBMedia image, @JsonProperty("video") @Nullable CBMedia video, @JsonProperty("name") @Nullable CBText name, @JsonProperty("affiliationTag") @Nullable CBAffiliationTag affiliationTag, @JsonProperty("description") @Nullable CBText description, @JsonProperty("location") @Nullable CBLocation location, @JsonProperty("shareCTA") @Nullable CBCta shareCTA, @JsonProperty("tipsCTA") @Nullable CBCta tipsCTA) {
        return new CBInfoDrawer(image, video, name, affiliationTag, description, location, shareCTA, tipsCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBInfoDrawer)) {
            return false;
        }
        CBInfoDrawer cBInfoDrawer = (CBInfoDrawer) other;
        return Intrinsics.areEqual(this.image, cBInfoDrawer.image) && Intrinsics.areEqual(this.video, cBInfoDrawer.video) && Intrinsics.areEqual(this.name, cBInfoDrawer.name) && Intrinsics.areEqual(this.affiliationTag, cBInfoDrawer.affiliationTag) && Intrinsics.areEqual(this.description, cBInfoDrawer.description) && Intrinsics.areEqual(this.location, cBInfoDrawer.location) && Intrinsics.areEqual(this.shareCTA, cBInfoDrawer.shareCTA) && Intrinsics.areEqual(this.tipsCTA, cBInfoDrawer.tipsCTA);
    }

    @Nullable
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBMedia getImage() {
        return this.image;
    }

    @Nullable
    public final CBLocation getLocation() {
        return this.location;
    }

    @Nullable
    public final CBText getName() {
        return this.name;
    }

    @Nullable
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    @Nullable
    public final CBCta getTipsCTA() {
        return this.tipsCTA;
    }

    @Nullable
    public final CBMedia getVideo() {
        return this.video;
    }

    public int hashCode() {
        CBMedia cBMedia = this.image;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBMedia cBMedia2 = this.video;
        int iHashCode2 = (iHashCode + (cBMedia2 == null ? 0 : cBMedia2.hashCode())) * 31;
        CBText cBText = this.name;
        int iHashCode3 = (iHashCode2 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBAffiliationTag cBAffiliationTag = this.affiliationTag;
        int iHashCode4 = (iHashCode3 + (cBAffiliationTag == null ? 0 : cBAffiliationTag.hashCode())) * 31;
        CBText cBText2 = this.description;
        int iHashCode5 = (iHashCode4 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBLocation cBLocation = this.location;
        int iHashCode6 = (iHashCode5 + (cBLocation == null ? 0 : cBLocation.hashCode())) * 31;
        CBCta cBCta = this.shareCTA;
        int iHashCode7 = (iHashCode6 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.tipsCTA;
        return iHashCode7 + (cBCta2 != null ? cBCta2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBInfoDrawer(image=" + this.image + ", video=" + this.video + ", name=" + this.name + ", affiliationTag=" + this.affiliationTag + ", description=" + this.description + ", location=" + this.location + ", shareCTA=" + this.shareCTA + ", tipsCTA=" + this.tipsCTA + ")";
    }

    @JsonCreator
    public CBInfoDrawer(@JsonProperty("image") @Nullable CBMedia cBMedia, @JsonProperty("video") @Nullable CBMedia cBMedia2, @JsonProperty("name") @Nullable CBText cBText, @JsonProperty("affiliationTag") @Nullable CBAffiliationTag cBAffiliationTag, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("location") @Nullable CBLocation cBLocation, @JsonProperty("shareCTA") @Nullable CBCta cBCta, @JsonProperty("tipsCTA") @Nullable CBCta cBCta2) {
        this.image = cBMedia;
        this.video = cBMedia2;
        this.name = cBText;
        this.affiliationTag = cBAffiliationTag;
        this.description = cBText2;
        this.location = cBLocation;
        this.shareCTA = cBCta;
        this.tipsCTA = cBCta2;
    }

    public /* synthetic */ CBInfoDrawer(CBMedia cBMedia, CBMedia cBMedia2, CBText cBText, CBAffiliationTag cBAffiliationTag, CBText cBText2, CBLocation cBLocation, CBCta cBCta, CBCta cBCta2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBMedia2, (i & 4) != 0 ? null : cBText, (i & 8) != 0 ? null : cBAffiliationTag, (i & 16) != 0 ? null : cBText2, (i & 32) != 0 ? null : cBLocation, (i & 64) != 0 ? null : cBCta, (i & 128) != 0 ? null : cBCta2);
    }
}
