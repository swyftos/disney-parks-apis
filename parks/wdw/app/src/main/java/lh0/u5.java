package lh0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.disney.wdpro.facility.model.LinkTabModule;
import com.microblink.blinkcard.hardware.camera.CameraType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u5 {
    public static boolean a(CameraType cameraType, Context context) {
        String str;
        CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService(LinkTabModule.CAMERA_TAB_KEY);
        if (cameraManager == null) {
            com.microblink.blinkcard.util.b.b(j0.class, "Cannot obtain camera manager from context!", new Object[0]);
            return false;
        }
        String strB = b(cameraManager, cameraType);
        if (strB == null) {
            com.microblink.blinkcard.util.b.b(j0.class, "Cannot obtain information for camera type {}", cameraType);
            return false;
        }
        Integer num = (Integer) cameraManager.getCameraCharacteristics(strB).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num == null) {
            com.microblink.blinkcard.util.b.a(j0.class, "Supported hardware level is 'null'", new Object[0]);
            return false;
        }
        if (num.intValue() == 1) {
            str = "full";
        } else {
            str = num.intValue() == 0 ? "limited" : "legacy";
        }
        com.microblink.blinkcard.util.b.a(j0.class, "Camera 2 supported HW level is '{}'", str);
        return num.intValue() != 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        if (r6 != null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(CameraManager cameraManager, CameraType cameraType) {
        try {
            String str = null;
            String str2 = null;
            for (String str3 : cameraManager.getCameraIdList()) {
                try {
                    Integer num = (Integer) cameraManager.getCameraCharacteristics(str3).get(CameraCharacteristics.LENS_FACING);
                    if (num == null) {
                        com.microblink.blinkcard.util.b.l(j0.class, "Obtained null value for lens facing info. This is a bug in device!", new Object[0]);
                        return null;
                    }
                    if (num.intValue() == 0) {
                        if (str2 == null) {
                            str2 = str3;
                        }
                    } else if (num.intValue() == 1 && str == null) {
                        str = str3;
                    }
                } catch (CameraAccessException e) {
                    com.microblink.blinkcard.util.b.c(j0.class, e, "Unable to access camera with ID " + str3 + ". Skipping it...", new Object[0]);
                } catch (AssertionError unused) {
                    com.microblink.blinkcard.util.b.l(j0.class, "There was assertion error when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (NullPointerException unused2) {
                    com.microblink.blinkcard.util.b.l(j0.class, "There was a NullPointerException when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (NumberFormatException unused3) {
                    com.microblink.blinkcard.util.b.l(j0.class, "There was a NumberFormatException when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (Throwable th) {
                    com.microblink.blinkcard.util.b.m(j0.class, th, "There was unhandled exception when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                }
            }
            if (cameraType != CameraType.CAMERA_DEFAULT) {
                if (cameraType != CameraType.CAMERA_BACKFACE) {
                    if (cameraType != CameraType.CAMERA_FRONTFACE) {
                        return null;
                    }
                    return str2;
                }
                return str;
            }
        } catch (AssertionError unused4) {
            com.microblink.blinkcard.util.b.l(j0.class, "There was assertion error when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (NullPointerException unused5) {
            com.microblink.blinkcard.util.b.l(j0.class, "There was a NullPointerException when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (NumberFormatException unused6) {
            com.microblink.blinkcard.util.b.l(j0.class, "There was a NumberFormatException when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (Throwable th2) {
            com.microblink.blinkcard.util.b.m(j0.class, th2, "There was unhandled exception when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        }
    }

    public static boolean c(CameraType cameraType, Context context) {
        CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService(LinkTabModule.CAMERA_TAB_KEY);
        boolean z = false;
        if (cameraManager == null) {
            com.microblink.blinkcard.util.b.b(j0.class, "Cannot obtain camera manager from context!", new Object[0]);
            return false;
        }
        try {
            String strB = b(cameraManager, cameraType);
            if (strB == null) {
                com.microblink.blinkcard.util.b.b(j0.class, "Cannot obtain information for camera type {}", cameraType);
                return false;
            }
            Float f = (Float) cameraManager.getCameraCharacteristics(strB).get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            if (f != null) {
                com.microblink.blinkcard.util.b.g(j0.class, "{} minimum focus distance: {}", cameraType, f);
                if (f.floatValue() == 0.0f) {
                    z = true;
                }
            }
            return !z;
        } catch (CameraAccessException unused) {
            return false;
        }
    }
}
