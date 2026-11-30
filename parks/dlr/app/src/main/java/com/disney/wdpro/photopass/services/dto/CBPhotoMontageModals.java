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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotoMontageModals;", "Ljava/io/Serializable;", "ownLegacy", "Lcom/disney/wdpro/photopass/services/dto/CBOwnLegacy;", "friendLegacy", "Lcom/disney/wdpro/photopass/services/dto/CBFriendLegacy;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBOwnLegacy;Lcom/disney/wdpro/photopass/services/dto/CBFriendLegacy;)V", "getOwnLegacy", "()Lcom/disney/wdpro/photopass/services/dto/CBOwnLegacy;", "getFriendLegacy", "()Lcom/disney/wdpro/photopass/services/dto/CBFriendLegacy;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotoMontageModals implements Serializable {

    @Nullable
    private final CBFriendLegacy friendLegacy;

    @Nullable
    private final CBOwnLegacy ownLegacy;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBPhotoMontageModals() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBPhotoMontageModals copy$default(CBPhotoMontageModals cBPhotoMontageModals, CBOwnLegacy cBOwnLegacy, CBFriendLegacy cBFriendLegacy, int i, Object obj) {
        if ((i & 1) != 0) {
            cBOwnLegacy = cBPhotoMontageModals.ownLegacy;
        }
        if ((i & 2) != 0) {
            cBFriendLegacy = cBPhotoMontageModals.friendLegacy;
        }
        return cBPhotoMontageModals.copy(cBOwnLegacy, cBFriendLegacy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBOwnLegacy getOwnLegacy() {
        return this.ownLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBFriendLegacy getFriendLegacy() {
        return this.friendLegacy;
    }

    @NotNull
    public final CBPhotoMontageModals copy(@JsonProperty("ownLegacy") @Nullable CBOwnLegacy ownLegacy, @JsonProperty("friendLegacy") @Nullable CBFriendLegacy friendLegacy) {
        return new CBPhotoMontageModals(ownLegacy, friendLegacy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotoMontageModals)) {
            return false;
        }
        CBPhotoMontageModals cBPhotoMontageModals = (CBPhotoMontageModals) other;
        return Intrinsics.areEqual(this.ownLegacy, cBPhotoMontageModals.ownLegacy) && Intrinsics.areEqual(this.friendLegacy, cBPhotoMontageModals.friendLegacy);
    }

    @Nullable
    public final CBFriendLegacy getFriendLegacy() {
        return this.friendLegacy;
    }

    @Nullable
    public final CBOwnLegacy getOwnLegacy() {
        return this.ownLegacy;
    }

    public int hashCode() {
        CBOwnLegacy cBOwnLegacy = this.ownLegacy;
        int iHashCode = (cBOwnLegacy == null ? 0 : cBOwnLegacy.hashCode()) * 31;
        CBFriendLegacy cBFriendLegacy = this.friendLegacy;
        return iHashCode + (cBFriendLegacy != null ? cBFriendLegacy.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotoMontageModals(ownLegacy=" + this.ownLegacy + ", friendLegacy=" + this.friendLegacy + ")";
    }

    @JsonCreator
    public CBPhotoMontageModals(@JsonProperty("ownLegacy") @Nullable CBOwnLegacy cBOwnLegacy, @JsonProperty("friendLegacy") @Nullable CBFriendLegacy cBFriendLegacy) {
        this.ownLegacy = cBOwnLegacy;
        this.friendLegacy = cBFriendLegacy;
    }

    public /* synthetic */ CBPhotoMontageModals(CBOwnLegacy cBOwnLegacy, CBFriendLegacy cBFriendLegacy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBOwnLegacy, (i & 2) != 0 ? null : cBFriendLegacy);
    }
}
