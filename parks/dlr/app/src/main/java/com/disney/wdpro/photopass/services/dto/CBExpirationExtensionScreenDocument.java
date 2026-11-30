package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreenDocument;", "Ljava/io/Serializable;", "expirationExtensionScreen", "Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreen;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreen;)V", "getExpirationExtensionScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreen;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBExpirationExtensionScreenDocument implements Serializable {

    @Nullable
    private final CBExpirationExtensionScreen expirationExtensionScreen;

    @JsonCreator
    public CBExpirationExtensionScreenDocument(@JsonProperty("expirationExtensionScreen") @Nullable CBExpirationExtensionScreen cBExpirationExtensionScreen) {
        this.expirationExtensionScreen = cBExpirationExtensionScreen;
    }

    public static /* synthetic */ CBExpirationExtensionScreenDocument copy$default(CBExpirationExtensionScreenDocument cBExpirationExtensionScreenDocument, CBExpirationExtensionScreen cBExpirationExtensionScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            cBExpirationExtensionScreen = cBExpirationExtensionScreenDocument.expirationExtensionScreen;
        }
        return cBExpirationExtensionScreenDocument.copy(cBExpirationExtensionScreen);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBExpirationExtensionScreen getExpirationExtensionScreen() {
        return this.expirationExtensionScreen;
    }

    @NotNull
    public final CBExpirationExtensionScreenDocument copy(@JsonProperty("expirationExtensionScreen") @Nullable CBExpirationExtensionScreen expirationExtensionScreen) {
        return new CBExpirationExtensionScreenDocument(expirationExtensionScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CBExpirationExtensionScreenDocument) && Intrinsics.areEqual(this.expirationExtensionScreen, ((CBExpirationExtensionScreenDocument) other).expirationExtensionScreen);
    }

    @Nullable
    public final CBExpirationExtensionScreen getExpirationExtensionScreen() {
        return this.expirationExtensionScreen;
    }

    public int hashCode() {
        CBExpirationExtensionScreen cBExpirationExtensionScreen = this.expirationExtensionScreen;
        if (cBExpirationExtensionScreen == null) {
            return 0;
        }
        return cBExpirationExtensionScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "CBExpirationExtensionScreenDocument(expirationExtensionScreen=" + this.expirationExtensionScreen + ")";
    }
}
