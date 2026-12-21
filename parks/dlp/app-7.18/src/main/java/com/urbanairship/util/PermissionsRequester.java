package com.urbanairship.util;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface PermissionsRequester {
    @NonNull
    int[] requestPermissions(@NonNull Context context, @NonNull List<String> list);
}
