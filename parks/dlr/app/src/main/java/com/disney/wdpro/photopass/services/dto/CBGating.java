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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGating;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "gatingCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescription", "getGatingCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGating implements Serializable {

    @Nullable
    private final CBText description;

    @Nullable
    private final CBCta gatingCTA;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBGating() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBGating copy$default(CBGating cBGating, CBText cBText, CBText cBText2, CBCta cBCta, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBGating.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBGating.description;
        }
        if ((i & 4) != 0) {
            cBCta = cBGating.gatingCTA;
        }
        return cBGating.copy(cBText, cBText2, cBCta);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getGatingCTA() {
        return this.gatingCTA;
    }

    @NotNull
    public final CBGating copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBText description, @JsonProperty("gatingCTA") @Nullable CBCta gatingCTA) {
        return new CBGating(title, description, gatingCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGating)) {
            return false;
        }
        CBGating cBGating = (CBGating) other;
        return Intrinsics.areEqual(this.title, cBGating.title) && Intrinsics.areEqual(this.description, cBGating.description) && Intrinsics.areEqual(this.gatingCTA, cBGating.gatingCTA);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBCta getGatingCTA() {
        return this.gatingCTA;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.description;
        int iHashCode2 = (iHashCode + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBCta cBCta = this.gatingCTA;
        return iHashCode2 + (cBCta != null ? cBCta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGating(title=" + this.title + ", description=" + this.description + ", gatingCTA=" + this.gatingCTA + ")";
    }

    @JsonCreator
    public CBGating(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("gatingCTA") @Nullable CBCta cBCta) {
        this.title = cBText;
        this.description = cBText2;
        this.gatingCTA = cBCta;
    }

    public /* synthetic */ CBGating(CBText cBText, CBText cBText2, CBCta cBCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBCta);
    }
}
