package dg0;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 {
    public static final Semaphore i = new Semaphore(1);
    public CameraDevice a;
    public final i b;
    public final CameraManager c;
    public com.microblink.blinkcard.view.d e;
    public n4 f;
    public int g = 1;
    public final a0 h = new a0(this);
    public final f d = new f();

    public g1(Context context, i iVar) {
        this.b = iVar;
        this.c = (CameraManager) context.getSystemService("camera");
    }

    public CaptureRequest.Builder a() {
        return this.a.createCaptureRequest(1);
    }

    public final CameraCharacteristics b(CameraType cameraType, com.microblink.blinkcard.view.d dVar, n4 n4Var) {
        int iIntValue;
        int iIntValue2;
        this.e = dVar;
        this.f = n4Var;
        f fVar = this.d;
        CameraManager cameraManager = this.c;
        fVar.getClass();
        String[] cameraIdList = cameraManager.getCameraIdList();
        com.microblink.blinkcard.util.b.g(fVar, "Available camera count: " + cameraIdList.length, new Object[0]);
        int length = cameraIdList.length;
        int i2 = -1;
        int i3 = 0;
        int i4 = -1;
        String str = null;
        String str2 = null;
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = null;
        while (i3 < length) {
            String str3 = cameraIdList[i3];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str3);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            CameraManager cameraManager2 = cameraManager;
            if (num == null) {
                throw new RuntimeException("Device returned null for lens facing of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
            }
            String[] strArr = cameraIdList;
            int i5 = length;
            if (num.intValue() == 0) {
                if (str2 == null) {
                    Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                    if (num2 == null) {
                        throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                    }
                    iIntValue2 = num2.intValue();
                    com.microblink.blinkcard.util.b.g(fVar, "Front facing orientation is {}", num2);
                    Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    boolValueOf = Boolean.valueOf((f == null || f.floatValue() == 0.0f) ? false : true);
                } else if (boolValueOf.booleanValue()) {
                    com.microblink.blinkcard.util.b.l(fVar, "Handling multiple front cameras with autofocus currently not supported! Will use the first found '{}'", str2);
                } else {
                    Float f2 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    if (f2 != null && f2.floatValue() != 0.0f) {
                        Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        if (num3 == null) {
                            throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                        }
                        iIntValue2 = num3.intValue();
                        com.microblink.blinkcard.util.b.g(fVar, "Front facing orientation is {}", num3);
                        boolValueOf = Boolean.TRUE;
                    }
                }
                i4 = iIntValue2;
                str2 = str3;
            } else if (num.intValue() == 1) {
                com.microblink.blinkcard.util.b.g(fVar, "Back face camera found", new Object[0]);
                if (str == null) {
                    Integer num4 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                    if (num4 == null) {
                        throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                    }
                    iIntValue = num4.intValue();
                    com.microblink.blinkcard.util.b.g(fVar, "Back facing orientation is {}", num4);
                    Float f3 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    boolValueOf2 = Boolean.valueOf((f3 == null || f3.floatValue() == 0.0f) ? false : true);
                } else if (boolValueOf2.booleanValue()) {
                    com.microblink.blinkcard.util.b.l(fVar, "Handling multiple back cameras with autofocus currently not supported. Will use the first found '{}'", str);
                } else {
                    Float f4 = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
                    if (f4 != null && f4.floatValue() != 0.0f) {
                        Integer num5 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        if (num5 == null) {
                            throw new RuntimeException("Device returned null for sensor orientation of camera '" + str3 + "'. This is a bug in device, as it does not implement Camera API as it is supposed to.");
                        }
                        iIntValue = num5.intValue();
                        com.microblink.blinkcard.util.b.g(fVar, "Back facing orientation is {}", num5);
                        boolValueOf2 = Boolean.TRUE;
                    }
                }
                i2 = iIntValue;
                str = str3;
            } else {
                continue;
            }
            i3++;
            cameraManager = cameraManager2;
            cameraIdList = strArr;
            length = i5;
        }
        if (cameraType == CameraType.CAMERA_DEFAULT) {
            if (str != null) {
                fVar.a = CameraType.CAMERA_BACKFACE;
                fVar.b = i2;
            } else {
                fVar.a = CameraType.CAMERA_FRONTFACE;
                fVar.b = i4;
                str = str2;
            }
            if (str == null) {
                fVar.a = null;
                throw new RuntimeException("Device does not have cameras!");
            }
        } else {
            CameraType cameraType2 = CameraType.CAMERA_BACKFACE;
            if (cameraType == cameraType2) {
                fVar.a = cameraType2;
                fVar.b = i2;
                if (str == null) {
                    fVar.a = null;
                    throw new RuntimeException("Device does not have back facing camera!");
                }
            } else {
                CameraType cameraType3 = CameraType.CAMERA_FRONTFACE;
                if (cameraType == cameraType3) {
                    fVar.a = cameraType3;
                    fVar.b = i4;
                    if (str2 == null) {
                        fVar.a = null;
                        throw new RuntimeException("Device does not have front facing camera!");
                    }
                    str = str2;
                } else {
                    str = null;
                }
            }
        }
        com.microblink.blinkcard.util.b.g(fVar, "Selected camera ID is {}", str);
        com.microblink.blinkcard.util.b.g(fVar, "Camera sensor orientation is {}", Integer.valueOf(fVar.b));
        if (str == null) {
            throw new RuntimeException("Unable to select camera. External cameras are currently not supported.");
        }
        try {
            com.microblink.blinkcard.util.b.a(this, "WAIT TO OPEN " + hashCode(), new Object[0]);
            if (!i.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                return null;
            }
            com.microblink.blinkcard.util.b.a(this, "AQUIRED OPEN LOCK " + hashCode(), new Object[0]);
            this.c.openCamera(str, this.h, this.b.a());
            return this.c.getCameraCharacteristics(str);
        } catch (InterruptedException e) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", e);
        }
    }

    public void c() {
        com.microblink.blinkcard.util.b.a(this, "CLOSING " + hashCode(), new Object[0]);
        CameraDevice cameraDevice = this.a;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.a = null;
            d(1);
            com.microblink.blinkcard.util.b.a(this, "CLOSED " + hashCode(), new Object[0]);
            i.release();
        }
    }

    public final void d(int i2) {
        String str;
        StringBuilder sb = new StringBuilder("SState ");
        if (i2 == 1) {
            str = "INACTIVE";
        } else if (i2 == 2) {
            str = "OPENING";
        } else if (i2 == 3) {
            str = "CLOSING";
        } else if (i2 != 4) {
            str = i2 != 5 ? SafeJsonPrimitive.NULL_STRING : "ACTIVE";
        } else {
            str = "NEEDS_CLOSING";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(hashCode());
        com.microblink.blinkcard.util.b.a(this, sb.toString(), new Object[0]);
        this.g = i2;
    }

    public void e(List list, CameraCaptureSession.StateCallback stateCallback) {
        this.a.createCaptureSession(list, stateCallback, this.b.a());
    }
}
