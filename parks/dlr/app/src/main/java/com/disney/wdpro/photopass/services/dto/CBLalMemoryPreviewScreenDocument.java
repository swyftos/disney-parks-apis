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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLalMemoryPreviewScreenDocument;", "Ljava/io/Serializable;", "primaryCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "secondaryCTA", "toolbarTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getPrimaryCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getSecondaryCTA", "getToolbarTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLalMemoryPreviewScreenDocument implements Serializable {

    @Nullable
    private final CBCta primaryCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBCta secondaryCTA;

    @Nullable
    private final CBText toolbarTitle;

    @JsonCreator
    public CBLalMemoryPreviewScreenDocument() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBLalMemoryPreviewScreenDocument copy$default(CBLalMemoryPreviewScreenDocument cBLalMemoryPreviewScreenDocument, CBCta cBCta, CBAnalytics cBAnalytics, CBCta cBCta2, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBCta = cBLalMemoryPreviewScreenDocument.primaryCTA;
        }
        if ((i & 2) != 0) {
            cBAnalytics = cBLalMemoryPreviewScreenDocument.screenAnalytics;
        }
        if ((i & 4) != 0) {
            cBCta2 = cBLalMemoryPreviewScreenDocument.secondaryCTA;
        }
        if ((i & 8) != 0) {
            cBText = cBLalMemoryPreviewScreenDocument.toolbarTitle;
        }
        return cBLalMemoryPreviewScreenDocument.copy(cBCta, cBAnalytics, cBCta2, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getToolbarTitle() {
        return this.toolbarTitle;
    }

    @NotNull
    public final CBLalMemoryPreviewScreenDocument copy(@JsonProperty("primaryCTA") @Nullable CBCta primaryCTA, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("secondaryCTA") @Nullable CBCta secondaryCTA, @JsonProperty("toolbarTitle") @Nullable CBText toolbarTitle) {
        return new CBLalMemoryPreviewScreenDocument(primaryCTA, screenAnalytics, secondaryCTA, toolbarTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLalMemoryPreviewScreenDocument)) {
            return false;
        }
        CBLalMemoryPreviewScreenDocument cBLalMemoryPreviewScreenDocument = (CBLalMemoryPreviewScreenDocument) other;
        return Intrinsics.areEqual(this.primaryCTA, cBLalMemoryPreviewScreenDocument.primaryCTA) && Intrinsics.areEqual(this.screenAnalytics, cBLalMemoryPreviewScreenDocument.screenAnalytics) && Intrinsics.areEqual(this.secondaryCTA, cBLalMemoryPreviewScreenDocument.secondaryCTA) && Intrinsics.areEqual(this.toolbarTitle, cBLalMemoryPreviewScreenDocument.toolbarTitle);
    }

    @Nullable
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBCta getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final CBText getToolbarTitle() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        CBCta cBCta = this.primaryCTA;
        int iHashCode = (cBCta == null ? 0 : cBCta.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode2 = (iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBCta cBCta2 = this.secondaryCTA;
        int iHashCode3 = (iHashCode2 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBText cBText = this.toolbarTitle;
        return iHashCode3 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLalMemoryPreviewScreenDocument(primaryCTA=" + this.primaryCTA + ", screenAnalytics=" + this.screenAnalytics + ", secondaryCTA=" + this.secondaryCTA + ", toolbarTitle=" + this.toolbarTitle + ")";
    }

    @JsonCreator
    public CBLalMemoryPreviewScreenDocument(@JsonProperty("primaryCTA") @Nullable CBCta cBCta, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("secondaryCTA") @Nullable CBCta cBCta2, @JsonProperty("toolbarTitle") @Nullable CBText cBText) {
        this.primaryCTA = cBCta;
        this.screenAnalytics = cBAnalytics;
        this.secondaryCTA = cBCta2;
        this.toolbarTitle = cBText;
    }

    public /* synthetic */ CBLalMemoryPreviewScreenDocument(CBCta cBCta, CBAnalytics cBAnalytics, CBCta cBCta2, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBCta, (i & 2) != 0 ? null : cBAnalytics, (i & 4) != 0 ? null : cBCta2, (i & 8) != 0 ? null : cBText);
    }
}
