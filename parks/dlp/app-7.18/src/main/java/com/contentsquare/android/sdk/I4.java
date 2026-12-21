package com.contentsquare.android.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class I4 {
    @NonNull
    public static String a(@NonNull View view, String str) {
        Context context = view.getContext();
        int id = view.getId();
        long j = id;
        if (j == 16777215 || j == 0 || id == -1) {
            return str;
        }
        try {
            return context.getResources().getResourceEntryName(id);
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return str;
        }
    }
}
