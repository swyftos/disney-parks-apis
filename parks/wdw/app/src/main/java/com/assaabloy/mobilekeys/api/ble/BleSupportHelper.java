package com.assaabloy.mobilekeys.api.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class BleSupportHelper {
    private static final Log4KeysLogger LOGGER;

    static {
        Intrinsics.checkNotNullParameter(BleSupportHelper.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {BleSupportHelper.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 705, 42 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 4769), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private BleSupportHelper() {
    }

    public static int getBleAdapterState(Context context) {
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        if (adapter == null) {
            return -1;
        }
        return adapter.getState();
    }

    public static boolean hardwareSupportsBle(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static boolean hasBlePermission(Context context) {
        return hasBlePermission(context, BluetoothMode.DUAL);
    }

    public static boolean hasPermission(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean isBleEnabled(Context context) {
        return isBleEnabled(context, false);
    }

    public static boolean supportsBle(Context context) {
        boolean zHardwareSupportsBle = hardwareSupportsBle(context);
        LOGGER.trace("Hardware support: {}", Boolean.valueOf(zHardwareSupportsBle));
        return zHardwareSupportsBle;
    }

    public static boolean supportsGyro(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.sensor.gyroscope");
    }

    public static boolean hasBlePermission(Context context, BluetoothMode bluetoothMode) {
        if (Build.VERSION.SDK_INT < 31) {
            return hasPermission(context, "android.permission.ACCESS_FINE_LOCATION") & (hasPermission(context, "android.permission.ACCESS_COARSE_LOCATION") || hasPermission(context, "android.permission.ACCESS_FINE_LOCATION")) & hasPermission(context, "android.permission.BLUETOOTH") & hasPermission(context, "android.permission.BLUETOOTH_ADMIN");
        }
        boolean zHasPermission = hasPermission(context, "android.permission.BLUETOOTH_CONNECT");
        if (bluetoothMode.central) {
            zHasPermission &= hasPermission(context, "android.permission.BLUETOOTH_SCAN");
        }
        return bluetoothMode.peripheral ? hasPermission(context, "android.permission.BLUETOOTH_ADVERTISE") & zHasPermission : zHasPermission;
    }

    public static boolean isBleEnabled(Context context, boolean z) {
        boolean zHasPermission;
        boolean z2 = false;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                zHasPermission = hasPermission(context, "android.permission.BLUETOOTH_CONNECT");
                if (z) {
                    zHasPermission &= hasPermission(context, "android.permission.BLUETOOTH_ADVERTISE");
                }
            } else {
                zHasPermission = hasPermission(context, "android.permission.BLUETOOTH");
            }
            if (!zHasPermission) {
                return false;
            }
            BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
            boolean z3 = adapter != null && adapter.isEnabled();
            if (!z || !z3) {
                return z3;
            }
            try {
                return adapter.getBluetoothLeAdvertiser() != null;
            } catch (SecurityException unused) {
                z2 = z3;
            }
        } catch (SecurityException unused2) {
        }
        LOGGER.warn("SecurityException working accessing bluetooth");
        return z2;
    }
}
