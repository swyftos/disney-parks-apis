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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDocument;", "Ljava/io/Serializable;", "backCTA", "Lcom/disney/wdpro/photopass/services/dto/CBBackCtA;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDescription;", "primaryCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBBackCtA;Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDescription;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getBackCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBBackCtA;", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBRestrictionsDescription;", "getPrimaryCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBRestrictionsDocument implements Serializable {

    @Nullable
    private final CBBackCtA backCTA;

    @Nullable
    private final CBRestrictionsDescription description;

    @Nullable
    private final CBCta primaryCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @JsonCreator
    public CBRestrictionsDocument() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBRestrictionsDocument copy$default(CBRestrictionsDocument cBRestrictionsDocument, CBBackCtA cBBackCtA, CBRestrictionsDescription cBRestrictionsDescription, CBCta cBCta, CBAnalytics cBAnalytics, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBBackCtA = cBRestrictionsDocument.backCTA;
        }
        if ((i & 2) != 0) {
            cBRestrictionsDescription = cBRestrictionsDocument.description;
        }
        if ((i & 4) != 0) {
            cBCta = cBRestrictionsDocument.primaryCTA;
        }
        if ((i & 8) != 0) {
            cBAnalytics = cBRestrictionsDocument.screenAnalytics;
        }
        if ((i & 16) != 0) {
            cBText = cBRestrictionsDocument.screenTitle;
        }
        CBText cBText2 = cBText;
        CBCta cBCta2 = cBCta;
        return cBRestrictionsDocument.copy(cBBackCtA, cBRestrictionsDescription, cBCta2, cBAnalytics, cBText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBBackCtA getBackCTA() {
        return this.backCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBRestrictionsDescription getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final CBRestrictionsDocument copy(@JsonProperty("backCTA") @Nullable CBBackCtA backCTA, @JsonProperty("description") @Nullable CBRestrictionsDescription description, @JsonProperty("primaryCTA") @Nullable CBCta primaryCTA, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle) {
        return new CBRestrictionsDocument(backCTA, description, primaryCTA, screenAnalytics, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBRestrictionsDocument)) {
            return false;
        }
        CBRestrictionsDocument cBRestrictionsDocument = (CBRestrictionsDocument) other;
        return Intrinsics.areEqual(this.backCTA, cBRestrictionsDocument.backCTA) && Intrinsics.areEqual(this.description, cBRestrictionsDocument.description) && Intrinsics.areEqual(this.primaryCTA, cBRestrictionsDocument.primaryCTA) && Intrinsics.areEqual(this.screenAnalytics, cBRestrictionsDocument.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBRestrictionsDocument.screenTitle);
    }

    @Nullable
    public final CBBackCtA getBackCTA() {
        return this.backCTA;
    }

    @Nullable
    public final CBRestrictionsDescription getDescription() {
        return this.description;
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
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        CBBackCtA cBBackCtA = this.backCTA;
        int iHashCode = (cBBackCtA == null ? 0 : cBBackCtA.hashCode()) * 31;
        CBRestrictionsDescription cBRestrictionsDescription = this.description;
        int iHashCode2 = (iHashCode + (cBRestrictionsDescription == null ? 0 : cBRestrictionsDescription.hashCode())) * 31;
        CBCta cBCta = this.primaryCTA;
        int iHashCode3 = (iHashCode2 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode4 = (iHashCode3 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText = this.screenTitle;
        return iHashCode4 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBRestrictionsDocument(backCTA=" + this.backCTA + ", description=" + this.description + ", primaryCTA=" + this.primaryCTA + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ")";
    }

    @JsonCreator
    public CBRestrictionsDocument(@JsonProperty("backCTA") @Nullable CBBackCtA cBBackCtA, @JsonProperty("description") @Nullable CBRestrictionsDescription cBRestrictionsDescription, @JsonProperty("primaryCTA") @Nullable CBCta cBCta, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText) {
        this.backCTA = cBBackCtA;
        this.description = cBRestrictionsDescription;
        this.primaryCTA = cBCta;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText;
    }

    public /* synthetic */ CBRestrictionsDocument(CBBackCtA cBBackCtA, CBRestrictionsDescription cBRestrictionsDescription, CBCta cBCta, CBAnalytics cBAnalytics, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBBackCtA, (i & 2) != 0 ? null : cBRestrictionsDescription, (i & 4) != 0 ? null : cBCta, (i & 8) != 0 ? null : cBAnalytics, (i & 16) != 0 ? null : cBText);
    }
}
