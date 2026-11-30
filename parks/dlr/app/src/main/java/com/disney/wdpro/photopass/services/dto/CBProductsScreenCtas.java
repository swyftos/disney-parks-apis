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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBProductsScreenCtas;", "Ljava/io/Serializable;", "linkAccount", "Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;", "linkPhoto", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;)V", "getLinkAccount", "()Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;", "getLinkPhoto", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBProductsScreenCtas implements Serializable {

    @Nullable
    private final CBStyleableCTA linkAccount;

    @Nullable
    private final CBStyleableCTA linkPhoto;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBProductsScreenCtas() {
        CBStyleableCTA cBStyleableCTA = null;
        this(cBStyleableCTA, cBStyleableCTA, 3, cBStyleableCTA);
    }

    public static /* synthetic */ CBProductsScreenCtas copy$default(CBProductsScreenCtas cBProductsScreenCtas, CBStyleableCTA cBStyleableCTA, CBStyleableCTA cBStyleableCTA2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBStyleableCTA = cBProductsScreenCtas.linkAccount;
        }
        if ((i & 2) != 0) {
            cBStyleableCTA2 = cBProductsScreenCtas.linkPhoto;
        }
        return cBProductsScreenCtas.copy(cBStyleableCTA, cBStyleableCTA2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBStyleableCTA getLinkAccount() {
        return this.linkAccount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBStyleableCTA getLinkPhoto() {
        return this.linkPhoto;
    }

    @NotNull
    public final CBProductsScreenCtas copy(@JsonProperty("linkAccount") @Nullable CBStyleableCTA linkAccount, @JsonProperty("linkPhoto") @Nullable CBStyleableCTA linkPhoto) {
        return new CBProductsScreenCtas(linkAccount, linkPhoto);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBProductsScreenCtas)) {
            return false;
        }
        CBProductsScreenCtas cBProductsScreenCtas = (CBProductsScreenCtas) other;
        return Intrinsics.areEqual(this.linkAccount, cBProductsScreenCtas.linkAccount) && Intrinsics.areEqual(this.linkPhoto, cBProductsScreenCtas.linkPhoto);
    }

    @Nullable
    public final CBStyleableCTA getLinkAccount() {
        return this.linkAccount;
    }

    @Nullable
    public final CBStyleableCTA getLinkPhoto() {
        return this.linkPhoto;
    }

    public int hashCode() {
        CBStyleableCTA cBStyleableCTA = this.linkAccount;
        int iHashCode = (cBStyleableCTA == null ? 0 : cBStyleableCTA.hashCode()) * 31;
        CBStyleableCTA cBStyleableCTA2 = this.linkPhoto;
        return iHashCode + (cBStyleableCTA2 != null ? cBStyleableCTA2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBProductsScreenCtas(linkAccount=" + this.linkAccount + ", linkPhoto=" + this.linkPhoto + ")";
    }

    @JsonCreator
    public CBProductsScreenCtas(@JsonProperty("linkAccount") @Nullable CBStyleableCTA cBStyleableCTA, @JsonProperty("linkPhoto") @Nullable CBStyleableCTA cBStyleableCTA2) {
        this.linkAccount = cBStyleableCTA;
        this.linkPhoto = cBStyleableCTA2;
    }

    public /* synthetic */ CBProductsScreenCtas(CBStyleableCTA cBStyleableCTA, CBStyleableCTA cBStyleableCTA2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBStyleableCTA, (i & 2) != 0 ? null : cBStyleableCTA2);
    }
}
