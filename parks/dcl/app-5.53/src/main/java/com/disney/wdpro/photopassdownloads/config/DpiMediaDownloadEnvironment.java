package com.disney.wdpro.photopassdownloads.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: DpiMediaDownloadEnvironment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "", "getDpiBulkDownloadsBaseUrl", "", "getBulkMediaDownloadsPath", "getDpiBulkParallelDownloadsCount", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DpiMediaDownloadEnvironment {
    String getBulkMediaDownloadsPath();

    String getDpiBulkDownloadsBaseUrl();

    int getDpiBulkParallelDownloadsCount();
}
