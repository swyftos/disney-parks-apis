package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.util.UmLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class TaskExecutor {
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    public synchronized void runTask(Runnable runnable) {
        UmLog.status("Task Queued", new Object[0]);
        this.executorService.submit(runnable);
    }
}
