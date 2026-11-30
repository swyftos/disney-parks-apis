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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;", "Ljava/io/Serializable;", "assetId", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getAssetId", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPaymentError implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String assetId;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBPaymentError() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBPaymentError copy$default(CBPaymentError cBPaymentError, String str, CBText cBText, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBPaymentError.assetId;
        }
        if ((i & 2) != 0) {
            cBText = cBPaymentError.title;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBPaymentError.analytics;
        }
        return cBPaymentError.copy(str, cBText, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBPaymentError copy(@JsonProperty("assetId") @Nullable String assetId, @JsonProperty("title") @Nullable CBText title, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBPaymentError(assetId, title, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPaymentError)) {
            return false;
        }
        CBPaymentError cBPaymentError = (CBPaymentError) other;
        return Intrinsics.areEqual(this.assetId, cBPaymentError.assetId) && Intrinsics.areEqual(this.title, cBPaymentError.title) && Intrinsics.areEqual(this.analytics, cBPaymentError.analytics);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.assetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBText cBText = this.title;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode2 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPaymentError(assetId=" + this.assetId + ", title=" + this.title + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBPaymentError(@JsonProperty("assetId") @Nullable String str, @JsonProperty("title") @Nullable CBText cBText, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.assetId = str;
        this.title = cBText;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBPaymentError(String str, CBText cBText, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBAnalytics);
    }
}
