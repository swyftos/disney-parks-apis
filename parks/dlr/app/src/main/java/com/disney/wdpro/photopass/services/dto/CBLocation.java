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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLocation;", "Ljava/io/Serializable;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "text", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "locationCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getText", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getLocationCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLocation implements Serializable {

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBCta locationCTA;

    @Nullable
    private final CBText text;

    @JsonCreator
    public CBLocation() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBLocation copy$default(CBLocation cBLocation, CBMedia cBMedia, CBText cBText, CBCta cBCta, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBLocation.icon;
        }
        if ((i & 2) != 0) {
            cBText = cBLocation.text;
        }
        if ((i & 4) != 0) {
            cBCta = cBLocation.locationCTA;
        }
        return cBLocation.copy(cBMedia, cBText, cBCta);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getLocationCTA() {
        return this.locationCTA;
    }

    @NotNull
    public final CBLocation copy(@JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("text") @Nullable CBText text, @JsonProperty("locationCTA") @Nullable CBCta locationCTA) {
        return new CBLocation(icon, text, locationCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLocation)) {
            return false;
        }
        CBLocation cBLocation = (CBLocation) other;
        return Intrinsics.areEqual(this.icon, cBLocation.icon) && Intrinsics.areEqual(this.text, cBLocation.text) && Intrinsics.areEqual(this.locationCTA, cBLocation.locationCTA);
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBCta getLocationCTA() {
        return this.locationCTA;
    }

    @Nullable
    public final CBText getText() {
        return this.text;
    }

    public int hashCode() {
        CBMedia cBMedia = this.icon;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBText cBText = this.text;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBCta cBCta = this.locationCTA;
        return iHashCode2 + (cBCta != null ? cBCta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLocation(icon=" + this.icon + ", text=" + this.text + ", locationCTA=" + this.locationCTA + ")";
    }

    @JsonCreator
    public CBLocation(@JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("text") @Nullable CBText cBText, @JsonProperty("locationCTA") @Nullable CBCta cBCta) {
        this.icon = cBMedia;
        this.text = cBText;
        this.locationCTA = cBCta;
    }

    public /* synthetic */ CBLocation(CBMedia cBMedia, CBText cBText, CBCta cBCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBCta);
    }
}
