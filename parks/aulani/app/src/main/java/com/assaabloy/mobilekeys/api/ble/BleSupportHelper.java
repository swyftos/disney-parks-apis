package com.assaabloy.mobilekeys.api.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.reflect.InvocationTargetException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BleSupportHelper {
    private static final Logger LOGGER = LoggerFactory.getLogger(BleSupportHelper.class);

    private BleSupportHelper() {
    }

    public static int getBleAdapterState(Context context) {
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        if (adapter == null) {
            return -1;
        }
        return adapter.getState();
    }

    public static boolean hardwareSupportsBle(Context context) throws Throwable {
        try {
            return ((PackageManager) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("z\u0007{\t\u0005}w@t\u007f}\u0003rz\u007f8Lwuzj|w", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053498), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682820))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("Y_If\u001del}eS\"y8V\u0013Q\u0003", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682950), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079815)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317489)), new Class[0]).invoke(context, new Object[0])).hasSystemFeature("android.hardware.bluetooth_le");
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static boolean hasBlePermission(Context context) {
        return hasBlePermission(context, BluetoothMode.DUAL);
    }

    public static boolean hasBlePermission(Context context, BluetoothMode bluetoothMode) {
        boolean zHasPermission = hasPermission(context, "android.permission.BLUETOOTH_CONNECT");
        if (bluetoothMode.central) {
            zHasPermission &= hasPermission(context, "android.permission.BLUETOOTH_SCAN");
        }
        return bluetoothMode.peripheral ? hasPermission(context, "android.permission.BLUETOOTH_ADVERTISE") & zHasPermission : zHasPermission;
    }

    public static final boolean hasPermission(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean isBleEnabled(Context context) {
        return isBleEnabled(context, false);
    }

    public static boolean isBleEnabled(Context context, boolean z) {
        try {
            boolean zHasPermission = hasPermission(context, "android.permission.BLUETOOTH_CONNECT");
            if (z) {
                zHasPermission &= hasPermission(context, "android.permission.BLUETOOTH_ADVERTISE");
            }
            if (!zHasPermission) {
                return false;
            }
            BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
            boolean z2 = adapter != null && adapter.isEnabled();
            if (!z || !z2) {
                return z2;
            }
            try {
                return adapter.getBluetoothLeAdvertiser() != null;
            } catch (SecurityException unused) {
                return z2;
            }
        } catch (SecurityException unused2) {
            return false;
        }
    }

    public static boolean supportsBle(Context context) throws Throwable {
        boolean zHardwareSupportsBle = hardwareSupportsBle(context);
        Boolean.valueOf(zHardwareSupportsBle);
        return zHardwareSupportsBle;
    }

    public static boolean supportsGyro(Context context) throws Throwable {
        try {
            return ((PackageManager) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F("codqmf`)]hfk[ch!5`^cSe`", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053488), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079736)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317493))).getMethod(χχχχξχχ.ЏЏЏЏ040F040F040F("mjxScdk`ebI\\hZ_\\h", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079783)), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079834))), new Class[0]).invoke(context, new Object[0])).hasSystemFeature("android.hardware.sensor.gyroscope");
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
