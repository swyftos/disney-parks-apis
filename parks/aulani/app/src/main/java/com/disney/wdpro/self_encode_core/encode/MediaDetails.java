package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDetails.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/MediaDetails;", "", "mediaIdentifiers", "", "Lcom/disney/wdpro/self_encode_core/encode/MediaIdentifier;", SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE, "", "(Ljava/util/List;Ljava/lang/String;)V", "getMediaIdentifiers", "()Ljava/util/List;", "getMediaProductId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class MediaDetails {
    private final List<MediaIdentifier> mediaIdentifiers;
    private final String mediaProductId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaDetails copy$default(MediaDetails mediaDetails, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mediaDetails.mediaIdentifiers;
        }
        if ((i & 2) != 0) {
            str = mediaDetails.mediaProductId;
        }
        return mediaDetails.copy(list, str);
    }

    public final List<MediaIdentifier> component1() {
        return this.mediaIdentifiers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMediaProductId() {
        return this.mediaProductId;
    }

    public final MediaDetails copy(List<MediaIdentifier> mediaIdentifiers, String mediaProductId) {
        Intrinsics.checkNotNullParameter(mediaIdentifiers, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(mediaProductId, SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE);
        return new MediaDetails(mediaIdentifiers, mediaProductId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDetails)) {
            return false;
        }
        MediaDetails mediaDetails = (MediaDetails) other;
        return Intrinsics.areEqual(this.mediaIdentifiers, mediaDetails.mediaIdentifiers) && Intrinsics.areEqual(this.mediaProductId, mediaDetails.mediaProductId);
    }

    public int hashCode() {
        return (this.mediaIdentifiers.hashCode() * 31) + this.mediaProductId.hashCode();
    }

    public String toString() {
        return "MediaDetails(mediaIdentifiers=" + this.mediaIdentifiers + ", mediaProductId=" + this.mediaProductId + ")";
    }

    public MediaDetails(List<MediaIdentifier> list, String str) {
        Intrinsics.checkNotNullParameter(list, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(str, SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE);
        this.mediaIdentifiers = list;
        this.mediaProductId = str;
    }

    public final List<MediaIdentifier> getMediaIdentifiers() {
        return this.mediaIdentifiers;
    }

    public final String getMediaProductId() {
        return this.mediaProductId;
    }
}
