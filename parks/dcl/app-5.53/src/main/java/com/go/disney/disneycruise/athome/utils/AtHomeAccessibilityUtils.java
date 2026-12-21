package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AtHomeAccessibilityUtils {
    private AtHomeAccessibilityUtils() {
    }

    public static void setViewContentDescription(Context context, View view, int fieldDescription, int emptyDescription, int descriptionWithValue, String value) {
        setViewContentDescription(context, view, context.getString(fieldDescription), emptyDescription, descriptionWithValue, value);
    }

    public static void setViewContentDescription(Context context, View view, String fieldDescription, int emptyDescription, int descriptionWithValue, String value) {
        if (android.text.TextUtils.isEmpty(value)) {
            view.setContentDescription(context.getString(emptyDescription, fieldDescription));
        } else {
            view.setContentDescription(context.getString(descriptionWithValue, fieldDescription, value));
        }
    }
}
