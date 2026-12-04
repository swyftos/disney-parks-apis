package com.contentsquare.android.sdk;

import android.os.Looper;
import androidx.annotation.AnyThread;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0320w7 {
    @AnyThread
    public static boolean a() {
        return Looper.getMainLooper().isCurrentThread();
    }
}
