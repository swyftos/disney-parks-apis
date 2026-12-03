package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CameraAccessExceptionCompat extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Set<Integer> f7269c = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Set<Integer> f7270d = Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraAccessException f7272b;

    public CameraAccessExceptionCompat(int i5, String str, Throwable th) {
        super(a(i5, str), th);
        this.f7271a = i5;
        this.f7272b = f7269c.contains(Integer.valueOf(i5)) ? new CameraAccessException(i5, str, th) : null;
    }

    private static String a(int i5, String str) {
        return String.format("%s (%d): %s", b(i5), Integer.valueOf(i5), str);
    }

    private static String b(int i5) {
        if (i5 == 1) {
            return "CAMERA_DISABLED";
        }
        if (i5 == 2) {
            return "CAMERA_DISCONNECTED";
        }
        if (i5 == 3) {
            return "CAMERA_ERROR";
        }
        if (i5 == 4) {
            return "CAMERA_IN_USE";
        }
        if (i5 == 5) {
            return "MAX_CAMERAS_IN_USE";
        }
        if (i5 == 1000) {
            return "CAMERA_DEPRECATED_HAL";
        }
        if (i5 != 10001) {
            return i5 != 10002 ? "<UNKNOWN ERROR>" : "CAMERA_CHARACTERISTICS_CREATION_ERROR";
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
        return this.f7271a;
    }

    private CameraAccessExceptionCompat(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f7271a = cameraAccessException.getReason();
        this.f7272b = cameraAccessException;
    }
}
