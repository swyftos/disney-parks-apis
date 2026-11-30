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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCta;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "media", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "deeplink", "", "deeplinkText", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getMedia", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getDeeplink", "()Ljava/lang/String;", "getDeeplinkText", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCta implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String deeplink;

    @Nullable
    private final String deeplinkText;

    @Nullable
    private final CBMedia media;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBCta() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBCta copy$default(CBCta cBCta, CBText cBText, CBMedia cBMedia, String str, String str2, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBCta.title;
        }
        if ((i & 2) != 0) {
            cBMedia = cBCta.media;
        }
        if ((i & 4) != 0) {
            str = cBCta.deeplink;
        }
        if ((i & 8) != 0) {
            str2 = cBCta.deeplinkText;
        }
        if ((i & 16) != 0) {
            cBAnalytics = cBCta.analytics;
        }
        CBAnalytics cBAnalytics2 = cBAnalytics;
        String str3 = str;
        return cBCta.copy(cBText, cBMedia, str3, str2, cBAnalytics2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getMedia() {
        return this.media;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplinkText() {
        return this.deeplinkText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBCta copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("media") @Nullable CBMedia media, @JsonProperty("deeplink") @Nullable String deeplink, @JsonProperty("deeplinkText") @Nullable String deeplinkText, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBCta(title, media, deeplink, deeplinkText, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCta)) {
            return false;
        }
        CBCta cBCta = (CBCta) other;
        return Intrinsics.areEqual(this.title, cBCta.title) && Intrinsics.areEqual(this.media, cBCta.media) && Intrinsics.areEqual(this.deeplink, cBCta.deeplink) && Intrinsics.areEqual(this.deeplinkText, cBCta.deeplinkText) && Intrinsics.areEqual(this.analytics, cBCta.analytics);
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
    public final String getDeeplinkText() {
        return this.deeplinkText;
    }

    @Nullable
    public final CBMedia getMedia() {
        return this.media;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBMedia cBMedia = this.media;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        String str = this.deeplink;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deeplinkText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode4 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBCta(title=" + this.title + ", media=" + this.media + ", deeplink=" + this.deeplink + ", deeplinkText=" + this.deeplinkText + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBCta(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("media") @Nullable CBMedia cBMedia, @JsonProperty("deeplink") @Nullable String str, @JsonProperty("deeplinkText") @Nullable String str2, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.title = cBText;
        this.media = cBMedia;
        this.deeplink = str;
        this.deeplinkText = str2;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBCta(CBText cBText, CBMedia cBMedia, String str, String str2, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : cBAnalytics);
    }
}
