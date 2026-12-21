package com.go.disney.disneycruise.util;

import android.app.Activity;
import android.content.SharedPreferences;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PermissionsHelper {
    private final Activity activity;
    private Callback callback;
    private final String permission;
    private final SharedPreferences prefs;
    private int requestCode;

    public interface Callback {
        void onPermissionDenied();

        void onPermissionDisabled();

        void onPermissionGranted();

        void onPermissionRationaleRequired();

        void onPermissionRequestRequired();
    }

    public PermissionsHelper(Activity activity, String str) {
        this(activity, str, activity.getSharedPreferences("permissionsHelper", 0));
    }

    private PermissionsHelper(Activity activity, String str, SharedPreferences sharedPreferences) {
        this.activity = activity;
        this.permission = str;
        this.prefs = sharedPreferences;
    }

    private boolean isPermissionGranted() {
        return ContextCompat.checkSelfPermission(this.activity, this.permission) == 0;
    }

    private boolean isPermissionRequestRequired() {
        return this.prefs.getBoolean(this.permission, true);
    }

    private void setPermissionAsRequested() {
        this.prefs.edit().putBoolean(this.permission, false).apply();
    }

    public void check(Callback callback) {
        if (!isPermissionGranted()) {
            if (isPermissionRequestRequired()) {
                callback.onPermissionRequestRequired();
                setPermissionAsRequested();
                return;
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(this.activity, this.permission)) {
                callback.onPermissionRationaleRequired();
                return;
            } else {
                callback.onPermissionDisabled();
                return;
            }
        }
        callback.onPermissionGranted();
    }

    public void request(int i, Callback callback) {
        this.requestCode = i;
        this.callback = callback;
        ActivityCompat.requestPermissions(this.activity, new String[]{this.permission}, i);
    }

    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) {
        if (this.requestCode == i) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.callback.onPermissionGranted();
            } else {
                this.callback.onPermissionDenied();
            }
        }
    }
}
