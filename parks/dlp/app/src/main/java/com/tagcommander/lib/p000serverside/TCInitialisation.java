package com.tagcommander.lib.p000serverside;

import android.content.Context;
import com.tagcommander.lib.core.TCCoreInitialisation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class TCInitialisation {
    public TCInitialisation(Context context) {
        new TCCoreInitialisation(context);
        TCPredefinedVariables.getInstance().setContext(context);
    }
}
