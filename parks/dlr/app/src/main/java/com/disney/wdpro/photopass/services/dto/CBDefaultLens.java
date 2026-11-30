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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBDefaultLens;", "Ljava/io/Serializable;", "media", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "hint", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getMedia", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getHint", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBDefaultLens implements Serializable {

    @Nullable
    private final CBText hint;

    @Nullable
    private final CBMedia media;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBDefaultLens() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBDefaultLens copy$default(CBDefaultLens cBDefaultLens, CBMedia cBMedia, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBDefaultLens.media;
        }
        if ((i & 2) != 0) {
            cBText = cBDefaultLens.hint;
        }
        return cBDefaultLens.copy(cBMedia, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getMedia() {
        return this.media;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getHint() {
        return this.hint;
    }

    @NotNull
    public final CBDefaultLens copy(@JsonProperty("media") @Nullable CBMedia media, @JsonProperty("hint") @Nullable CBText hint) {
        return new CBDefaultLens(media, hint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBDefaultLens)) {
            return false;
        }
        CBDefaultLens cBDefaultLens = (CBDefaultLens) other;
        return Intrinsics.areEqual(this.media, cBDefaultLens.media) && Intrinsics.areEqual(this.hint, cBDefaultLens.hint);
    }

    @Nullable
    public final CBText getHint() {
        return this.hint;
    }

    @Nullable
    public final CBMedia getMedia() {
        return this.media;
    }

    public int hashCode() {
        CBMedia cBMedia = this.media;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBText cBText = this.hint;
        return iHashCode + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBDefaultLens(media=" + this.media + ", hint=" + this.hint + ")";
    }

    @JsonCreator
    public CBDefaultLens(@JsonProperty("media") @Nullable CBMedia cBMedia, @JsonProperty("hint") @Nullable CBText cBText) {
        this.media = cBMedia;
        this.hint = cBText;
    }

    public /* synthetic */ CBDefaultLens(CBMedia cBMedia, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBText);
    }
}
