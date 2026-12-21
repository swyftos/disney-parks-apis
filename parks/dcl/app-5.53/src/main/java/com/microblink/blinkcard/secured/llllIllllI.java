package com.microblink.blinkcard.secured;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class llllIllllI {
    public static boolean IlIllIlIIl(CameraType cameraType, Context context) {
        String str;
        CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService("camera");
        if (cameraManager == null) {
            Log.e(IIlIlIIlll.class, "Cannot obtain camera manager from context!", new Object[0]);
            return false;
        }
        String strLlIIlIlIIl = llIIlIlIIl(cameraManager, cameraType);
        if (strLlIIlIlIIl == null) {
            Log.e(IIlIlIIlll.class, "Cannot obtain information for camera type {}", cameraType);
            return false;
        }
        Integer num = (Integer) cameraManager.getCameraCharacteristics(strLlIIlIlIIl).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num == null) {
            Log.d(IIlIlIIlll.class, "Supported hardware level is 'null'", new Object[0]);
            return false;
        }
        if (num.intValue() == 1) {
            str = OTBannerHeightRatio.FULL;
        } else {
            str = num.intValue() == 0 ? "limited" : "legacy";
        }
        Log.d(IIlIlIIlll.class, "Camera 2 supported HW level is '{}'", str);
        return num.intValue() != 2;
    }

    public static boolean llIIlIlIIl(CameraType cameraType, Context context) {
        CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService("camera");
        boolean z = false;
        if (cameraManager == null) {
            Log.e(IIlIlIIlll.class, "Cannot obtain camera manager from context!", new Object[0]);
            return false;
        }
        try {
            String strLlIIlIlIIl = llIIlIlIIl(cameraManager, cameraType);
            if (strLlIIlIlIIl == null) {
                Log.e(IIlIlIIlll.class, "Cannot obtain information for camera type {}", cameraType);
                return false;
            }
            Float f = (Float) cameraManager.getCameraCharacteristics(strLlIIlIlIIl).get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            if (f != null) {
                Log.i(IIlIlIIlll.class, "{} minimum focus distance: {}", cameraType, f);
                if (f.floatValue() == 0.0f) {
                    z = true;
                }
            }
            return !z;
        } catch (CameraAccessException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        if (r6 != null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String llIIlIlIIl(CameraManager cameraManager, CameraType cameraType) {
        try {
            String str = null;
            String str2 = null;
            for (String str3 : cameraManager.getCameraIdList()) {
                try {
                    Integer num = (Integer) cameraManager.getCameraCharacteristics(str3).get(CameraCharacteristics.LENS_FACING);
                    if (num == null) {
                        Log.w(IIlIlIIlll.class, "Obtained null value for lens facing info. This is a bug in device!", new Object[0]);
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
                    Log.e(IIlIlIIlll.class, e, "Unable to access camera with ID " + str3 + ". Skipping it...", new Object[0]);
                } catch (AssertionError unused) {
                    Log.w(IIlIlIIlll.class, "There was assertion error when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (NullPointerException unused2) {
                    Log.w(IIlIlIIlll.class, "There was a NullPointerException when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (NumberFormatException unused3) {
                    Log.w(IIlIlIIlll.class, "There was a NumberFormatException when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
                    return null;
                } catch (Throwable th) {
                    Log.w(IIlIlIIlll.class, th, "There was unhandled exception when calling getCameraCharacteristics. This is probably a bug in device!", new Object[0]);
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
            Log.w(IIlIlIIlll.class, "There was assertion error when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (NullPointerException unused5) {
            Log.w(IIlIlIIlll.class, "There was a NullPointerException when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (NumberFormatException unused6) {
            Log.w(IIlIlIIlll.class, "There was a NumberFormatException when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        } catch (Throwable th2) {
            Log.w(IIlIlIIlll.class, th2, "There was unhandled exception when calling getCameraIdList. This is probably a bug in device!", new Object[0]);
            return null;
        }
    }
}
