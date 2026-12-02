package com.disney.messaging.mobile.android.lib.config;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class ContextProvider {
    public Context getApplicationContext() {
        return UmContextHolder.getContext();
    }
}
