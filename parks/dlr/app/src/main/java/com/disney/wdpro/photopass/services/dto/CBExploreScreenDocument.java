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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBExploreScreenDocument;", "Ljava/io/Serializable;", "closeCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCloseCta;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "disclosureText", "Lcom/disney/wdpro/photopass/services/dto/CBDisclosureText;", "primaryCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBCloseCta;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBDisclosureText;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getCloseCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCloseCta;", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDisclosureText", "()Lcom/disney/wdpro/photopass/services/dto/CBDisclosureText;", "getPrimaryCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBExploreScreenDocument implements Serializable {

    @Nullable
    private final CBCloseCta closeCTA;

    @Nullable
    private final CBText description;

    @Nullable
    private final CBDisclosureText disclosureText;

    @Nullable
    private final CBCta primaryCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @JsonCreator
    public CBExploreScreenDocument() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBExploreScreenDocument copy$default(CBExploreScreenDocument cBExploreScreenDocument, CBCloseCta cBCloseCta, CBText cBText, CBDisclosureText cBDisclosureText, CBCta cBCta, CBAnalytics cBAnalytics, CBText cBText2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBCloseCta = cBExploreScreenDocument.closeCTA;
        }
        if ((i & 2) != 0) {
            cBText = cBExploreScreenDocument.description;
        }
        if ((i & 4) != 0) {
            cBDisclosureText = cBExploreScreenDocument.disclosureText;
        }
        if ((i & 8) != 0) {
            cBCta = cBExploreScreenDocument.primaryCTA;
        }
        if ((i & 16) != 0) {
            cBAnalytics = cBExploreScreenDocument.screenAnalytics;
        }
        if ((i & 32) != 0) {
            cBText2 = cBExploreScreenDocument.screenTitle;
        }
        CBAnalytics cBAnalytics2 = cBAnalytics;
        CBText cBText3 = cBText2;
        return cBExploreScreenDocument.copy(cBCloseCta, cBText, cBDisclosureText, cBCta, cBAnalytics2, cBText3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBCloseCta getCloseCTA() {
        return this.closeCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBDisclosureText getDisclosureText() {
        return this.disclosureText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final CBExploreScreenDocument copy(@JsonProperty("closeCTA") @Nullable CBCloseCta closeCTA, @JsonProperty("description") @Nullable CBText description, @JsonProperty("disclosureText") @Nullable CBDisclosureText disclosureText, @JsonProperty("primaryCTA") @Nullable CBCta primaryCTA, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle) {
        return new CBExploreScreenDocument(closeCTA, description, disclosureText, primaryCTA, screenAnalytics, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBExploreScreenDocument)) {
            return false;
        }
        CBExploreScreenDocument cBExploreScreenDocument = (CBExploreScreenDocument) other;
        return Intrinsics.areEqual(this.closeCTA, cBExploreScreenDocument.closeCTA) && Intrinsics.areEqual(this.description, cBExploreScreenDocument.description) && Intrinsics.areEqual(this.disclosureText, cBExploreScreenDocument.disclosureText) && Intrinsics.areEqual(this.primaryCTA, cBExploreScreenDocument.primaryCTA) && Intrinsics.areEqual(this.screenAnalytics, cBExploreScreenDocument.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBExploreScreenDocument.screenTitle);
    }

    @Nullable
    public final CBCloseCta getCloseCTA() {
        return this.closeCTA;
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBDisclosureText getDisclosureText() {
        return this.disclosureText;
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
        CBCloseCta cBCloseCta = this.closeCTA;
        int iHashCode = (cBCloseCta == null ? 0 : cBCloseCta.hashCode()) * 31;
        CBText cBText = this.description;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBDisclosureText cBDisclosureText = this.disclosureText;
        int iHashCode3 = (iHashCode2 + (cBDisclosureText == null ? 0 : cBDisclosureText.hashCode())) * 31;
        CBCta cBCta = this.primaryCTA;
        int iHashCode4 = (iHashCode3 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode5 = (iHashCode4 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText2 = this.screenTitle;
        return iHashCode5 + (cBText2 != null ? cBText2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBExploreScreenDocument(closeCTA=" + this.closeCTA + ", description=" + this.description + ", disclosureText=" + this.disclosureText + ", primaryCTA=" + this.primaryCTA + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ")";
    }

    @JsonCreator
    public CBExploreScreenDocument(@JsonProperty("closeCTA") @Nullable CBCloseCta cBCloseCta, @JsonProperty("description") @Nullable CBText cBText, @JsonProperty("disclosureText") @Nullable CBDisclosureText cBDisclosureText, @JsonProperty("primaryCTA") @Nullable CBCta cBCta, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText2) {
        this.closeCTA = cBCloseCta;
        this.description = cBText;
        this.disclosureText = cBDisclosureText;
        this.primaryCTA = cBCta;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText2;
    }

    public /* synthetic */ CBExploreScreenDocument(CBCloseCta cBCloseCta, CBText cBText, CBDisclosureText cBDisclosureText, CBCta cBCta, CBAnalytics cBAnalytics, CBText cBText2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBCloseCta, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBDisclosureText, (i & 8) != 0 ? null : cBCta, (i & 16) != 0 ? null : cBAnalytics, (i & 32) != 0 ? null : cBText2);
    }
}
