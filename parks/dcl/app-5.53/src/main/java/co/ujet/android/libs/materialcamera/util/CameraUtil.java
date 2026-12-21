package co.ujet.android.libs.materialcamera.util;

import android.content.Context;
import android.graphics.Color;
import android.hardware.Camera;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CameraUtil {
    public static String a(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d", Long.valueOf(timeUnit.toMinutes(j)), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))));
    }

    public static ArrayList a(FragmentActivity fragmentActivity, Camera.Parameters parameters) {
        List<String> supportedFlashModes;
        if (!fragmentActivity.getPackageManager().hasSystemFeature("android.hardware.camera.flash") || (supportedFlashModes = parameters.getSupportedFlashModes()) == null || (supportedFlashModes.size() == 1 && supportedFlashModes.get(0).equals("off"))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : supportedFlashModes) {
            str.getClass();
            switch (str) {
                case "on":
                    if (arrayList.contains(1)) {
                        break;
                    } else {
                        arrayList.add(1);
                        break;
                    }
                    break;
                case "off":
                    if (arrayList.contains(0)) {
                        break;
                    } else {
                        arrayList.add(0);
                        break;
                    }
                    break;
                case "auto":
                    if (arrayList.contains(2)) {
                        break;
                    } else {
                        arrayList.add(2);
                        break;
                    }
                    break;
            }
        }
        return arrayList;
    }

    public static ArrayList a(FragmentActivity fragmentActivity, CameraCharacteristics cameraCharacteristics) {
        Boolean bool;
        int[] iArr;
        if (!fragmentActivity.getPackageManager().hasSystemFeature("android.hardware.camera.flash") || (bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)) == null || !bool.booleanValue() || (iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) == null || (iArr.length == 1 && iArr[0] == 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        for (int i : iArr) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && !arrayList.contains(1)) {
                        arrayList.add(1);
                    }
                } else if (!arrayList.contains(2)) {
                    arrayList.add(2);
                }
            } else if (!arrayList.contains(0)) {
                arrayList.add(0);
            }
        }
        return arrayList;
    }

    public static boolean a(Context context, boolean z) {
        int i;
        if (context == null) {
            return false;
        }
        if (z && "samsung".equals(Build.MANUFACTURER.toLowerCase())) {
            return false;
        }
        if (!z && "huawei".equals(Build.MANUFACTURER.toLowerCase())) {
            return false;
        }
        try {
            CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService("camera");
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList.length != 0) {
                for (String str : cameraIdList) {
                    i = (str == null || str.trim().isEmpty() || ((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) ? 0 : i + 1;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean a() {
        return Build.BRAND.equalsIgnoreCase("chromium") && Build.MANUFACTURER.equalsIgnoreCase("chromium");
    }

    public static boolean a(int i) {
        return 1.0d - (((((double) Color.blue(i)) * 0.114d) + ((((double) Color.green(i)) * 0.587d) + (((double) Color.red(i)) * 0.299d))) / 255.0d) >= 0.5d;
    }
}
