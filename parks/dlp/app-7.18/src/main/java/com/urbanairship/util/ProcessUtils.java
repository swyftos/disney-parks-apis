package com.urbanairship.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ProcessUtils {
    public static boolean isMainProcess(@NonNull Application application) {
        String packageName = application.getApplicationInfo().processName;
        if (packageName == null) {
            packageName = application.getPackageName();
        }
        String processName = getProcessName(application);
        return processName != null && processName.equals(packageName);
    }

    @Nullable
    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static String getProcessName(@NonNull Context context) {
        return Application.getProcessName();
    }
}
