package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0087\u0001\u0010/\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBInfoScreenDocument;", "Ljava/io/Serializable;", "heroMedia", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "purchaseDescription", "storyCards", "", "Lcom/disney/wdpro/photopass/services/dto/CBStoryCard;", "exploreLegacyCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "leaveLegacyCTA", "memoryDeleted", "Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "purchaseLegacyCTA", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getHeroMedia", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescription", "getPurchaseDescription", "getStoryCards", "()Ljava/util/List;", "getExploreLegacyCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getLeaveLegacyCTA", "getMemoryDeleted", "()Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "getPurchaseLegacyCTA", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBInfoScreenDocument implements Serializable {

    @Nullable
    private final CBText description;

    @Nullable
    private final CBCta exploreLegacyCTA;

    @Nullable
    private final CBMedia heroMedia;

    @Nullable
    private final CBCta leaveLegacyCTA;

    @Nullable
    private final CBAutomatedModal memoryDeleted;

    @Nullable
    private final CBText purchaseDescription;

    @Nullable
    private final CBCta purchaseLegacyCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final List<CBStoryCard> storyCards;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBInfoScreenDocument() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBInfoScreenDocument copy$default(CBInfoScreenDocument cBInfoScreenDocument, CBMedia cBMedia, CBText cBText, CBText cBText2, CBText cBText3, List list, CBCta cBCta, CBCta cBCta2, CBAutomatedModal cBAutomatedModal, CBCta cBCta3, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBInfoScreenDocument.heroMedia;
        }
        if ((i & 2) != 0) {
            cBText = cBInfoScreenDocument.title;
        }
        if ((i & 4) != 0) {
            cBText2 = cBInfoScreenDocument.description;
        }
        if ((i & 8) != 0) {
            cBText3 = cBInfoScreenDocument.purchaseDescription;
        }
        if ((i & 16) != 0) {
            list = cBInfoScreenDocument.storyCards;
        }
        if ((i & 32) != 0) {
            cBCta = cBInfoScreenDocument.exploreLegacyCTA;
        }
        if ((i & 64) != 0) {
            cBCta2 = cBInfoScreenDocument.leaveLegacyCTA;
        }
        if ((i & 128) != 0) {
            cBAutomatedModal = cBInfoScreenDocument.memoryDeleted;
        }
        if ((i & 256) != 0) {
            cBCta3 = cBInfoScreenDocument.purchaseLegacyCTA;
        }
        if ((i & 512) != 0) {
            cBAnalytics = cBInfoScreenDocument.screenAnalytics;
        }
        CBCta cBCta4 = cBCta3;
        CBAnalytics cBAnalytics2 = cBAnalytics;
        CBCta cBCta5 = cBCta2;
        CBAutomatedModal cBAutomatedModal2 = cBAutomatedModal;
        List list2 = list;
        CBCta cBCta6 = cBCta;
        return cBInfoScreenDocument.copy(cBMedia, cBText, cBText2, cBText3, list2, cBCta6, cBCta5, cBAutomatedModal2, cBCta4, cBAnalytics2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getHeroMedia() {
        return this.heroMedia;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getPurchaseDescription() {
        return this.purchaseDescription;
    }

    @Nullable
    public final List<CBStoryCard> component5() {
        return this.storyCards;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBCta getExploreLegacyCTA() {
        return this.exploreLegacyCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBCta getLeaveLegacyCTA() {
        return this.leaveLegacyCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBAutomatedModal getMemoryDeleted() {
        return this.memoryDeleted;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CBCta getPurchaseLegacyCTA() {
        return this.purchaseLegacyCTA;
    }

    @NotNull
    public final CBInfoScreenDocument copy(@JsonProperty("heroMedia") @Nullable CBMedia heroMedia, @JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBText description, @JsonProperty("purchaseDescription") @Nullable CBText purchaseDescription, @JsonProperty("storyCards") @Nullable List<CBStoryCard> storyCards, @JsonProperty("exploreLegacyCTA") @Nullable CBCta exploreLegacyCTA, @JsonProperty("leaveLegacyCTA") @Nullable CBCta leaveLegacyCTA, @JsonProperty("memoryDeleted") @Nullable CBAutomatedModal memoryDeleted, @JsonProperty("purchaseLegacyCTA") @Nullable CBCta purchaseLegacyCTA, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics) {
        return new CBInfoScreenDocument(heroMedia, title, description, purchaseDescription, storyCards, exploreLegacyCTA, leaveLegacyCTA, memoryDeleted, purchaseLegacyCTA, screenAnalytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBInfoScreenDocument)) {
            return false;
        }
        CBInfoScreenDocument cBInfoScreenDocument = (CBInfoScreenDocument) other;
        return Intrinsics.areEqual(this.heroMedia, cBInfoScreenDocument.heroMedia) && Intrinsics.areEqual(this.title, cBInfoScreenDocument.title) && Intrinsics.areEqual(this.description, cBInfoScreenDocument.description) && Intrinsics.areEqual(this.purchaseDescription, cBInfoScreenDocument.purchaseDescription) && Intrinsics.areEqual(this.storyCards, cBInfoScreenDocument.storyCards) && Intrinsics.areEqual(this.exploreLegacyCTA, cBInfoScreenDocument.exploreLegacyCTA) && Intrinsics.areEqual(this.leaveLegacyCTA, cBInfoScreenDocument.leaveLegacyCTA) && Intrinsics.areEqual(this.memoryDeleted, cBInfoScreenDocument.memoryDeleted) && Intrinsics.areEqual(this.purchaseLegacyCTA, cBInfoScreenDocument.purchaseLegacyCTA) && Intrinsics.areEqual(this.screenAnalytics, cBInfoScreenDocument.screenAnalytics);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBCta getExploreLegacyCTA() {
        return this.exploreLegacyCTA;
    }

    @Nullable
    public final CBMedia getHeroMedia() {
        return this.heroMedia;
    }

    @Nullable
    public final CBCta getLeaveLegacyCTA() {
        return this.leaveLegacyCTA;
    }

    @Nullable
    public final CBAutomatedModal getMemoryDeleted() {
        return this.memoryDeleted;
    }

    @Nullable
    public final CBText getPurchaseDescription() {
        return this.purchaseDescription;
    }

    @Nullable
    public final CBCta getPurchaseLegacyCTA() {
        return this.purchaseLegacyCTA;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final List<CBStoryCard> getStoryCards() {
        return this.storyCards;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBMedia cBMedia = this.heroMedia;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBText cBText = this.title;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBText cBText2 = this.description;
        int iHashCode3 = (iHashCode2 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBText cBText3 = this.purchaseDescription;
        int iHashCode4 = (iHashCode3 + (cBText3 == null ? 0 : cBText3.hashCode())) * 31;
        List<CBStoryCard> list = this.storyCards;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        CBCta cBCta = this.exploreLegacyCTA;
        int iHashCode6 = (iHashCode5 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.leaveLegacyCTA;
        int iHashCode7 = (iHashCode6 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBAutomatedModal cBAutomatedModal = this.memoryDeleted;
        int iHashCode8 = (iHashCode7 + (cBAutomatedModal == null ? 0 : cBAutomatedModal.hashCode())) * 31;
        CBCta cBCta3 = this.purchaseLegacyCTA;
        int iHashCode9 = (iHashCode8 + (cBCta3 == null ? 0 : cBCta3.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        return iHashCode9 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBInfoScreenDocument(heroMedia=" + this.heroMedia + ", title=" + this.title + ", description=" + this.description + ", purchaseDescription=" + this.purchaseDescription + ", storyCards=" + this.storyCards + ", exploreLegacyCTA=" + this.exploreLegacyCTA + ", leaveLegacyCTA=" + this.leaveLegacyCTA + ", memoryDeleted=" + this.memoryDeleted + ", purchaseLegacyCTA=" + this.purchaseLegacyCTA + ", screenAnalytics=" + this.screenAnalytics + ")";
    }

    @JsonCreator
    public CBInfoScreenDocument(@JsonProperty("heroMedia") @Nullable CBMedia cBMedia, @JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("purchaseDescription") @Nullable CBText cBText3, @JsonProperty("storyCards") @Nullable List<CBStoryCard> list, @JsonProperty("exploreLegacyCTA") @Nullable CBCta cBCta, @JsonProperty("leaveLegacyCTA") @Nullable CBCta cBCta2, @JsonProperty("memoryDeleted") @Nullable CBAutomatedModal cBAutomatedModal, @JsonProperty("purchaseLegacyCTA") @Nullable CBCta cBCta3, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics) {
        this.heroMedia = cBMedia;
        this.title = cBText;
        this.description = cBText2;
        this.purchaseDescription = cBText3;
        this.storyCards = list;
        this.exploreLegacyCTA = cBCta;
        this.leaveLegacyCTA = cBCta2;
        this.memoryDeleted = cBAutomatedModal;
        this.purchaseLegacyCTA = cBCta3;
        this.screenAnalytics = cBAnalytics;
    }

    public /* synthetic */ CBInfoScreenDocument(CBMedia cBMedia, CBText cBText, CBText cBText2, CBText cBText3, List list, CBCta cBCta, CBCta cBCta2, CBAutomatedModal cBAutomatedModal, CBCta cBCta3, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBText2, (i & 8) != 0 ? null : cBText3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : cBCta, (i & 64) != 0 ? null : cBCta2, (i & 128) != 0 ? null : cBAutomatedModal, (i & 256) != 0 ? null : cBCta3, (i & 512) != 0 ? null : cBAnalytics);
    }
}
