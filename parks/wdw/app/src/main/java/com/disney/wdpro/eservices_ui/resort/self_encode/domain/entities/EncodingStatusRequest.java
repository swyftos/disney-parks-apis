package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;", "", "mediaIdentifiers", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaIdentifier;", "encodingDetails", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;)V", "getMediaIdentifiers", "()Ljava/util/List;", "getEncodingDetails", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EncodingStatusRequest {

    @NotNull
    private final EncodingDetails encodingDetails;

    @NotNull
    private final List<MediaIdentifier> mediaIdentifiers;

    public EncodingStatusRequest(@NotNull List<MediaIdentifier> list, @NotNull EncodingDetails encodingDetails) {
        Intrinsics.checkNotNullParameter(list, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(encodingDetails, "encodingDetails");
        this.mediaIdentifiers = list;
        this.encodingDetails = encodingDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EncodingStatusRequest copy$default(EncodingStatusRequest encodingStatusRequest, List list, EncodingDetails encodingDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            list = encodingStatusRequest.mediaIdentifiers;
        }
        if ((i & 2) != 0) {
            encodingDetails = encodingStatusRequest.encodingDetails;
        }
        return encodingStatusRequest.copy(list, encodingDetails);
    }

    @NotNull
    public final List<MediaIdentifier> component1() {
        return this.mediaIdentifiers;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EncodingDetails getEncodingDetails() {
        return this.encodingDetails;
    }

    @NotNull
    public final EncodingStatusRequest copy(@NotNull List<MediaIdentifier> mediaIdentifiers, @NotNull EncodingDetails encodingDetails) {
        Intrinsics.checkNotNullParameter(mediaIdentifiers, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(encodingDetails, "encodingDetails");
        return new EncodingStatusRequest(mediaIdentifiers, encodingDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncodingStatusRequest)) {
            return false;
        }
        EncodingStatusRequest encodingStatusRequest = (EncodingStatusRequest) other;
        return Intrinsics.areEqual(this.mediaIdentifiers, encodingStatusRequest.mediaIdentifiers) && Intrinsics.areEqual(this.encodingDetails, encodingStatusRequest.encodingDetails);
    }

    @NotNull
    public final EncodingDetails getEncodingDetails() {
        return this.encodingDetails;
    }

    @NotNull
    public final List<MediaIdentifier> getMediaIdentifiers() {
        return this.mediaIdentifiers;
    }

    public int hashCode() {
        return (this.mediaIdentifiers.hashCode() * 31) + this.encodingDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "EncodingStatusRequest(mediaIdentifiers=" + this.mediaIdentifiers + ", encodingDetails=" + this.encodingDetails + ")";
    }
}
