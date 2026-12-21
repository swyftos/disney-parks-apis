package com.disney.wdpro.commons.permissions;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/permissions/Permissions;", "", "", "permissionName", "analyticsName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getPermissionName", "()Ljava/lang/String;", "getAnalyticsName", "Companion", "LOCATION_COURSE", "LOCATION", "BACKGROUND_LOCATION", "CAMERA", "STORAGE", "ACCOUNTS", "BLUETOOTH_SCAN", "BLUETOOTH_CONNECT", "BLUETOOTH_ADVERTISE", "MICROPHONE", "NOTIFICATIONS", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum Permissions {
    LOCATION_COURSE("android.permission.ACCESS_COARSE_LOCATION", "Location"),
    LOCATION("android.permission.ACCESS_FINE_LOCATION", "Location"),
    BACKGROUND_LOCATION("android.permission.ACCESS_BACKGROUND_LOCATION", "BackgroundLocation"),
    CAMERA("android.permission.CAMERA", "Camera"),
    STORAGE("android.permission.WRITE_EXTERNAL_STORAGE", "Storage"),
    ACCOUNTS("android.permission.GET_ACCOUNTS", "Accounts"),
    BLUETOOTH_SCAN("android.permission.BLUETOOTH_SCAN", "Bluetooth scan"),
    BLUETOOTH_CONNECT("android.permission.BLUETOOTH_CONNECT", "Bluetooth connect"),
    BLUETOOTH_ADVERTISE("android.permission.BLUETOOTH_ADVERTISE", "Bluetooth advertise"),
    MICROPHONE("android.permission.RECORD_AUDIO", "Microphone"),
    NOTIFICATIONS("android.permission.POST_NOTIFICATIONS", "Notifications");

    private final String analyticsName;
    private final String permissionName;

    Permissions(String str, String str2) {
        this.permissionName = str;
        this.analyticsName = str2;
    }

    public final String getPermissionName() {
        return this.permissionName;
    }
}
