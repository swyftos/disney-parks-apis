package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface AirshipChannelListener {
    @WorkerThread
    void onChannelCreated(@NonNull String str);
}
