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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;", "Ljava/io/Serializable;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "deeplink", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getDeeplink", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBEnableCTA implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String deeplink;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBEnableCTA() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBEnableCTA copy$default(CBEnableCTA cBEnableCTA, CBAnalytics cBAnalytics, String str, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAnalytics = cBEnableCTA.analytics;
        }
        if ((i & 2) != 0) {
            str = cBEnableCTA.deeplink;
        }
        if ((i & 4) != 0) {
            cBText = cBEnableCTA.title;
        }
        return cBEnableCTA.copy(cBAnalytics, str, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @NotNull
    public final CBEnableCTA copy(@JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("deeplink") @Nullable String deeplink, @JsonProperty("title") @Nullable CBText title) {
        return new CBEnableCTA(analytics, deeplink, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBEnableCTA)) {
            return false;
        }
        CBEnableCTA cBEnableCTA = (CBEnableCTA) other;
        return Intrinsics.areEqual(this.analytics, cBEnableCTA.analytics) && Intrinsics.areEqual(this.deeplink, cBEnableCTA.deeplink) && Intrinsics.areEqual(this.title, cBEnableCTA.title);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode = (cBAnalytics == null ? 0 : cBAnalytics.hashCode()) * 31;
        String str = this.deeplink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CBText cBText = this.title;
        return iHashCode2 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBEnableCTA(analytics=" + this.analytics + ", deeplink=" + this.deeplink + ", title=" + this.title + ")";
    }

    @JsonCreator
    public CBEnableCTA(@JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("deeplink") @Nullable String str, @JsonProperty("title") @Nullable CBText cBText) {
        this.analytics = cBAnalytics;
        this.deeplink = str;
        this.title = cBText;
    }

    public /* synthetic */ CBEnableCTA(CBAnalytics cBAnalytics, String str, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAnalytics, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : cBText);
    }
}
