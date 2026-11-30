package com.disney.wdpro.mstemplate.listener;

import androidx.core.app.NotificationCompat;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mstemplate/listener/DownloadListener;", "", "onStart", "", "contentLength", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "onError", "onFinish", "file", "Ljava/io/File;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DownloadListener {
    void onError();

    void onFinish(File file);

    void onProgress(long progress);

    void onStart(long contentLength);
}
