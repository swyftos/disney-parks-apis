package com.disney.cruise.disneycruise.settings;

import android.content.Context;
import android.content.Intent;
import com.disney.cruise.disneycruise.log.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EmoFinishUnzipIntentHelper {
    public static void notifyFinishUnzip(Context context) {
        if (context != null) {
            Intent intent = new Intent("EmoFinishUnzipIntentHelper.Intent.Action");
            Logger.i(Logger.Tag.EMO, "EmoFinishUnzipIntentHelper.notifyUnzip", new Object[0]);
            context.sendBroadcast(intent);
        }
    }
}
