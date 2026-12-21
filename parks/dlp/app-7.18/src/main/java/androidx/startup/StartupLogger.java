package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class StartupLogger {
    public static void i(@NonNull String str) {
        Log.i("StartupLogger", str);
    }

    public static void w(@NonNull String str) {
        Log.w("StartupLogger", str);
    }

    public static void e(@NonNull String str, @Nullable Throwable th) {
        Log.e("StartupLogger", str, th);
    }
}
