package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum a03 {
    CONTENT("lens_content"),
    REMOTE_ASSET("lens_remote_asset"),
    DEVICE_DEPENDENT_ASSET("lens_device_dependent_asset"),
    USER_GENERATED_ASSET("lens_user_generated_asset");

    private final String canonicalName;

    a03(String str) {
        this.canonicalName = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.canonicalName;
    }
}
