package com.disney.wdpro.photopassdownloads.data.db.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDownloadInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "", "", "mediaId", "mediaName", "url", "mimeType", "", "fileSize", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "state", "", "progress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaId", "getMediaName", "getUrl", "getMimeType", "J", "getFileSize", "()J", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "getState", "()Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadState;", "I", "getProgress", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MediaDownloadInfo {
    private final long fileSize;
    private final String mediaId;
    private final String mediaName;
    private final String mimeType;
    private final int progress;
    private final DownloadState state;
    private final String url;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDownloadInfo)) {
            return false;
        }
        MediaDownloadInfo mediaDownloadInfo = (MediaDownloadInfo) other;
        return Intrinsics.areEqual(this.mediaId, mediaDownloadInfo.mediaId) && Intrinsics.areEqual(this.mediaName, mediaDownloadInfo.mediaName) && Intrinsics.areEqual(this.url, mediaDownloadInfo.url) && Intrinsics.areEqual(this.mimeType, mediaDownloadInfo.mimeType) && this.fileSize == mediaDownloadInfo.fileSize && this.state == mediaDownloadInfo.state && this.progress == mediaDownloadInfo.progress;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.mediaId.hashCode() * 31) + this.mediaName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + Long.hashCode(this.fileSize)) * 31;
        DownloadState downloadState = this.state;
        return ((iHashCode + (downloadState == null ? 0 : downloadState.hashCode())) * 31) + Integer.hashCode(this.progress);
    }

    public String toString() {
        return "MediaDownloadInfo(mediaId=" + this.mediaId + ", mediaName=" + this.mediaName + ", url=" + this.url + ", mimeType=" + this.mimeType + ", fileSize=" + this.fileSize + ", state=" + this.state + ", progress=" + this.progress + ")";
    }

    public MediaDownloadInfo(String mediaId, String mediaName, String url, String mimeType, long j, DownloadState downloadState, int i) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(mediaName, "mediaName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.mediaId = mediaId;
        this.mediaName = mediaName;
        this.url = url;
        this.mimeType = mimeType;
        this.fileSize = j;
        this.state = downloadState;
        this.progress = i;
    }

    public /* synthetic */ MediaDownloadInfo(String str, String str2, String str3, String str4, long j, DownloadState downloadState, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, (i2 & 32) != 0 ? null : downloadState, (i2 & 64) != 0 ? 0 : i);
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getMediaName() {
        return this.mediaName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final DownloadState getState() {
        return this.state;
    }

    public final int getProgress() {
        return this.progress;
    }
}
