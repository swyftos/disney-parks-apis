package p066n;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* JADX INFO: compiled from: CameraUnavailableExceptionHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class Q0 {
    public static CameraUnavailableException a(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int iC = cameraAccessExceptionCompat.c();
        int i5 = 1;
        if (iC != 1) {
            i5 = 2;
            if (iC != 2) {
                i5 = 3;
                if (iC != 3) {
                    i5 = 4;
                    if (iC != 4) {
                        i5 = 5;
                        if (iC != 5) {
                            i5 = iC != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i5, cameraAccessExceptionCompat);
    }
}
