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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLalShareLegacyDocument;", "Ljava/io/Serializable;", "shareCode", "Lcom/disney/wdpro/photopass/services/dto/CBLalShareCode;", "shareVideo", "Lcom/disney/wdpro/photopass/services/dto/CBLalShareVideo;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBLalShareCode;Lcom/disney/wdpro/photopass/services/dto/CBLalShareVideo;)V", "getShareCode", "()Lcom/disney/wdpro/photopass/services/dto/CBLalShareCode;", "getShareVideo", "()Lcom/disney/wdpro/photopass/services/dto/CBLalShareVideo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLalShareLegacyDocument implements Serializable {

    @Nullable
    private final CBLalShareCode shareCode;

    @Nullable
    private final CBLalShareVideo shareVideo;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBLalShareLegacyDocument() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBLalShareLegacyDocument copy$default(CBLalShareLegacyDocument cBLalShareLegacyDocument, CBLalShareCode cBLalShareCode, CBLalShareVideo cBLalShareVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            cBLalShareCode = cBLalShareLegacyDocument.shareCode;
        }
        if ((i & 2) != 0) {
            cBLalShareVideo = cBLalShareLegacyDocument.shareVideo;
        }
        return cBLalShareLegacyDocument.copy(cBLalShareCode, cBLalShareVideo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBLalShareCode getShareCode() {
        return this.shareCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBLalShareVideo getShareVideo() {
        return this.shareVideo;
    }

    @NotNull
    public final CBLalShareLegacyDocument copy(@JsonProperty("shareCode") @Nullable CBLalShareCode shareCode, @JsonProperty("shareVideo") @Nullable CBLalShareVideo shareVideo) {
        return new CBLalShareLegacyDocument(shareCode, shareVideo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLalShareLegacyDocument)) {
            return false;
        }
        CBLalShareLegacyDocument cBLalShareLegacyDocument = (CBLalShareLegacyDocument) other;
        return Intrinsics.areEqual(this.shareCode, cBLalShareLegacyDocument.shareCode) && Intrinsics.areEqual(this.shareVideo, cBLalShareLegacyDocument.shareVideo);
    }

    @Nullable
    public final CBLalShareCode getShareCode() {
        return this.shareCode;
    }

    @Nullable
    public final CBLalShareVideo getShareVideo() {
        return this.shareVideo;
    }

    public int hashCode() {
        CBLalShareCode cBLalShareCode = this.shareCode;
        int iHashCode = (cBLalShareCode == null ? 0 : cBLalShareCode.hashCode()) * 31;
        CBLalShareVideo cBLalShareVideo = this.shareVideo;
        return iHashCode + (cBLalShareVideo != null ? cBLalShareVideo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLalShareLegacyDocument(shareCode=" + this.shareCode + ", shareVideo=" + this.shareVideo + ")";
    }

    @JsonCreator
    public CBLalShareLegacyDocument(@JsonProperty("shareCode") @Nullable CBLalShareCode cBLalShareCode, @JsonProperty("shareVideo") @Nullable CBLalShareVideo cBLalShareVideo) {
        this.shareCode = cBLalShareCode;
        this.shareVideo = cBLalShareVideo;
    }

    public /* synthetic */ CBLalShareLegacyDocument(CBLalShareCode cBLalShareCode, CBLalShareVideo cBLalShareVideo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBLalShareCode, (i & 2) != 0 ? null : cBLalShareVideo);
    }
}
