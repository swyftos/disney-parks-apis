package androidx.camera.core.impl;

import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class DeviceProperties {
    public static DeviceProperties create() {
        return create(Build.MANUFACTURER, Build.MODEL, Build.VERSION.SDK_INT);
    }

    public abstract String manufacturer();

    public abstract String model();

    public abstract int sdkVersion();

    public static DeviceProperties create(String str, String str2, int i6) {
        return new AutoValue_DeviceProperties(str, str2, i6);
    }
}
