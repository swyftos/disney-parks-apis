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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0099\u0001\u00100\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00069"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBAssets;", "Ljava/io/Serializable;", "amex", "Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;", "diners", "discover", "disneyVisa", "jcb", "mastercard", "orderConfirmationImage", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "processingPayment", "Lcom/disney/wdpro/photopass/services/dto/CBProcessing;", "union", "visa", "visaSponsoredCard", "warning", "Lcom/disney/wdpro/photopass/services/dto/CBWarning;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBProcessing;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;Lcom/disney/wdpro/photopass/services/dto/CBWarning;)V", "getAmex", "()Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;", "getDiners", "getDiscover", "getDisneyVisa", "getJcb", "getMastercard", "getOrderConfirmationImage", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getProcessingPayment", "()Lcom/disney/wdpro/photopass/services/dto/CBProcessing;", "getUnion", "getVisa", "getVisaSponsoredCard", "getWarning", "()Lcom/disney/wdpro/photopass/services/dto/CBWarning;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBAssets implements Serializable {

    @Nullable
    private final CBMediaWithText amex;

    @Nullable
    private final CBMediaWithText diners;

    @Nullable
    private final CBMediaWithText discover;

    @Nullable
    private final CBMediaWithText disneyVisa;

    @Nullable
    private final CBMediaWithText jcb;

    @Nullable
    private final CBMediaWithText mastercard;

    @Nullable
    private final CBMedia orderConfirmationImage;

    @Nullable
    private final CBProcessing processingPayment;

    @Nullable
    private final CBMediaWithText union;

    @Nullable
    private final CBMediaWithText visa;

    @Nullable
    private final CBMediaWithText visaSponsoredCard;

    @Nullable
    private final CBWarning warning;

    @JsonCreator
    public CBAssets() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ CBAssets copy$default(CBAssets cBAssets, CBMediaWithText cBMediaWithText, CBMediaWithText cBMediaWithText2, CBMediaWithText cBMediaWithText3, CBMediaWithText cBMediaWithText4, CBMediaWithText cBMediaWithText5, CBMediaWithText cBMediaWithText6, CBMedia cBMedia, CBProcessing cBProcessing, CBMediaWithText cBMediaWithText7, CBMediaWithText cBMediaWithText8, CBMediaWithText cBMediaWithText9, CBWarning cBWarning, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMediaWithText = cBAssets.amex;
        }
        if ((i & 2) != 0) {
            cBMediaWithText2 = cBAssets.diners;
        }
        if ((i & 4) != 0) {
            cBMediaWithText3 = cBAssets.discover;
        }
        if ((i & 8) != 0) {
            cBMediaWithText4 = cBAssets.disneyVisa;
        }
        if ((i & 16) != 0) {
            cBMediaWithText5 = cBAssets.jcb;
        }
        if ((i & 32) != 0) {
            cBMediaWithText6 = cBAssets.mastercard;
        }
        if ((i & 64) != 0) {
            cBMedia = cBAssets.orderConfirmationImage;
        }
        if ((i & 128) != 0) {
            cBProcessing = cBAssets.processingPayment;
        }
        if ((i & 256) != 0) {
            cBMediaWithText7 = cBAssets.union;
        }
        if ((i & 512) != 0) {
            cBMediaWithText8 = cBAssets.visa;
        }
        if ((i & 1024) != 0) {
            cBMediaWithText9 = cBAssets.visaSponsoredCard;
        }
        if ((i & 2048) != 0) {
            cBWarning = cBAssets.warning;
        }
        CBMediaWithText cBMediaWithText10 = cBMediaWithText9;
        CBWarning cBWarning2 = cBWarning;
        CBMediaWithText cBMediaWithText11 = cBMediaWithText7;
        CBMediaWithText cBMediaWithText12 = cBMediaWithText8;
        CBMedia cBMedia2 = cBMedia;
        CBProcessing cBProcessing2 = cBProcessing;
        CBMediaWithText cBMediaWithText13 = cBMediaWithText5;
        CBMediaWithText cBMediaWithText14 = cBMediaWithText6;
        return cBAssets.copy(cBMediaWithText, cBMediaWithText2, cBMediaWithText3, cBMediaWithText4, cBMediaWithText13, cBMediaWithText14, cBMedia2, cBProcessing2, cBMediaWithText11, cBMediaWithText12, cBMediaWithText10, cBWarning2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMediaWithText getAmex() {
        return this.amex;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CBMediaWithText getVisa() {
        return this.visa;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CBMediaWithText getVisaSponsoredCard() {
        return this.visaSponsoredCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBWarning getWarning() {
        return this.warning;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMediaWithText getDiners() {
        return this.diners;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBMediaWithText getDiscover() {
        return this.discover;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBMediaWithText getDisneyVisa() {
        return this.disneyVisa;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBMediaWithText getJcb() {
        return this.jcb;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBMediaWithText getMastercard() {
        return this.mastercard;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBMedia getOrderConfirmationImage() {
        return this.orderConfirmationImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBProcessing getProcessingPayment() {
        return this.processingPayment;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CBMediaWithText getUnion() {
        return this.union;
    }

    @NotNull
    public final CBAssets copy(@JsonProperty("amex") @Nullable CBMediaWithText amex, @JsonProperty("diners") @Nullable CBMediaWithText diners, @JsonProperty("discover") @Nullable CBMediaWithText discover, @JsonProperty("disneyVisa") @Nullable CBMediaWithText disneyVisa, @JsonProperty("jcb") @Nullable CBMediaWithText jcb, @JsonProperty("mastercard") @Nullable CBMediaWithText mastercard, @JsonProperty("orderConfirmationImage") @Nullable CBMedia orderConfirmationImage, @JsonProperty("processingPayment") @Nullable CBProcessing processingPayment, @JsonProperty("union") @Nullable CBMediaWithText union, @JsonProperty("visa") @Nullable CBMediaWithText visa, @JsonProperty("visaSponsoredCard") @Nullable CBMediaWithText visaSponsoredCard, @JsonProperty("warning") @Nullable CBWarning warning) {
        return new CBAssets(amex, diners, discover, disneyVisa, jcb, mastercard, orderConfirmationImage, processingPayment, union, visa, visaSponsoredCard, warning);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBAssets)) {
            return false;
        }
        CBAssets cBAssets = (CBAssets) other;
        return Intrinsics.areEqual(this.amex, cBAssets.amex) && Intrinsics.areEqual(this.diners, cBAssets.diners) && Intrinsics.areEqual(this.discover, cBAssets.discover) && Intrinsics.areEqual(this.disneyVisa, cBAssets.disneyVisa) && Intrinsics.areEqual(this.jcb, cBAssets.jcb) && Intrinsics.areEqual(this.mastercard, cBAssets.mastercard) && Intrinsics.areEqual(this.orderConfirmationImage, cBAssets.orderConfirmationImage) && Intrinsics.areEqual(this.processingPayment, cBAssets.processingPayment) && Intrinsics.areEqual(this.union, cBAssets.union) && Intrinsics.areEqual(this.visa, cBAssets.visa) && Intrinsics.areEqual(this.visaSponsoredCard, cBAssets.visaSponsoredCard) && Intrinsics.areEqual(this.warning, cBAssets.warning);
    }

    @Nullable
    public final CBMediaWithText getAmex() {
        return this.amex;
    }

    @Nullable
    public final CBMediaWithText getDiners() {
        return this.diners;
    }

    @Nullable
    public final CBMediaWithText getDiscover() {
        return this.discover;
    }

    @Nullable
    public final CBMediaWithText getDisneyVisa() {
        return this.disneyVisa;
    }

    @Nullable
    public final CBMediaWithText getJcb() {
        return this.jcb;
    }

    @Nullable
    public final CBMediaWithText getMastercard() {
        return this.mastercard;
    }

    @Nullable
    public final CBMedia getOrderConfirmationImage() {
        return this.orderConfirmationImage;
    }

    @Nullable
    public final CBProcessing getProcessingPayment() {
        return this.processingPayment;
    }

    @Nullable
    public final CBMediaWithText getUnion() {
        return this.union;
    }

    @Nullable
    public final CBMediaWithText getVisa() {
        return this.visa;
    }

    @Nullable
    public final CBMediaWithText getVisaSponsoredCard() {
        return this.visaSponsoredCard;
    }

    @Nullable
    public final CBWarning getWarning() {
        return this.warning;
    }

    public int hashCode() {
        CBMediaWithText cBMediaWithText = this.amex;
        int iHashCode = (cBMediaWithText == null ? 0 : cBMediaWithText.hashCode()) * 31;
        CBMediaWithText cBMediaWithText2 = this.diners;
        int iHashCode2 = (iHashCode + (cBMediaWithText2 == null ? 0 : cBMediaWithText2.hashCode())) * 31;
        CBMediaWithText cBMediaWithText3 = this.discover;
        int iHashCode3 = (iHashCode2 + (cBMediaWithText3 == null ? 0 : cBMediaWithText3.hashCode())) * 31;
        CBMediaWithText cBMediaWithText4 = this.disneyVisa;
        int iHashCode4 = (iHashCode3 + (cBMediaWithText4 == null ? 0 : cBMediaWithText4.hashCode())) * 31;
        CBMediaWithText cBMediaWithText5 = this.jcb;
        int iHashCode5 = (iHashCode4 + (cBMediaWithText5 == null ? 0 : cBMediaWithText5.hashCode())) * 31;
        CBMediaWithText cBMediaWithText6 = this.mastercard;
        int iHashCode6 = (iHashCode5 + (cBMediaWithText6 == null ? 0 : cBMediaWithText6.hashCode())) * 31;
        CBMedia cBMedia = this.orderConfirmationImage;
        int iHashCode7 = (iHashCode6 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBProcessing cBProcessing = this.processingPayment;
        int iHashCode8 = (iHashCode7 + (cBProcessing == null ? 0 : cBProcessing.hashCode())) * 31;
        CBMediaWithText cBMediaWithText7 = this.union;
        int iHashCode9 = (iHashCode8 + (cBMediaWithText7 == null ? 0 : cBMediaWithText7.hashCode())) * 31;
        CBMediaWithText cBMediaWithText8 = this.visa;
        int iHashCode10 = (iHashCode9 + (cBMediaWithText8 == null ? 0 : cBMediaWithText8.hashCode())) * 31;
        CBMediaWithText cBMediaWithText9 = this.visaSponsoredCard;
        int iHashCode11 = (iHashCode10 + (cBMediaWithText9 == null ? 0 : cBMediaWithText9.hashCode())) * 31;
        CBWarning cBWarning = this.warning;
        return iHashCode11 + (cBWarning != null ? cBWarning.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBAssets(amex=" + this.amex + ", diners=" + this.diners + ", discover=" + this.discover + ", disneyVisa=" + this.disneyVisa + ", jcb=" + this.jcb + ", mastercard=" + this.mastercard + ", orderConfirmationImage=" + this.orderConfirmationImage + ", processingPayment=" + this.processingPayment + ", union=" + this.union + ", visa=" + this.visa + ", visaSponsoredCard=" + this.visaSponsoredCard + ", warning=" + this.warning + ")";
    }

    @JsonCreator
    public CBAssets(@JsonProperty("amex") @Nullable CBMediaWithText cBMediaWithText, @JsonProperty("diners") @Nullable CBMediaWithText cBMediaWithText2, @JsonProperty("discover") @Nullable CBMediaWithText cBMediaWithText3, @JsonProperty("disneyVisa") @Nullable CBMediaWithText cBMediaWithText4, @JsonProperty("jcb") @Nullable CBMediaWithText cBMediaWithText5, @JsonProperty("mastercard") @Nullable CBMediaWithText cBMediaWithText6, @JsonProperty("orderConfirmationImage") @Nullable CBMedia cBMedia, @JsonProperty("processingPayment") @Nullable CBProcessing cBProcessing, @JsonProperty("union") @Nullable CBMediaWithText cBMediaWithText7, @JsonProperty("visa") @Nullable CBMediaWithText cBMediaWithText8, @JsonProperty("visaSponsoredCard") @Nullable CBMediaWithText cBMediaWithText9, @JsonProperty("warning") @Nullable CBWarning cBWarning) {
        this.amex = cBMediaWithText;
        this.diners = cBMediaWithText2;
        this.discover = cBMediaWithText3;
        this.disneyVisa = cBMediaWithText4;
        this.jcb = cBMediaWithText5;
        this.mastercard = cBMediaWithText6;
        this.orderConfirmationImage = cBMedia;
        this.processingPayment = cBProcessing;
        this.union = cBMediaWithText7;
        this.visa = cBMediaWithText8;
        this.visaSponsoredCard = cBMediaWithText9;
        this.warning = cBWarning;
    }

    public /* synthetic */ CBAssets(CBMediaWithText cBMediaWithText, CBMediaWithText cBMediaWithText2, CBMediaWithText cBMediaWithText3, CBMediaWithText cBMediaWithText4, CBMediaWithText cBMediaWithText5, CBMediaWithText cBMediaWithText6, CBMedia cBMedia, CBProcessing cBProcessing, CBMediaWithText cBMediaWithText7, CBMediaWithText cBMediaWithText8, CBMediaWithText cBMediaWithText9, CBWarning cBWarning, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMediaWithText, (i & 2) != 0 ? null : cBMediaWithText2, (i & 4) != 0 ? null : cBMediaWithText3, (i & 8) != 0 ? null : cBMediaWithText4, (i & 16) != 0 ? null : cBMediaWithText5, (i & 32) != 0 ? null : cBMediaWithText6, (i & 64) != 0 ? null : cBMedia, (i & 128) != 0 ? null : cBProcessing, (i & 256) != 0 ? null : cBMediaWithText7, (i & 512) != 0 ? null : cBMediaWithText8, (i & 1024) != 0 ? null : cBMediaWithText9, (i & 2048) != 0 ? null : cBWarning);
    }
}
