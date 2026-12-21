package com.urbanairship.util;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ViewUtils {
    public static void applyTextStyle(@NonNull Context context, @NonNull TextView textView, @StyleRes int i) {
        if (i != 0) {
            textView.setTextAppearance(i);
        }
    }
}
