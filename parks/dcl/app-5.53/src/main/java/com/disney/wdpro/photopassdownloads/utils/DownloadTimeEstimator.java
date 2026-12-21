package com.disney.wdpro.photopassdownloads.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: DownloadTimeEstimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/utils/DownloadTimeEstimator;", "", "<init>", "()V", "startTime", "", "elapsedTime", "totalFiles", "", "downloadedFiles", "start", "", "update", "downloaded", "estimateRemainingMinutes", "clear", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadTimeEstimator {
    private int downloadedFiles;
    private long elapsedTime;
    private long startTime;
    private int totalFiles;

    public final void start() {
        clear();
        this.startTime = System.currentTimeMillis();
    }

    public final void update(int downloaded, int totalFiles) {
        if (this.startTime == 0) {
            this.startTime = System.currentTimeMillis();
        }
        this.totalFiles = totalFiles;
        this.downloadedFiles = downloaded;
        this.elapsedTime = System.currentTimeMillis() - this.startTime;
    }

    public final long estimateRemainingMinutes() {
        int i = this.downloadedFiles;
        if (i == 0) {
            return 0L;
        }
        long j = (this.elapsedTime / ((long) i)) * ((long) (this.totalFiles - i));
        if (j <= 0) {
            return 0L;
        }
        if (j < 60000) {
            return 1L;
        }
        return j / ((long) 60000);
    }

    public final void clear() {
        this.startTime = 0L;
        this.totalFiles = 0;
        this.downloadedFiles = 0;
        this.elapsedTime = 0L;
    }
}
