package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryMediaCardState;", "", PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "thumbnailUrl", "aspectRatio", "", "isEntitled", "", "accessibilityLabel", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;Ljava/lang/String;FZLjava/lang/String;)V", "getGuestMediaId", "()Ljava/lang/String;", "getMediaType", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "getThumbnailUrl", "getAspectRatio", "()F", "()Z", "getAccessibilityLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GalleryMediaCardState {
    public static final int $stable = 0;

    @NotNull
    private final String accessibilityLabel;
    private final float aspectRatio;

    @NotNull
    private final String guestMediaId;
    private final boolean isEntitled;

    @NotNull
    private final MediaType mediaType;

    @NotNull
    private final String thumbnailUrl;

    public GalleryMediaCardState(@NotNull String str, @NotNull MediaType mediaType, @NotNull String str2, float f, boolean z, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(str2, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(str3, "accessibilityLabel");
        this.guestMediaId = str;
        this.mediaType = mediaType;
        this.thumbnailUrl = str2;
        this.aspectRatio = f;
        this.isEntitled = z;
        this.accessibilityLabel = str3;
    }

    public static /* synthetic */ GalleryMediaCardState copy$default(GalleryMediaCardState galleryMediaCardState, String str, MediaType mediaType, String str2, float f, boolean z, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = galleryMediaCardState.guestMediaId;
        }
        if ((i & 2) != 0) {
            mediaType = galleryMediaCardState.mediaType;
        }
        if ((i & 4) != 0) {
            str2 = galleryMediaCardState.thumbnailUrl;
        }
        if ((i & 8) != 0) {
            f = galleryMediaCardState.aspectRatio;
        }
        if ((i & 16) != 0) {
            z = galleryMediaCardState.isEntitled;
        }
        if ((i & 32) != 0) {
            str3 = galleryMediaCardState.accessibilityLabel;
        }
        boolean z2 = z;
        String str4 = str3;
        return galleryMediaCardState.copy(str, mediaType, str2, f, z2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEntitled() {
        return this.isEntitled;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    public final GalleryMediaCardState copy(@NotNull String guestMediaId, @NotNull MediaType mediaType, @NotNull String thumbnailUrl, float aspectRatio, boolean isEntitled, @NotNull String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(guestMediaId, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        return new GalleryMediaCardState(guestMediaId, mediaType, thumbnailUrl, aspectRatio, isEntitled, accessibilityLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryMediaCardState)) {
            return false;
        }
        GalleryMediaCardState galleryMediaCardState = (GalleryMediaCardState) other;
        return Intrinsics.areEqual(this.guestMediaId, galleryMediaCardState.guestMediaId) && this.mediaType == galleryMediaCardState.mediaType && Intrinsics.areEqual(this.thumbnailUrl, galleryMediaCardState.thumbnailUrl) && Float.compare(this.aspectRatio, galleryMediaCardState.aspectRatio) == 0 && this.isEntitled == galleryMediaCardState.isEntitled && Intrinsics.areEqual(this.accessibilityLabel, galleryMediaCardState.accessibilityLabel);
    }

    @NotNull
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        return (((((((((this.guestMediaId.hashCode() * 31) + this.mediaType.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31) + Float.hashCode(this.aspectRatio)) * 31) + Boolean.hashCode(this.isEntitled)) * 31) + this.accessibilityLabel.hashCode();
    }

    public final boolean isEntitled() {
        return this.isEntitled;
    }

    @NotNull
    public String toString() {
        return "GalleryMediaCardState(guestMediaId=" + this.guestMediaId + ", mediaType=" + this.mediaType + ", thumbnailUrl=" + this.thumbnailUrl + ", aspectRatio=" + this.aspectRatio + ", isEntitled=" + this.isEntitled + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }
}
