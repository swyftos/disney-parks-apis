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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBConsentScreenDocument;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "body", "leaveLegacyCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "termsCTA", "toolbarTitle", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getBody", "getLeaveLegacyCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getTermsCTA", "getToolbarTitle", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBConsentScreenDocument implements Serializable {

    @Nullable
    private final CBText body;

    @Nullable
    private final CBCta leaveLegacyCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBCta termsCTA;

    @Nullable
    private final CBText title;

    @Nullable
    private final CBText toolbarTitle;

    @JsonCreator
    public CBConsentScreenDocument() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBConsentScreenDocument copy$default(CBConsentScreenDocument cBConsentScreenDocument, CBText cBText, CBText cBText2, CBCta cBCta, CBCta cBCta2, CBText cBText3, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBConsentScreenDocument.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBConsentScreenDocument.body;
        }
        if ((i & 4) != 0) {
            cBCta = cBConsentScreenDocument.leaveLegacyCTA;
        }
        if ((i & 8) != 0) {
            cBCta2 = cBConsentScreenDocument.termsCTA;
        }
        if ((i & 16) != 0) {
            cBText3 = cBConsentScreenDocument.toolbarTitle;
        }
        if ((i & 32) != 0) {
            cBAnalytics = cBConsentScreenDocument.screenAnalytics;
        }
        CBText cBText4 = cBText3;
        CBAnalytics cBAnalytics2 = cBAnalytics;
        return cBConsentScreenDocument.copy(cBText, cBText2, cBCta, cBCta2, cBText4, cBAnalytics2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getLeaveLegacyCTA() {
        return this.leaveLegacyCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getTermsCTA() {
        return this.termsCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getToolbarTitle() {
        return this.toolbarTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    public final CBConsentScreenDocument copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("body") @Nullable CBText body, @JsonProperty("leaveLegacyCTA") @Nullable CBCta leaveLegacyCTA, @JsonProperty("termsCTA") @Nullable CBCta termsCTA, @JsonProperty("toolbarTitle") @Nullable CBText toolbarTitle, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics) {
        return new CBConsentScreenDocument(title, body, leaveLegacyCTA, termsCTA, toolbarTitle, screenAnalytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBConsentScreenDocument)) {
            return false;
        }
        CBConsentScreenDocument cBConsentScreenDocument = (CBConsentScreenDocument) other;
        return Intrinsics.areEqual(this.title, cBConsentScreenDocument.title) && Intrinsics.areEqual(this.body, cBConsentScreenDocument.body) && Intrinsics.areEqual(this.leaveLegacyCTA, cBConsentScreenDocument.leaveLegacyCTA) && Intrinsics.areEqual(this.termsCTA, cBConsentScreenDocument.termsCTA) && Intrinsics.areEqual(this.toolbarTitle, cBConsentScreenDocument.toolbarTitle) && Intrinsics.areEqual(this.screenAnalytics, cBConsentScreenDocument.screenAnalytics);
    }

    @Nullable
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    public final CBCta getLeaveLegacyCTA() {
        return this.leaveLegacyCTA;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBCta getTermsCTA() {
        return this.termsCTA;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final CBText getToolbarTitle() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.body;
        int iHashCode2 = (iHashCode + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBCta cBCta = this.leaveLegacyCTA;
        int iHashCode3 = (iHashCode2 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.termsCTA;
        int iHashCode4 = (iHashCode3 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBText cBText3 = this.toolbarTitle;
        int iHashCode5 = (iHashCode4 + (cBText3 == null ? 0 : cBText3.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        return iHashCode5 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBConsentScreenDocument(title=" + this.title + ", body=" + this.body + ", leaveLegacyCTA=" + this.leaveLegacyCTA + ", termsCTA=" + this.termsCTA + ", toolbarTitle=" + this.toolbarTitle + ", screenAnalytics=" + this.screenAnalytics + ")";
    }

    @JsonCreator
    public CBConsentScreenDocument(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("body") @Nullable CBText cBText2, @JsonProperty("leaveLegacyCTA") @Nullable CBCta cBCta, @JsonProperty("termsCTA") @Nullable CBCta cBCta2, @JsonProperty("toolbarTitle") @Nullable CBText cBText3, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics) {
        this.title = cBText;
        this.body = cBText2;
        this.leaveLegacyCTA = cBCta;
        this.termsCTA = cBCta2;
        this.toolbarTitle = cBText3;
        this.screenAnalytics = cBAnalytics;
    }

    public /* synthetic */ CBConsentScreenDocument(CBText cBText, CBText cBText2, CBCta cBCta, CBCta cBCta2, CBText cBText3, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBCta, (i & 8) != 0 ? null : cBCta2, (i & 16) != 0 ? null : cBText3, (i & 32) != 0 ? null : cBAnalytics);
    }
}
