package com.tagcommander.lib.core;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCCoreInitialisation {
    public TCCoreInitialisation(Context context) {
        TCLogger.getInstance();
        TCNetworkManager.getInstance().registerContextAndListeners(context);
        TCCoreVariables.getInstance().setContext(context);
    }
}
