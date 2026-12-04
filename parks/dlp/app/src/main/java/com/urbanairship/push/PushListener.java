package com.urbanairship.push;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface PushListener {
    @WorkerThread
    void onPushReceived(@NonNull PushMessage pushMessage, boolean z);
}
