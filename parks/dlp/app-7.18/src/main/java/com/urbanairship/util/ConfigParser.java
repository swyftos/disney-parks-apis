package com.urbanairship.util;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ConfigParser {
    boolean getBoolean(@NonNull String str, boolean z);

    int getColor(@NonNull String str, @ColorInt int i);

    int getCount();

    int getDrawableResourceId(@NonNull String str);

    int getInt(@NonNull String str, int i);

    long getLong(@NonNull String str, long j);

    @Nullable
    String getName(int i) throws IndexOutOfBoundsException;

    int getRawResourceId(@NonNull String str);

    @Nullable
    String getString(@NonNull String str);

    @NonNull
    String getString(@NonNull String str, @NonNull String str2);

    @Nullable
    String[] getStringArray(@NonNull String str);
}
