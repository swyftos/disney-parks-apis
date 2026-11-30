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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotopassProductsScreen;", "Ljava/io/Serializable;", "ctas", "Lcom/disney/wdpro/photopass/services/dto/CBProductsScreenCtas;", "footer", "Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBProductsScreenCtas;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;)V", "getCtas", "()Lcom/disney/wdpro/photopass/services/dto/CBProductsScreenCtas;", "getFooter", "()Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotopassProductsScreen implements Serializable {

    @Nullable
    private final CBProductsScreenCtas ctas;

    @Nullable
    private final CBCustomizableText footer;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBPhotopassProductsScreen() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBPhotopassProductsScreen copy$default(CBPhotopassProductsScreen cBPhotopassProductsScreen, CBProductsScreenCtas cBProductsScreenCtas, CBCustomizableText cBCustomizableText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBProductsScreenCtas = cBPhotopassProductsScreen.ctas;
        }
        if ((i & 2) != 0) {
            cBCustomizableText = cBPhotopassProductsScreen.footer;
        }
        return cBPhotopassProductsScreen.copy(cBProductsScreenCtas, cBCustomizableText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBProductsScreenCtas getCtas() {
        return this.ctas;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBCustomizableText getFooter() {
        return this.footer;
    }

    @NotNull
    public final CBPhotopassProductsScreen copy(@JsonProperty("ctas") @Nullable CBProductsScreenCtas ctas, @JsonProperty("footer") @Nullable CBCustomizableText footer) {
        return new CBPhotopassProductsScreen(ctas, footer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotopassProductsScreen)) {
            return false;
        }
        CBPhotopassProductsScreen cBPhotopassProductsScreen = (CBPhotopassProductsScreen) other;
        return Intrinsics.areEqual(this.ctas, cBPhotopassProductsScreen.ctas) && Intrinsics.areEqual(this.footer, cBPhotopassProductsScreen.footer);
    }

    @Nullable
    public final CBProductsScreenCtas getCtas() {
        return this.ctas;
    }

    @Nullable
    public final CBCustomizableText getFooter() {
        return this.footer;
    }

    public int hashCode() {
        CBProductsScreenCtas cBProductsScreenCtas = this.ctas;
        int iHashCode = (cBProductsScreenCtas == null ? 0 : cBProductsScreenCtas.hashCode()) * 31;
        CBCustomizableText cBCustomizableText = this.footer;
        return iHashCode + (cBCustomizableText != null ? cBCustomizableText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotopassProductsScreen(ctas=" + this.ctas + ", footer=" + this.footer + ")";
    }

    @JsonCreator
    public CBPhotopassProductsScreen(@JsonProperty("ctas") @Nullable CBProductsScreenCtas cBProductsScreenCtas, @JsonProperty("footer") @Nullable CBCustomizableText cBCustomizableText) {
        this.ctas = cBProductsScreenCtas;
        this.footer = cBCustomizableText;
    }

    public /* synthetic */ CBPhotopassProductsScreen(CBProductsScreenCtas cBProductsScreenCtas, CBCustomizableText cBCustomizableText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBProductsScreenCtas, (i & 2) != 0 ? null : cBCustomizableText);
    }
}
