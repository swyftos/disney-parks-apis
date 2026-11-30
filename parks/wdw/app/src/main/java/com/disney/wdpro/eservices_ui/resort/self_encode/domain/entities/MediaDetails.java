package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaDetails;", "", "mediaIdentifiers", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaIdentifier;", "mediaProductId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getMediaIdentifiers", "()Ljava/util/List;", "getMediaProductId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class MediaDetails {

    @NotNull
    private final List<MediaIdentifier> mediaIdentifiers;

    @NotNull
    private final String mediaProductId;

    public MediaDetails(@NotNull List<MediaIdentifier> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(str, "mediaProductId");
        this.mediaIdentifiers = list;
        this.mediaProductId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaDetails copy$default(MediaDetails mediaDetails, List list, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = mediaDetails.getMediaIdentifiers();
        }
        if ((i & 2) != 0) {
            str = mediaDetails.getMediaProductId();
        }
        return mediaDetails.copy(list, str);
    }

    @NotNull
    public final List<MediaIdentifier> component1() {
        return getMediaIdentifiers();
    }

    @NotNull
    public final String component2() {
        return getMediaProductId();
    }

    @NotNull
    public final MediaDetails copy(@NotNull List<MediaIdentifier> mediaIdentifiers, @NotNull String mediaProductId) {
        Intrinsics.checkNotNullParameter(mediaIdentifiers, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(mediaProductId, "mediaProductId");
        return new MediaDetails(mediaIdentifiers, mediaProductId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDetails)) {
            return false;
        }
        MediaDetails mediaDetails = (MediaDetails) other;
        return Intrinsics.areEqual(getMediaIdentifiers(), mediaDetails.getMediaIdentifiers()) && Intrinsics.areEqual(getMediaProductId(), mediaDetails.getMediaProductId());
    }

    @NotNull
    public List<MediaIdentifier> getMediaIdentifiers() {
        return this.mediaIdentifiers;
    }

    @NotNull
    public String getMediaProductId() {
        return this.mediaProductId;
    }

    public int hashCode() {
        return (getMediaIdentifiers().hashCode() * 31) + getMediaProductId().hashCode();
    }

    @NotNull
    public String toString() {
        return "MediaDetails(mediaIdentifiers=" + getMediaIdentifiers() + ", mediaProductId=" + getMediaProductId() + ")";
    }
}
