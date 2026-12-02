package com.disney.messaging.mobile.android.lib.hook;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.model.errors.MissingApplicationContextError;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class UmContextHolder {
    private static Context context;

    public static void setContext(Context context2) {
        context = context2;
    }

    public static Context getContext() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        throw new MissingApplicationContextError();
    }
}
