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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JV\u0010!\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGate;", "Ljava/io/Serializable;", "displayRegardless", "", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "id", "", "primaryCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "secondaryCTA", "text", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getDisplayRegardless", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getId", "()Ljava/lang/String;", "getPrimaryCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getSecondaryCTA", "getText", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBText;)Lcom/disney/wdpro/photopass/services/dto/CBGate;", "equals", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGate implements Serializable {

    @Nullable
    private final Boolean displayRegardless;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final String id;

    @Nullable
    private final CBCta primaryCTA;

    @Nullable
    private final CBCta secondaryCTA;

    @Nullable
    private final CBText text;

    @JsonCreator
    public CBGate() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBGate copy$default(CBGate cBGate, Boolean bool, CBMedia cBMedia, String str, CBCta cBCta, CBCta cBCta2, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = cBGate.displayRegardless;
        }
        if ((i & 2) != 0) {
            cBMedia = cBGate.icon;
        }
        if ((i & 4) != 0) {
            str = cBGate.id;
        }
        if ((i & 8) != 0) {
            cBCta = cBGate.primaryCTA;
        }
        if ((i & 16) != 0) {
            cBCta2 = cBGate.secondaryCTA;
        }
        if ((i & 32) != 0) {
            cBText = cBGate.text;
        }
        CBCta cBCta3 = cBCta2;
        CBText cBText2 = cBText;
        return cBGate.copy(bool, cBMedia, str, cBCta, cBCta3, cBText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getDisplayRegardless() {
        return this.displayRegardless;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBCta getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBText getText() {
        return this.text;
    }

    @NotNull
    public final CBGate copy(@JsonProperty("displayRegardless") @Nullable Boolean displayRegardless, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("id") @Nullable String id, @JsonProperty("primaryCTA") @Nullable CBCta primaryCTA, @JsonProperty("secondaryCTA") @Nullable CBCta secondaryCTA, @JsonProperty("text") @Nullable CBText text) {
        return new CBGate(displayRegardless, icon, id, primaryCTA, secondaryCTA, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGate)) {
            return false;
        }
        CBGate cBGate = (CBGate) other;
        return Intrinsics.areEqual(this.displayRegardless, cBGate.displayRegardless) && Intrinsics.areEqual(this.icon, cBGate.icon) && Intrinsics.areEqual(this.id, cBGate.id) && Intrinsics.areEqual(this.primaryCTA, cBGate.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, cBGate.secondaryCTA) && Intrinsics.areEqual(this.text, cBGate.text);
    }

    @Nullable
    public final Boolean getDisplayRegardless() {
        return this.displayRegardless;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getId() {
        return this.id;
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
    public final CBText getText() {
        return this.text;
    }

    public int hashCode() {
        Boolean bool = this.displayRegardless;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        CBMedia cBMedia = this.icon;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        String str = this.id;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CBCta cBCta = this.primaryCTA;
        int iHashCode4 = (iHashCode3 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.secondaryCTA;
        int iHashCode5 = (iHashCode4 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBText cBText = this.text;
        return iHashCode5 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGate(displayRegardless=" + this.displayRegardless + ", icon=" + this.icon + ", id=" + this.id + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", text=" + this.text + ")";
    }

    @JsonCreator
    public CBGate(@JsonProperty("displayRegardless") @Nullable Boolean bool, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("id") @Nullable String str, @JsonProperty("primaryCTA") @Nullable CBCta cBCta, @JsonProperty("secondaryCTA") @Nullable CBCta cBCta2, @JsonProperty("text") @Nullable CBText cBText) {
        this.displayRegardless = bool;
        this.icon = cBMedia;
        this.id = str;
        this.primaryCTA = cBCta;
        this.secondaryCTA = cBCta2;
        this.text = cBText;
    }

    public /* synthetic */ CBGate(Boolean bool, CBMedia cBMedia, String str, CBCta cBCta, CBCta cBCta2, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : cBCta, (i & 16) != 0 ? null : cBCta2, (i & 32) != 0 ? null : cBText);
    }
}
