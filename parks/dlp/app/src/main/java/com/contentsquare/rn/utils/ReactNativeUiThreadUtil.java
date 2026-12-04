package com.contentsquare.rn.utils;

import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public class ReactNativeUiThreadUtil {
    public void runOnUiThread(Runnable runnable) {
        UiThreadUtil.runOnUiThread(runnable);
    }

    public boolean isOnUiThread() {
        return UiThreadUtil.isOnUiThread();
    }
}
