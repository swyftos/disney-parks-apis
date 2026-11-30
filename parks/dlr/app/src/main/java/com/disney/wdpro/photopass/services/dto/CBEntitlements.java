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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBEntitlements;", "Ljava/io/Serializable;", "genieplus", "Lcom/disney/wdpro/photopass/services/dto/CBGeniePlus;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBGeniePlus;)V", "getGenieplus", "()Lcom/disney/wdpro/photopass/services/dto/CBGeniePlus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBEntitlements implements Serializable {

    @Nullable
    private final CBGeniePlus genieplus;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBEntitlements() {
        CBGeniePlus cBGeniePlus = null;
        this(cBGeniePlus, 1, cBGeniePlus);
    }

    public static /* synthetic */ CBEntitlements copy$default(CBEntitlements cBEntitlements, CBGeniePlus cBGeniePlus, int i, Object obj) {
        if ((i & 1) != 0) {
            cBGeniePlus = cBEntitlements.genieplus;
        }
        return cBEntitlements.copy(cBGeniePlus);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBGeniePlus getGenieplus() {
        return this.genieplus;
    }

    @NotNull
    public final CBEntitlements copy(@JsonProperty("genieplus") @Nullable CBGeniePlus genieplus) {
        return new CBEntitlements(genieplus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CBEntitlements) && Intrinsics.areEqual(this.genieplus, ((CBEntitlements) other).genieplus);
    }

    @Nullable
    public final CBGeniePlus getGenieplus() {
        return this.genieplus;
    }

    public int hashCode() {
        CBGeniePlus cBGeniePlus = this.genieplus;
        if (cBGeniePlus == null) {
            return 0;
        }
        return cBGeniePlus.hashCode();
    }

    @NotNull
    public String toString() {
        return "CBEntitlements(genieplus=" + this.genieplus + ")";
    }

    @JsonCreator
    public CBEntitlements(@JsonProperty("genieplus") @Nullable CBGeniePlus cBGeniePlus) {
        this.genieplus = cBGeniePlus;
    }

    public /* synthetic */ CBEntitlements(CBGeniePlus cBGeniePlus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBGeniePlus);
    }
}
