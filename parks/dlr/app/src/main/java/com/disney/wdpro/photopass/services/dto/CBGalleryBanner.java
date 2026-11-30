package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ji\u0010&\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "backgroundImage", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "accessibility", "", "deeplink", "deeplinkType", "title", "Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "description", "cta", "Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;)V", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getBackgroundImage", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getAccessibility", "()Ljava/lang/String;", "getDeeplink", "getDeeplinkType", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "getDescription", "getCta", "()Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGalleryBanner {

    @Nullable
    private final String accessibility;

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBMedia backgroundImage;

    @Nullable
    private final CBStyleableCTA cta;

    @Nullable
    private final String deeplink;

    @Nullable
    private final String deeplinkType;

    @Nullable
    private final CBCustomizableText description;

    @Nullable
    private final CBCustomizableText title;

    @JsonCreator
    public CBGalleryBanner() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CBGalleryBanner copy$default(CBGalleryBanner cBGalleryBanner, CBAnalytics cBAnalytics, CBMedia cBMedia, String str, String str2, String str3, CBCustomizableText cBCustomizableText, CBCustomizableText cBCustomizableText2, CBStyleableCTA cBStyleableCTA, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAnalytics = cBGalleryBanner.analytics;
        }
        if ((i & 2) != 0) {
            cBMedia = cBGalleryBanner.backgroundImage;
        }
        if ((i & 4) != 0) {
            str = cBGalleryBanner.accessibility;
        }
        if ((i & 8) != 0) {
            str2 = cBGalleryBanner.deeplink;
        }
        if ((i & 16) != 0) {
            str3 = cBGalleryBanner.deeplinkType;
        }
        if ((i & 32) != 0) {
            cBCustomizableText = cBGalleryBanner.title;
        }
        if ((i & 64) != 0) {
            cBCustomizableText2 = cBGalleryBanner.description;
        }
        if ((i & 128) != 0) {
            cBStyleableCTA = cBGalleryBanner.cta;
        }
        CBCustomizableText cBCustomizableText3 = cBCustomizableText2;
        CBStyleableCTA cBStyleableCTA2 = cBStyleableCTA;
        String str4 = str3;
        CBCustomizableText cBCustomizableText4 = cBCustomizableText;
        return cBGalleryBanner.copy(cBAnalytics, cBMedia, str, str2, str4, cBCustomizableText4, cBCustomizableText3, cBStyleableCTA2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeeplinkType() {
        return this.deeplinkType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBCustomizableText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBCustomizableText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBStyleableCTA getCta() {
        return this.cta;
    }

    @NotNull
    public final CBGalleryBanner copy(@JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("backgroundImage") @Nullable CBMedia backgroundImage, @JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("deeplink") @Nullable String deeplink, @JsonProperty("deeplinkType") @Nullable String deeplinkType, @JsonProperty("title") @Nullable CBCustomizableText title, @JsonProperty("description") @Nullable CBCustomizableText description, @JsonProperty("cta") @Nullable CBStyleableCTA cta) {
        return new CBGalleryBanner(analytics, backgroundImage, accessibility, deeplink, deeplinkType, title, description, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGalleryBanner)) {
            return false;
        }
        CBGalleryBanner cBGalleryBanner = (CBGalleryBanner) other;
        return Intrinsics.areEqual(this.analytics, cBGalleryBanner.analytics) && Intrinsics.areEqual(this.backgroundImage, cBGalleryBanner.backgroundImage) && Intrinsics.areEqual(this.accessibility, cBGalleryBanner.accessibility) && Intrinsics.areEqual(this.deeplink, cBGalleryBanner.deeplink) && Intrinsics.areEqual(this.deeplinkType, cBGalleryBanner.deeplinkType) && Intrinsics.areEqual(this.title, cBGalleryBanner.title) && Intrinsics.areEqual(this.description, cBGalleryBanner.description) && Intrinsics.areEqual(this.cta, cBGalleryBanner.cta);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBMedia getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final CBStyleableCTA getCta() {
        return this.cta;
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    public final String getDeeplinkType() {
        return this.deeplinkType;
    }

    @Nullable
    public final CBCustomizableText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBCustomizableText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode = (cBAnalytics == null ? 0 : cBAnalytics.hashCode()) * 31;
        CBMedia cBMedia = this.backgroundImage;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deeplink;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplinkType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CBCustomizableText cBCustomizableText = this.title;
        int iHashCode6 = (iHashCode5 + (cBCustomizableText == null ? 0 : cBCustomizableText.hashCode())) * 31;
        CBCustomizableText cBCustomizableText2 = this.description;
        int iHashCode7 = (iHashCode6 + (cBCustomizableText2 == null ? 0 : cBCustomizableText2.hashCode())) * 31;
        CBStyleableCTA cBStyleableCTA = this.cta;
        return iHashCode7 + (cBStyleableCTA != null ? cBStyleableCTA.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGalleryBanner(analytics=" + this.analytics + ", backgroundImage=" + this.backgroundImage + ", accessibility=" + this.accessibility + ", deeplink=" + this.deeplink + ", deeplinkType=" + this.deeplinkType + ", title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ")";
    }

    @JsonCreator
    public CBGalleryBanner(@JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("backgroundImage") @Nullable CBMedia cBMedia, @JsonProperty("accessibility") @Nullable String str, @JsonProperty("deeplink") @Nullable String str2, @JsonProperty("deeplinkType") @Nullable String str3, @JsonProperty("title") @Nullable CBCustomizableText cBCustomizableText, @JsonProperty("description") @Nullable CBCustomizableText cBCustomizableText2, @JsonProperty("cta") @Nullable CBStyleableCTA cBStyleableCTA) {
        this.analytics = cBAnalytics;
        this.backgroundImage = cBMedia;
        this.accessibility = str;
        this.deeplink = str2;
        this.deeplinkType = str3;
        this.title = cBCustomizableText;
        this.description = cBCustomizableText2;
        this.cta = cBStyleableCTA;
    }

    public /* synthetic */ CBGalleryBanner(CBAnalytics cBAnalytics, CBMedia cBMedia, String str, String str2, String str3, CBCustomizableText cBCustomizableText, CBCustomizableText cBCustomizableText2, CBStyleableCTA cBStyleableCTA, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAnalytics, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : cBCustomizableText, (i & 64) != 0 ? null : cBCustomizableText2, (i & 128) != 0 ? null : cBStyleableCTA);
    }
}
