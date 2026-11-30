package com.disney.wdpro.photopasslib.gallery.ui.model;

import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "", "mediaToDownload", "", "notificationUrl", PhotoPassNewRelic.DownloadMetrics.MEDIA_ID, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "mediaResolution", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "mediaGuestAction", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;", "captureDate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;J)V", "getMediaToDownload", "()Ljava/lang/String;", "getNotificationUrl", "getMediaId", "getGuestMediaId", "getMimeType", "getMediaResolution", "getMediaType", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "getMediaGuestAction", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;", "getCaptureDate", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MediaWorker {
    public static final int $stable = 0;
    private final long captureDate;

    @NotNull
    private final String guestMediaId;

    @NotNull
    private final PhotoPassDetailFragment.MediaGuestAction mediaGuestAction;

    @NotNull
    private final String mediaId;

    @NotNull
    private final String mediaResolution;

    @NotNull
    private final String mediaToDownload;

    @NotNull
    private final MediaType mediaType;

    @NotNull
    private final String mimeType;

    @NotNull
    private final String notificationUrl;

    public MediaWorker(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull MediaType mediaType, @NotNull PhotoPassDetailFragment.MediaGuestAction mediaGuestAction, long j) {
        Intrinsics.checkNotNullParameter(str, "mediaToDownload");
        Intrinsics.checkNotNullParameter(str2, "notificationUrl");
        Intrinsics.checkNotNullParameter(str3, PhotoPassNewRelic.DownloadMetrics.MEDIA_ID);
        Intrinsics.checkNotNullParameter(str4, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(str5, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
        Intrinsics.checkNotNullParameter(str6, "mediaResolution");
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(mediaGuestAction, "mediaGuestAction");
        this.mediaToDownload = str;
        this.notificationUrl = str2;
        this.mediaId = str3;
        this.guestMediaId = str4;
        this.mimeType = str5;
        this.mediaResolution = str6;
        this.mediaType = mediaType;
        this.mediaGuestAction = mediaGuestAction;
        this.captureDate = j;
    }

    public static /* synthetic */ MediaWorker copy$default(MediaWorker mediaWorker, String str, String str2, String str3, String str4, String str5, String str6, MediaType mediaType, PhotoPassDetailFragment.MediaGuestAction mediaGuestAction, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaWorker.mediaToDownload;
        }
        if ((i & 2) != 0) {
            str2 = mediaWorker.notificationUrl;
        }
        if ((i & 4) != 0) {
            str3 = mediaWorker.mediaId;
        }
        if ((i & 8) != 0) {
            str4 = mediaWorker.guestMediaId;
        }
        if ((i & 16) != 0) {
            str5 = mediaWorker.mimeType;
        }
        if ((i & 32) != 0) {
            str6 = mediaWorker.mediaResolution;
        }
        if ((i & 64) != 0) {
            mediaType = mediaWorker.mediaType;
        }
        if ((i & 128) != 0) {
            mediaGuestAction = mediaWorker.mediaGuestAction;
        }
        if ((i & 256) != 0) {
            j = mediaWorker.captureDate;
        }
        long j2 = j;
        MediaType mediaType2 = mediaType;
        PhotoPassDetailFragment.MediaGuestAction mediaGuestAction2 = mediaGuestAction;
        String str7 = str5;
        String str8 = str6;
        return mediaWorker.copy(str, str2, str3, str4, str7, str8, mediaType2, mediaGuestAction2, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMediaToDownload() {
        return this.mediaToDownload;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNotificationUrl() {
        return this.notificationUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMediaResolution() {
        return this.mediaResolution;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PhotoPassDetailFragment.MediaGuestAction getMediaGuestAction() {
        return this.mediaGuestAction;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    public final MediaWorker copy(@NotNull String mediaToDownload, @NotNull String notificationUrl, @NotNull String mediaId, @NotNull String guestMediaId, @NotNull String mimeType, @NotNull String mediaResolution, @NotNull MediaType mediaType, @NotNull PhotoPassDetailFragment.MediaGuestAction mediaGuestAction, long captureDate) {
        Intrinsics.checkNotNullParameter(mediaToDownload, "mediaToDownload");
        Intrinsics.checkNotNullParameter(notificationUrl, "notificationUrl");
        Intrinsics.checkNotNullParameter(mediaId, PhotoPassNewRelic.DownloadMetrics.MEDIA_ID);
        Intrinsics.checkNotNullParameter(guestMediaId, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(mimeType, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
        Intrinsics.checkNotNullParameter(mediaResolution, "mediaResolution");
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(mediaGuestAction, "mediaGuestAction");
        return new MediaWorker(mediaToDownload, notificationUrl, mediaId, guestMediaId, mimeType, mediaResolution, mediaType, mediaGuestAction, captureDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaWorker)) {
            return false;
        }
        MediaWorker mediaWorker = (MediaWorker) other;
        return Intrinsics.areEqual(this.mediaToDownload, mediaWorker.mediaToDownload) && Intrinsics.areEqual(this.notificationUrl, mediaWorker.notificationUrl) && Intrinsics.areEqual(this.mediaId, mediaWorker.mediaId) && Intrinsics.areEqual(this.guestMediaId, mediaWorker.guestMediaId) && Intrinsics.areEqual(this.mimeType, mediaWorker.mimeType) && Intrinsics.areEqual(this.mediaResolution, mediaWorker.mediaResolution) && this.mediaType == mediaWorker.mediaType && this.mediaGuestAction == mediaWorker.mediaGuestAction && this.captureDate == mediaWorker.captureDate;
    }

    public final long getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    public final PhotoPassDetailFragment.MediaGuestAction getMediaGuestAction() {
        return this.mediaGuestAction;
    }

    @NotNull
    public final String getMediaId() {
        return this.mediaId;
    }

    @NotNull
    public final String getMediaResolution() {
        return this.mediaResolution;
    }

    @NotNull
    public final String getMediaToDownload() {
        return this.mediaToDownload;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final String getNotificationUrl() {
        return this.notificationUrl;
    }

    public int hashCode() {
        return (((((((((((((((this.mediaToDownload.hashCode() * 31) + this.notificationUrl.hashCode()) * 31) + this.mediaId.hashCode()) * 31) + this.guestMediaId.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.mediaResolution.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.mediaGuestAction.hashCode()) * 31) + Long.hashCode(this.captureDate);
    }

    @NotNull
    public String toString() {
        return "MediaWorker(mediaToDownload=" + this.mediaToDownload + ", notificationUrl=" + this.notificationUrl + ", mediaId=" + this.mediaId + ", guestMediaId=" + this.guestMediaId + ", mimeType=" + this.mimeType + ", mediaResolution=" + this.mediaResolution + ", mediaType=" + this.mediaType + ", mediaGuestAction=" + this.mediaGuestAction + ", captureDate=" + this.captureDate + ")";
    }
}
