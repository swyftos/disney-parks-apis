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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLalShareVideo;", "Ljava/io/Serializable;", "shareVideoCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "subtitle", "underlinktext", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getShareVideoCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getSubtitle", "getUnderlinktext", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLalShareVideo implements Serializable {

    @Nullable
    private final CBCta shareVideoCTA;

    @Nullable
    private final CBText subtitle;

    @Nullable
    private final CBText title;

    @Nullable
    private final CBText underlinktext;

    @JsonCreator
    public CBLalShareVideo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBLalShareVideo copy$default(CBLalShareVideo cBLalShareVideo, CBCta cBCta, CBText cBText, CBText cBText2, CBText cBText3, int i, Object obj) {
        if ((i & 1) != 0) {
            cBCta = cBLalShareVideo.shareVideoCTA;
        }
        if ((i & 2) != 0) {
            cBText = cBLalShareVideo.title;
        }
        if ((i & 4) != 0) {
            cBText2 = cBLalShareVideo.subtitle;
        }
        if ((i & 8) != 0) {
            cBText3 = cBLalShareVideo.underlinktext;
        }
        return cBLalShareVideo.copy(cBCta, cBText, cBText2, cBText3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBCta getShareVideoCTA() {
        return this.shareVideoCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getUnderlinktext() {
        return this.underlinktext;
    }

    @NotNull
    public final CBLalShareVideo copy(@JsonProperty("shareVideoCTA") @Nullable CBCta shareVideoCTA, @JsonProperty("title") @Nullable CBText title, @JsonProperty("subtitle") @Nullable CBText subtitle, @JsonProperty("underlinktext") @Nullable CBText underlinktext) {
        return new CBLalShareVideo(shareVideoCTA, title, subtitle, underlinktext);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLalShareVideo)) {
            return false;
        }
        CBLalShareVideo cBLalShareVideo = (CBLalShareVideo) other;
        return Intrinsics.areEqual(this.shareVideoCTA, cBLalShareVideo.shareVideoCTA) && Intrinsics.areEqual(this.title, cBLalShareVideo.title) && Intrinsics.areEqual(this.subtitle, cBLalShareVideo.subtitle) && Intrinsics.areEqual(this.underlinktext, cBLalShareVideo.underlinktext);
    }

    @Nullable
    public final CBCta getShareVideoCTA() {
        return this.shareVideoCTA;
    }

    @Nullable
    public final CBText getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final CBText getUnderlinktext() {
        return this.underlinktext;
    }

    public int hashCode() {
        CBCta cBCta = this.shareVideoCTA;
        int iHashCode = (cBCta == null ? 0 : cBCta.hashCode()) * 31;
        CBText cBText = this.title;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBText cBText2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBText cBText3 = this.underlinktext;
        return iHashCode3 + (cBText3 != null ? cBText3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLalShareVideo(shareVideoCTA=" + this.shareVideoCTA + ", title=" + this.title + ", subtitle=" + this.subtitle + ", underlinktext=" + this.underlinktext + ")";
    }

    @JsonCreator
    public CBLalShareVideo(@JsonProperty("shareVideoCTA") @Nullable CBCta cBCta, @JsonProperty("title") @Nullable CBText cBText, @JsonProperty("subtitle") @Nullable CBText cBText2, @JsonProperty("underlinktext") @Nullable CBText cBText3) {
        this.shareVideoCTA = cBCta;
        this.title = cBText;
        this.subtitle = cBText2;
        this.underlinktext = cBText3;
    }

    public /* synthetic */ CBLalShareVideo(CBCta cBCta, CBText cBText, CBText cBText2, CBText cBText3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBCta, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBText2, (i & 8) != 0 ? null : cBText3);
    }
}
