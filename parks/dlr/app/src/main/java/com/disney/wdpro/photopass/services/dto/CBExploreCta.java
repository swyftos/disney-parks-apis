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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBExploreCta;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "deeplink", "", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getDeeplink", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBExploreCta implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String deeplink;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBExploreCta() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBExploreCta copy$default(CBExploreCta cBExploreCta, CBText cBText, CBMedia cBMedia, String str, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBExploreCta.title;
        }
        if ((i & 2) != 0) {
            cBMedia = cBExploreCta.icon;
        }
        if ((i & 4) != 0) {
            str = cBExploreCta.deeplink;
        }
        if ((i & 8) != 0) {
            cBAnalytics = cBExploreCta.analytics;
        }
        return cBExploreCta.copy(cBText, cBMedia, str, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBExploreCta copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("deeplink") @Nullable String deeplink, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBExploreCta(title, icon, deeplink, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBExploreCta)) {
            return false;
        }
        CBExploreCta cBExploreCta = (CBExploreCta) other;
        return Intrinsics.areEqual(this.title, cBExploreCta.title) && Intrinsics.areEqual(this.icon, cBExploreCta.icon) && Intrinsics.areEqual(this.deeplink, cBExploreCta.deeplink) && Intrinsics.areEqual(this.analytics, cBExploreCta.analytics);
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
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBMedia cBMedia = this.icon;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        String str = this.deeplink;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode3 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBExploreCta(title=" + this.title + ", icon=" + this.icon + ", deeplink=" + this.deeplink + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBExploreCta(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("deeplink") @Nullable String str, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.title = cBText;
        this.icon = cBMedia;
        this.deeplink = str;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBExploreCta(CBText cBText, CBMedia cBMedia, String str, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : cBAnalytics);
    }
}
