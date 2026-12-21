package com.urbanairship.permission;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import com.urbanairship.UALog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class SinglePermissionDelegate implements PermissionDelegate {
    private final String permission;

    public SinglePermissionDelegate(@NonNull String str) {
        this.permission = str;
    }

    @Override // com.urbanairship.permission.PermissionDelegate
    @NonNull
    public void checkPermissionStatus(@NonNull Context context, @NonNull Consumer<PermissionStatus> consumer) {
        try {
            if (ContextCompat.checkSelfPermission(context, this.permission) == 0) {
                consumer.accept(PermissionStatus.GRANTED);
            } else {
                consumer.accept(PermissionStatus.DENIED);
            }
        } catch (Exception e) {
            UALog.e(e, "Failed to get permission status.", new Object[0]);
            consumer.accept(PermissionStatus.NOT_DETERMINED);
        }
    }

    @Override // com.urbanairship.permission.PermissionDelegate
    public void requestPermission(@NonNull Context context, @NonNull Consumer<PermissionRequestResult> consumer) {
        PermissionsActivity.requestPermission(context, this.permission, consumer);
    }
}
