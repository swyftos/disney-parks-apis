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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBFriendLegacy;", "Ljava/io/Serializable;", "infoAlert", "Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBActionModal;)V", "getInfoAlert", "()Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBFriendLegacy implements Serializable {

    @Nullable
    private final CBActionModal infoAlert;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBFriendLegacy() {
        CBActionModal cBActionModal = null;
        this(cBActionModal, 1, cBActionModal);
    }

    public static /* synthetic */ CBFriendLegacy copy$default(CBFriendLegacy cBFriendLegacy, CBActionModal cBActionModal, int i, Object obj) {
        if ((i & 1) != 0) {
            cBActionModal = cBFriendLegacy.infoAlert;
        }
        return cBFriendLegacy.copy(cBActionModal);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBActionModal getInfoAlert() {
        return this.infoAlert;
    }

    @NotNull
    public final CBFriendLegacy copy(@JsonProperty("infoAlert") @Nullable CBActionModal infoAlert) {
        return new CBFriendLegacy(infoAlert);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CBFriendLegacy) && Intrinsics.areEqual(this.infoAlert, ((CBFriendLegacy) other).infoAlert);
    }

    @Nullable
    public final CBActionModal getInfoAlert() {
        return this.infoAlert;
    }

    public int hashCode() {
        CBActionModal cBActionModal = this.infoAlert;
        if (cBActionModal == null) {
            return 0;
        }
        return cBActionModal.hashCode();
    }

    @NotNull
    public String toString() {
        return "CBFriendLegacy(infoAlert=" + this.infoAlert + ")";
    }

    @JsonCreator
    public CBFriendLegacy(@JsonProperty("infoAlert") @Nullable CBActionModal cBActionModal) {
        this.infoAlert = cBActionModal;
    }

    public /* synthetic */ CBFriendLegacy(CBActionModal cBActionModal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBActionModal);
    }
}
