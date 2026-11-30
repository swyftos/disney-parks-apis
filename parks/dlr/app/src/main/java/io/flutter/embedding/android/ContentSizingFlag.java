package io.flutter.embedding.android;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.snap.camerakit.internal.n36;
import io.flutter.Log;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class ContentSizingFlag {
    private static final boolean DEFAULT = false;
    private static final String ENABLE_CONTENT_SIZING = "io.flutter.embedding.android.EnableContentSizing";
    private static final String TAG = "ContentSizingFlag";

    ContentSizingFlag() {
    }

    static boolean isEnabled(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER).metaData;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Could not get metadata", e);
            bundle = null;
        }
        if (bundle != null) {
            return bundle.getBoolean(ENABLE_CONTENT_SIZING, false);
        }
        return false;
    }
}
