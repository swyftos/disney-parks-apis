package com.disney.messaging.mobile.android.lib.config;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;

/* JADX INFO: loaded from: classes3.dex */
public class ContextProvider {
    public Context getApplicationContext() {
        return UmContextHolder.getContext();
    }
}
