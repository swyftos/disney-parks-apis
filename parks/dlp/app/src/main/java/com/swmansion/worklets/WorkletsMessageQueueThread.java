package com.swmansion.worklets;

import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@DoNotStrip
public class WorkletsMessageQueueThread extends WorkletsMessageQueueThreadBase {
    public boolean runOnQueue(Runnable runnable) {
        return this.messageQueueThread.runOnQueue(runnable);
    }

    public boolean isIdle() {
        return this.messageQueueThread.isIdle();
    }
}
