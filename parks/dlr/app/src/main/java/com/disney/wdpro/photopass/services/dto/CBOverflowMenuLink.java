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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuLink;", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "navigateTo", "Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getNavigateTo", "()Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBOverflowMenuLink {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBNavigateTo navigateTo;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBOverflowMenuLink() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBOverflowMenuLink copy$default(CBOverflowMenuLink cBOverflowMenuLink, CBText cBText, CBNavigateTo cBNavigateTo, CBMedia cBMedia, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBOverflowMenuLink.title;
        }
        if ((i & 2) != 0) {
            cBNavigateTo = cBOverflowMenuLink.navigateTo;
        }
        if ((i & 4) != 0) {
            cBMedia = cBOverflowMenuLink.icon;
        }
        if ((i & 8) != 0) {
            cBAnalytics = cBOverflowMenuLink.analytics;
        }
        return cBOverflowMenuLink.copy(cBText, cBNavigateTo, cBMedia, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBNavigateTo getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBOverflowMenuLink copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("navigateTo") @Nullable CBNavigateTo navigateTo, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("analytics") @Nullable CBAnalytics analytics) {
        return new CBOverflowMenuLink(title, navigateTo, icon, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBOverflowMenuLink)) {
            return false;
        }
        CBOverflowMenuLink cBOverflowMenuLink = (CBOverflowMenuLink) other;
        return Intrinsics.areEqual(this.title, cBOverflowMenuLink.title) && Intrinsics.areEqual(this.navigateTo, cBOverflowMenuLink.navigateTo) && Intrinsics.areEqual(this.icon, cBOverflowMenuLink.icon) && Intrinsics.areEqual(this.analytics, cBOverflowMenuLink.analytics);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBNavigateTo getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBNavigateTo cBNavigateTo = this.navigateTo;
        int iHashCode2 = (iHashCode + (cBNavigateTo == null ? 0 : cBNavigateTo.hashCode())) * 31;
        CBMedia cBMedia = this.icon;
        int iHashCode3 = (iHashCode2 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode3 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBOverflowMenuLink(title=" + this.title + ", navigateTo=" + this.navigateTo + ", icon=" + this.icon + ", analytics=" + this.analytics + ")";
    }

    @JsonCreator
    public CBOverflowMenuLink(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("navigateTo") @Nullable CBNavigateTo cBNavigateTo, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics) {
        this.title = cBText;
        this.navigateTo = cBNavigateTo;
        this.icon = cBMedia;
        this.analytics = cBAnalytics;
    }

    public /* synthetic */ CBOverflowMenuLink(CBText cBText, CBNavigateTo cBNavigateTo, CBMedia cBMedia, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBNavigateTo, (i & 4) != 0 ? null : cBMedia, (i & 8) != 0 ? null : cBAnalytics);
    }
}
