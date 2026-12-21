package com.disney.messaging.mobile.android.lib.config;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ContextProvider {
    public Context getApplicationContext() {
        return UmContextHolder.getContext();
    }
}
