package com.disney.wdpro.photopassdownloads.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DownloadStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "", "<init>", "()V", "Downloading", "Completed", "Failed", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Completed;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Downloading;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Failed;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DownloadStatus {
    public /* synthetic */ DownloadStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: DownloadStatus.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Downloading;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "", "progress", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getProgress", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Downloading extends DownloadStatus {
        private final int progress;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Downloading) && this.progress == ((Downloading) other).progress;
        }

        public int hashCode() {
            return Integer.hashCode(this.progress);
        }

        public String toString() {
            return "Downloading(progress=" + this.progress + ")";
        }

        public Downloading(int i) {
            super(null);
            this.progress = i;
        }

        public final int getProgress() {
            return this.progress;
        }
    }

    private DownloadStatus() {
    }

    /* JADX INFO: compiled from: DownloadStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Completed;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Completed extends DownloadStatus {
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DownloadStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus$Failed;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends DownloadStatus {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }
    }
}
