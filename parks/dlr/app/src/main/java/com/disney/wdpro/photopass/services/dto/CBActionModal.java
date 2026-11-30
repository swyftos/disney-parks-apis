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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "", "type", "", "body", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "altPrimaryCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "primaryCTA", "secondaryCTA", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getType", "()Ljava/lang/String;", "getBody", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getAltPrimaryCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getPrimaryCTA", "getSecondaryCTA", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBActionModal {

    @Nullable
    private final CBCta altPrimaryCTA;

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBText body;

    @Nullable
    private final CBCta primaryCTA;

    @Nullable
    private final CBCta secondaryCTA;

    @Nullable
    private final String type;

    @JsonCreator
    public CBActionModal() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBActionModal copy$default(CBActionModal cBActionModal, String str, CBText cBText, CBAnalytics cBAnalytics, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBActionModal.type;
        }
        if ((i & 2) != 0) {
            cBText = cBActionModal.body;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBActionModal.analytics;
        }
        if ((i & 8) != 0) {
            cBCta = cBActionModal.altPrimaryCTA;
        }
        if ((i & 16) != 0) {
            cBCta2 = cBActionModal.primaryCTA;
        }
        if ((i & 32) != 0) {
            cBCta3 = cBActionModal.secondaryCTA;
        }
        CBCta cBCta4 = cBCta2;
        CBCta cBCta5 = cBCta3;
        return cBActionModal.copy(str, cBText, cBAnalytics, cBCta, cBCta4, cBCta5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getAltPrimaryCTA() {
        return this.altPrimaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBCta getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    public final CBActionModal copy(@JsonProperty("type") @Nullable String type, @JsonProperty("body") @Nullable CBText body, @JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("altPrimaryCTA") @Nullable CBCta altPrimaryCTA, @JsonProperty("primaryCTA") @Nullable CBCta primaryCTA, @JsonProperty("secondaryCTA") @Nullable CBCta secondaryCTA) {
        return new CBActionModal(type, body, analytics, altPrimaryCTA, primaryCTA, secondaryCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBActionModal)) {
            return false;
        }
        CBActionModal cBActionModal = (CBActionModal) other;
        return Intrinsics.areEqual(this.type, cBActionModal.type) && Intrinsics.areEqual(this.body, cBActionModal.body) && Intrinsics.areEqual(this.analytics, cBActionModal.analytics) && Intrinsics.areEqual(this.altPrimaryCTA, cBActionModal.altPrimaryCTA) && Intrinsics.areEqual(this.primaryCTA, cBActionModal.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, cBActionModal.secondaryCTA);
    }

    @Nullable
    public final CBCta getAltPrimaryCTA() {
        return this.altPrimaryCTA;
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final CBCta getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBText cBText = this.body;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBCta cBCta = this.altPrimaryCTA;
        int iHashCode4 = (iHashCode3 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.primaryCTA;
        int iHashCode5 = (iHashCode4 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBCta cBCta3 = this.secondaryCTA;
        return iHashCode5 + (cBCta3 != null ? cBCta3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBActionModal(type=" + this.type + ", body=" + this.body + ", analytics=" + this.analytics + ", altPrimaryCTA=" + this.altPrimaryCTA + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ")";
    }

    @JsonCreator
    public CBActionModal(@JsonProperty("type") @Nullable String str, @JsonProperty("body") @Nullable CBText cBText, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("altPrimaryCTA") @Nullable CBCta cBCta, @JsonProperty("primaryCTA") @Nullable CBCta cBCta2, @JsonProperty("secondaryCTA") @Nullable CBCta cBCta3) {
        this.type = str;
        this.body = cBText;
        this.analytics = cBAnalytics;
        this.altPrimaryCTA = cBCta;
        this.primaryCTA = cBCta2;
        this.secondaryCTA = cBCta3;
    }

    public /* synthetic */ CBActionModal(String str, CBText cBText, CBAnalytics cBAnalytics, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBAnalytics, (i & 8) != 0 ? null : cBCta, (i & 16) != 0 ? null : cBCta2, (i & 32) != 0 ? null : cBCta3);
    }
}
