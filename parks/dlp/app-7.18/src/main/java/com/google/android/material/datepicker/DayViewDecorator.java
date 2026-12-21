package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public abstract class DayViewDecorator implements Parcelable {
    @Nullable
    public ColorStateList getBackgroundColor(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableBottom(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableLeft(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableRight(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableTop(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @Nullable
    public CharSequence getContentDescription(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2, @Nullable CharSequence charSequence) {
        return charSequence;
    }

    @Nullable
    public ColorStateList getTextColor(@NonNull Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    public void initialize(@NonNull Context context) {
    }
}
