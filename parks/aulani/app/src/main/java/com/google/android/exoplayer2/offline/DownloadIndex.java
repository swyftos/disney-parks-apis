package com.google.android.exoplayer2.offline;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface DownloadIndex {
    Download getDownload(String str) throws IOException;

    DownloadCursor getDownloads(int... iArr) throws IOException;
}
