package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraInfoInternal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class CameraSelectionOptimizer {
    private CameraSelectionOptimizer() {
    }

    private static String decideSkippedCameraIdByHeuristic(CameraManagerCompat cameraManagerCompat, Integer num) throws CameraAccessExceptionCompat {
        if (num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) cameraManagerCompat.getCameraCharacteristicsCompat("0").get(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
        } else if (num.intValue() == 0 && ((Integer) cameraManagerCompat.getCameraCharacteristicsCompat("1").get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    static List<String> getSelectedAvailableCameraIds(Camera2CameraFactory camera2CameraFactory, CameraSelector cameraSelector) throws InitializationException {
        try {
            ArrayList arrayList = new ArrayList();
            String[] cameraIdList = camera2CameraFactory.getCameraManager().getCameraIdList();
            int i6 = 0;
            if (cameraSelector == null) {
                int length = cameraIdList.length;
                while (i6 < length) {
                    arrayList.add(cameraIdList[i6]);
                    i6++;
                }
            } else {
                String strDecideSkippedCameraIdByHeuristic = decideSkippedCameraIdByHeuristic(camera2CameraFactory.getCameraManager(), cameraSelector.getLensFacing());
                ArrayList arrayList2 = new ArrayList();
                int length2 = cameraIdList.length;
                while (i6 < length2) {
                    String str = cameraIdList[i6];
                    if (!str.equals(strDecideSkippedCameraIdByHeuristic)) {
                        arrayList2.add(camera2CameraFactory.getCameraInfo(str));
                    }
                    i6++;
                }
                Iterator<CameraInfo> it = cameraSelector.filter(arrayList2).iterator();
                while (it.hasNext()) {
                    arrayList.add(((CameraInfoInternal) it.next()).getCameraId());
                }
            }
            return arrayList;
        } catch (CameraAccessExceptionCompat e7) {
            throw new InitializationException(CameraUnavailableExceptionHelper.createFrom(e7));
        } catch (CameraUnavailableException e8) {
            throw new InitializationException(e8);
        }
    }
}
