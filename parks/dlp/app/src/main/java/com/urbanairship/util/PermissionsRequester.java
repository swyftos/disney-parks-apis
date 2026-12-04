package com.urbanairship.util;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface PermissionsRequester {
    @NonNull
    int[] requestPermissions(@NonNull Context context, @NonNull List<String> list);
}
