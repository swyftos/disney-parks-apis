package androidx.camera.core;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalCameraFilter
public interface CameraFilter {
    List<CameraInfo> filter(List<CameraInfo> list);
}
