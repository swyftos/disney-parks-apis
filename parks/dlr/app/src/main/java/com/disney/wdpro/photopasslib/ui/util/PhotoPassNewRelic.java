package com.disney.wdpro.photopasslib.ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassNewRelic;", "", "<init>", "()V", "EVENT_NAME_SAVE", "", "EVENT_TYPE_DOWNLOAD", "DownloadStatus", "DownloadMetrics", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassNewRelic {
    public static final int $stable = 0;

    @NotNull
    public static final String EVENT_NAME_SAVE = "SaveMedia";

    @NotNull
    public static final String EVENT_TYPE_DOWNLOAD = "PhotoPassMediaDownload";

    @NotNull
    public static final PhotoPassNewRelic INSTANCE = new PhotoPassNewRelic();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassNewRelic$DownloadMetrics;", "", "<init>", "()V", "DOWNLOAD_URL", "", "MEDIA_ID", "GUEST_MEDIA_ID", "DOWNLOAD_STATUS", "MEDIA_TYPE", "MIME_TYPE", "RESOLUTION", "DOWNLOAD_NOTIF_URL", "GUEST_SWID", "REQUEST_ID", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DownloadMetrics {
        public static final int $stable = 0;

        @NotNull
        public static final String DOWNLOAD_NOTIF_URL = "downloadNotificationUrl";

        @NotNull
        public static final String DOWNLOAD_STATUS = "status";

        @NotNull
        public static final String DOWNLOAD_URL = "download_url";

        @NotNull
        public static final String GUEST_MEDIA_ID = "guestMediaId";

        @NotNull
        public static final String GUEST_SWID = "swid";

        @NotNull
        public static final DownloadMetrics INSTANCE = new DownloadMetrics();

        @NotNull
        public static final String MEDIA_ID = "mediaId";

        @NotNull
        public static final String MEDIA_TYPE = "mediaType";

        @NotNull
        public static final String MIME_TYPE = "mimeType";

        @NotNull
        public static final String REQUEST_ID = "requestId";

        @NotNull
        public static final String RESOLUTION = "resolution";

        private DownloadMetrics() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassNewRelic$DownloadStatus;", "", "<init>", "()V", "ENQUEUED", "", "RUNNING", "CANCELLED", "FAILED", "COMPLETED", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DownloadStatus {
        public static final int $stable = 0;

        @NotNull
        public static final String CANCELLED = "Cancelled";

        @NotNull
        public static final String COMPLETED = "Completed";

        @NotNull
        public static final String ENQUEUED = "Enqueued";

        @NotNull
        public static final String FAILED = "Failed";

        @NotNull
        public static final DownloadStatus INSTANCE = new DownloadStatus();

        @NotNull
        public static final String RUNNING = "Running";

        private DownloadStatus() {
        }
    }

    private PhotoPassNewRelic() {
    }
}
