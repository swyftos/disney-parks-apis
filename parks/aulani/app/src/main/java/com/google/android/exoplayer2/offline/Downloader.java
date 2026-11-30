package com.google.android.exoplayer2.offline;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface Downloader {

    public interface ProgressListener {
        void onProgress(long j, long j2, float f);
    }

    void cancel();

    void download(ProgressListener progressListener) throws InterruptedException, IOException;

    void remove();
}
