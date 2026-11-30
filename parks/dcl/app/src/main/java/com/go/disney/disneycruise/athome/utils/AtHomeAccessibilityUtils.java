package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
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
