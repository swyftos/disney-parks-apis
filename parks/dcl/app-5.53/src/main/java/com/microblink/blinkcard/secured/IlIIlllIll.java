package com.microblink.blinkcard.secured;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIlllIll {
    public static final Semaphore lIIIIIllll = new Semaphore(1);
    public final IIIIlIlIll IlIllIlIIl;
    public com.microblink.blinkcard.view.IllIIIIllI IllIIIIllI;
    public final CameraManager IllIIIllII;
    public llIIllIlII lIlIIIIlIl;
    public CameraDevice llIIlIlIIl;
    public int llIIlIIlll = 1;
    public final IIlIIlIllI IIlIIIllIl = new IIlIIlIllI(this);
    public final IIIIIllIll llIIIlllll = new IIIIIllIll();

    public IlIIlllIll(Context context, IIIIlIlIll iIIIlIlIll) {
        this.IlIllIlIIl = iIIIlIlIll;
        this.IllIIIllII = (CameraManager) context.getSystemService("camera");
    }

    public CaptureRequest.Builder IlIllIlIIl() {
        return this.llIIlIlIIl.createCaptureRequest(1);
    }

    public void llIIlIlIIl(List list, CameraCaptureSession.StateCallback stateCallback) {
        this.llIIlIlIIl.createCaptureSession(list, stateCallback, this.IlIllIlIIl.llIIlIlIIl());
    }

    public final CameraCharacteristics llIIlIlIIl(CameraType cameraType, com.microblink.blinkcard.view.IllIIIIllI illIIIIllI, llIIllIlII lliillilii) {
        int iIntValue;
        int iIntValue2;
        this.IllIIIIllI = illIIIIllI;
        this.lIlIIIIlIl = lliillilii;
        IIIIIllIll iIIIIllIll = this.llIIIlllll;
        CameraManager cameraManager = this.IllIIIllII;
        iIIIIllIll.getClass();
        String[] cameraIdList = cameraManager.getCameraIdList();
        Log.i(iIIIIllIll, "Available camera count: " + cameraIdList.length, new Object[0]);
        int length = cameraIdList.length;
        int i = -1;
        int i2 = 0;
        int i3 = -1;
        String str = null;
        String str2 = null;
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = null;
        while (i2 < length) {
            String str3 = cameraIdList[i2];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str3);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            CameraManager cameraManager2 = cameraManager;
            if (num == null) {
                throw new RuntimeException("Device returned null for lens facing of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
            }
            String[] strArr = cameraIdList;
            int i4 = length;
            if (num.intValue() == 0) {
                if (str2 == null) {
                    Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                    if (num2 == null) {
                        throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                    }
                    iIntValue2 = num2.intValue();
                    Log.i(iIIIIllIll, "Front facing orientation is {}", num2);
                    Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    boolValueOf = Boolean.valueOf((f == null || f.floatValue() == 0.0f) ? false : true);
                } else if (boolValueOf.booleanValue()) {
                    Log.w(iIIIIllIll, "Handling multiple front cameras with autofocus currently not supported! Will use the first found '{}'", str2);
                } else {
                    Float f2 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    if (f2 != null && f2.floatValue() != 0.0f) {
                        Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        if (num3 == null) {
                            throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                        }
                        iIntValue2 = num3.intValue();
                        Log.i(iIIIIllIll, "Front facing orientation is {}", num3);
                        boolValueOf = Boolean.TRUE;
                    }
                }
                i3 = iIntValue2;
                str2 = str3;
            } else if (num.intValue() == 1) {
                Log.i(iIIIIllIll, "Back face camera found", new Object[0]);
                if (str == null) {
                    Integer num4 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                    if (num4 == null) {
                        throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                    }
                    iIntValue = num4.intValue();
                    Log.i(iIIIIllIll, "Back facing orientation is {}", num4);
                    Float f3 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    boolValueOf2 = Boolean.valueOf((f3 == null || f3.floatValue() == 0.0f) ? false : true);
                } else if (boolValueOf2.booleanValue()) {
                    Log.w(iIIIIllIll, "Handling multiple back cameras with autofocus currently not supported. Will use the first found '{}'", str);
                } else {
                    Float f4 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    if (f4 != null && f4.floatValue() != 0.0f) {
                        Integer num5 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        if (num5 == null) {
                            throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                        }
                        iIntValue = num5.intValue();
                        Log.i(iIIIIllIll, "Back facing orientation is {}", num5);
                        boolValueOf2 = Boolean.TRUE;
                    }
                }
                i = iIntValue;
                str = str3;
            } else {
                continue;
            }
            i2++;
            cameraManager = cameraManager2;
            cameraIdList = strArr;
            length = i4;
        }
        if (cameraType == CameraType.CAMERA_DEFAULT) {
            if (str != null) {
                iIIIIllIll.llIIlIlIIl = CameraType.CAMERA_BACKFACE;
                iIIIIllIll.IlIllIlIIl = i;
            } else {
                iIIIIllIll.llIIlIlIIl = CameraType.CAMERA_FRONTFACE;
                iIIIIllIll.IlIllIlIIl = i3;
                str = str2;
            }
            if (str == null) {
                iIIIIllIll.llIIlIlIIl = null;
                throw new RuntimeException("Device does not have cameras!");
            }
        } else {
            CameraType cameraType2 = CameraType.CAMERA_BACKFACE;
            if (cameraType == cameraType2) {
                iIIIIllIll.llIIlIlIIl = cameraType2;
                iIIIIllIll.IlIllIlIIl = i;
                if (str == null) {
                    iIIIIllIll.llIIlIlIIl = null;
                    throw new RuntimeException("Device does not have back facing camera!");
                }
            } else {
                CameraType cameraType3 = CameraType.CAMERA_FRONTFACE;
                if (cameraType == cameraType3) {
                    iIIIIllIll.llIIlIlIIl = cameraType3;
                    iIIIIllIll.IlIllIlIIl = i3;
                    if (str2 == null) {
                        iIIIIllIll.llIIlIlIIl = null;
                        throw new RuntimeException("Device does not have front facing camera!");
                    }
                    str = str2;
                } else {
                    str = null;
                }
            }
        }
        Log.i(iIIIIllIll, "Selected camera ID is {}", str);
        Log.i(iIIIIllIll, "Camera sensor orientation is {}", Integer.valueOf(iIIIIllIll.IlIllIlIIl));
        if (str == null) {
            throw new RuntimeException("Unable to select camera. External cameras are currently not supported.");
        }
        try {
            Log.d(this, "WAIT TO OPEN " + hashCode(), new Object[0]);
            if (!lIIIIIllll.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                return null;
            }
            Log.d(this, "AQUIRED OPEN LOCK " + hashCode(), new Object[0]);
            this.IllIIIllII.openCamera(str, this.IIlIIIllIl, this.IlIllIlIIl.llIIlIlIIl());
            return this.IllIIIllII.getCameraCharacteristics(str);
        } catch (InterruptedException e) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", e);
        }
    }

    public void llIIlIlIIl() {
        Log.d(this, "CLOSING " + hashCode(), new Object[0]);
        CameraDevice cameraDevice = this.llIIlIlIIl;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.llIIlIlIIl = null;
            llIIlIlIIl(1);
            Log.d(this, "CLOSED " + hashCode(), new Object[0]);
            lIIIIIllll.release();
        }
    }

    public final void llIIlIlIIl(int i) {
        String str;
        StringBuilder sb = new StringBuilder("SState ");
        if (i == 1) {
            str = "INACTIVE";
        } else if (i == 2) {
            str = "OPENING";
        } else if (i == 3) {
            str = "CLOSING";
        } else if (i != 4) {
            str = i != 5 ? SafeJsonPrimitive.NULL_STRING : "ACTIVE";
        } else {
            str = "NEEDS_CLOSING";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(hashCode());
        Log.d(this, sb.toString(), new Object[0]);
        this.llIIlIIlll = i;
    }
}
