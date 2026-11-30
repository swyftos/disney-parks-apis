package androidx.camera.camera2.interop;

import androidx.camera.core.CameraFilter;
import androidx.camera.core.CameraInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalCamera2Interop
public final class Camera2CameraFilter {

    public interface Camera2Filter {
        List<Camera2CameraInfo> filter(List<Camera2CameraInfo> list);
    }

    private Camera2CameraFilter() {
    }

    public static /* synthetic */ List a(Camera2Filter camera2Filter, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Camera2CameraInfo.from((CameraInfo) it.next()));
        }
        List<Camera2CameraInfo> listFilter = camera2Filter.filter(Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CameraInfo cameraInfo = (CameraInfo) it2.next();
            if (listFilter.contains(Camera2CameraInfo.from(cameraInfo))) {
                arrayList2.add(cameraInfo);
            }
        }
        return arrayList2;
    }

    public static CameraFilter createCameraFilter(final Camera2Filter camera2Filter) {
        return new CameraFilter() { // from class: androidx.camera.camera2.interop.i
            @Override // androidx.camera.core.CameraFilter
            public final List filter(List list) {
                return Camera2CameraFilter.a(camera2Filter, list);
            }
        };
    }
}
