package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class CameraAccessExceptionCompat extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Set<Integer> f16621c = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Set<Integer> f16622d = Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraAccessException f16624b;

    public CameraAccessExceptionCompat(int i10, String str, Throwable th) {
        super(a(i10, str), th);
        this.f16623a = i10;
        this.f16624b = f16621c.contains(Integer.valueOf(i10)) ? new CameraAccessException(i10, str, th) : null;
    }

    private static String a(int i10, String str) {
        return String.format("%s (%d): %s", b(i10), Integer.valueOf(i10), str);
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "CAMERA_DISABLED";
        }
        if (i10 == 2) {
            return "CAMERA_DISCONNECTED";
        }
        if (i10 == 3) {
            return "CAMERA_ERROR";
        }
        if (i10 == 4) {
            return "CAMERA_IN_USE";
        }
        if (i10 == 5) {
            return "MAX_CAMERAS_IN_USE";
        }
        if (i10 == 1000) {
            return "CAMERA_DEPRECATED_HAL";
        }
        if (i10 != 10001) {
            return i10 != 10002 ? "<UNKNOWN ERROR>" : "CAMERA_CHARACTERISTICS_CREATION_ERROR";
        }
        return "CAMERA_UNAVAILABLE_DO_NOT_DISTURB";
    }

    public static CameraAccessExceptionCompat d(CameraAccessException cameraAccessException) {
        if (cameraAccessException != null) {
            return new CameraAccessExceptionCompat(cameraAccessException);
        }
        throw new NullPointerException("cameraAccessException should not be null");
    }

    public final int c() {
        return this.f16623a;
    }

    private CameraAccessExceptionCompat(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f16623a = cameraAccessException.getReason();
        this.f16624b = cameraAccessException;
    }
}
