package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.util.UmLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class TaskExecutor {
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    public synchronized void runTask(Runnable runnable) {
        UmLog.status("Task Queued", new Object[0]);
        this.executorService.submit(runnable);
    }
}
