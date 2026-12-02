package com.disney.cruise.disneycruise.settings;

import android.content.Context;
import android.content.Intent;
import com.disney.cruise.disneycruise.log.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class EmoFinishUnzipIntentHelper {
    public static void notifyFinishUnzip(Context context) {
        if (context != null) {
            Intent intent = new Intent("EmoFinishUnzipIntentHelper.Intent.Action");
            Logger.i(Logger.Tag.EMO, "EmoFinishUnzipIntentHelper.notifyUnzip", new Object[0]);
            context.sendBroadcast(intent);
        }
    }
}
