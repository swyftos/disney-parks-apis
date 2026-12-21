package com.microblink.blinkcard.fragment.overlay.reticle;

import android.content.Context;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RetryDialogStrings {
    public final String message;
    public final String retryButton;
    public final String title;

    public RetryDialogStrings(String str, String str2, String str3) {
        this.title = str;
        this.message = str2;
        this.retryButton = str3;
    }

    public RetryDialogStrings(Context context, int i, int i2, int i3) {
        this.title = context.getString(i);
        this.message = context.getString(i2);
        this.retryButton = context.getString(i3);
    }
}
