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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLalShareCode;", "Ljava/io/Serializable;", "QRCodeImage", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "shareCodeCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "subtitle", "underQRCodeText", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getQRCodeImage", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getShareCodeCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getSubtitle", "getUnderQRCodeText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLalShareCode implements Serializable {

    @Nullable
    private final CBMedia QRCodeImage;

    @Nullable
    private final CBCta shareCodeCTA;

    @Nullable
    private final CBText subtitle;

    @Nullable
    private final CBText title;

    @Nullable
    private final CBText underQRCodeText;

    @JsonCreator
    public CBLalShareCode() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBLalShareCode copy$default(CBLalShareCode cBLalShareCode, CBMedia cBMedia, CBCta cBCta, CBText cBText, CBText cBText2, CBText cBText3, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBLalShareCode.QRCodeImage;
        }
        if ((i & 2) != 0) {
            cBCta = cBLalShareCode.shareCodeCTA;
        }
        if ((i & 4) != 0) {
            cBText = cBLalShareCode.title;
        }
        if ((i & 8) != 0) {
            cBText2 = cBLalShareCode.subtitle;
        }
        if ((i & 16) != 0) {
            cBText3 = cBLalShareCode.underQRCodeText;
        }
        CBText cBText4 = cBText3;
        CBText cBText5 = cBText;
        return cBLalShareCode.copy(cBMedia, cBCta, cBText5, cBText2, cBText4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getQRCodeImage() {
        return this.QRCodeImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBCta getShareCodeCTA() {
        return this.shareCodeCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getUnderQRCodeText() {
        return this.underQRCodeText;
    }

    @NotNull
    public final CBLalShareCode copy(@JsonProperty("QRCodeImage") @Nullable CBMedia QRCodeImage, @JsonProperty("shareCodeCTA") @Nullable CBCta shareCodeCTA, @JsonProperty("title") @Nullable CBText title, @JsonProperty("subtitle") @Nullable CBText subtitle, @JsonProperty("underQRCodeText") @Nullable CBText underQRCodeText) {
        return new CBLalShareCode(QRCodeImage, shareCodeCTA, title, subtitle, underQRCodeText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLalShareCode)) {
            return false;
        }
        CBLalShareCode cBLalShareCode = (CBLalShareCode) other;
        return Intrinsics.areEqual(this.QRCodeImage, cBLalShareCode.QRCodeImage) && Intrinsics.areEqual(this.shareCodeCTA, cBLalShareCode.shareCodeCTA) && Intrinsics.areEqual(this.title, cBLalShareCode.title) && Intrinsics.areEqual(this.subtitle, cBLalShareCode.subtitle) && Intrinsics.areEqual(this.underQRCodeText, cBLalShareCode.underQRCodeText);
    }

    @Nullable
    public final CBMedia getQRCodeImage() {
        return this.QRCodeImage;
    }

    @Nullable
    public final CBCta getShareCodeCTA() {
        return this.shareCodeCTA;
    }

    @Nullable
    public final CBText getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final CBText getUnderQRCodeText() {
        return this.underQRCodeText;
    }

    public int hashCode() {
        CBMedia cBMedia = this.QRCodeImage;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBCta cBCta = this.shareCodeCTA;
        int iHashCode2 = (iHashCode + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBText cBText = this.title;
        int iHashCode3 = (iHashCode2 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBText cBText2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBText cBText3 = this.underQRCodeText;
        return iHashCode4 + (cBText3 != null ? cBText3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLalShareCode(QRCodeImage=" + this.QRCodeImage + ", shareCodeCTA=" + this.shareCodeCTA + ", title=" + this.title + ", subtitle=" + this.subtitle + ", underQRCodeText=" + this.underQRCodeText + ")";
    }

    @JsonCreator
    public CBLalShareCode(@JsonProperty("QRCodeImage") @Nullable CBMedia cBMedia, @JsonProperty("shareCodeCTA") @Nullable CBCta cBCta, @JsonProperty("title") @Nullable CBText cBText, @JsonProperty("subtitle") @Nullable CBText cBText2, @JsonProperty("underQRCodeText") @Nullable CBText cBText3) {
        this.QRCodeImage = cBMedia;
        this.shareCodeCTA = cBCta;
        this.title = cBText;
        this.subtitle = cBText2;
        this.underQRCodeText = cBText3;
    }

    public /* synthetic */ CBLalShareCode(CBMedia cBMedia, CBCta cBCta, CBText cBText, CBText cBText2, CBText cBText3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBCta, (i & 4) != 0 ? null : cBText, (i & 8) != 0 ? null : cBText2, (i & 16) != 0 ? null : cBText3);
    }
}
