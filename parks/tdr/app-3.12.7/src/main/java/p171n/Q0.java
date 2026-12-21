package p171n;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* JADX INFO: compiled from: CameraUnavailableExceptionHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class Q0 {
    public static CameraUnavailableException a(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int iC = cameraAccessExceptionCompat.c();
        int i10 = 1;
        if (iC != 1) {
            i10 = 2;
            if (iC != 2) {
                i10 = 3;
                if (iC != 3) {
                    i10 = 4;
                    if (iC != 4) {
                        i10 = 5;
                        if (iC != 5) {
                            i10 = iC != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i10, cameraAccessExceptionCompat);
    }
}
