package androidx.camera.core.streamsharing;

import androidx.camera.core.imagecapture.CameraCapturePipeline;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.ForwardingCameraControl;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.p;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class VirtualCameraControl extends ForwardingCameraControl {
    private static final int DEFAULT_JPEG_QUALITY = 100;
    private static final int DEFAULT_ROTATION_DEGREES = 0;
    private final StreamSharing.Control mStreamSharingControl;

    VirtualCameraControl(CameraControlInternal cameraControlInternal, StreamSharing.Control control) {
        super(cameraControlInternal);
        this.mStreamSharingControl = control;
    }

    private int getJpegQuality(CaptureConfig captureConfig) {
        Integer num = (Integer) captureConfig.getImplementationOptions().retrieveOption(CaptureConfig.OPTION_JPEG_QUALITY, Integer.valueOf(DEFAULT_JPEG_QUALITY));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int getRotationDegrees(CaptureConfig captureConfig) {
        Integer num = (Integer) captureConfig.getImplementationOptions().retrieveOption(CaptureConfig.OPTION_ROTATION, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.ForwardingCameraControl, androidx.camera.core.impl.CameraControlInternal
    public p<List<Void>> submitStillCaptureRequests(final List<CaptureConfig> list, int i6, int i7) {
        j.b(list.size() == 1, "Only support one capture config.");
        final p<CameraCapturePipeline> cameraCapturePipelineAsync = getCameraCapturePipelineAsync(i6, i7);
        return Futures.allAsList(Collections.singletonList(FutureChain.from(cameraCapturePipelineAsync).transformAsync(new AsyncFunction() { // from class: androidx.camera.core.streamsharing.d
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final p apply(Object obj) {
                return ((CameraCapturePipeline) cameraCapturePipelineAsync.get()).invokePreCapture();
            }
        }, CameraXExecutors.directExecutor()).transformAsync(new AsyncFunction() { // from class: androidx.camera.core.streamsharing.e
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final p apply(Object obj) {
                VirtualCameraControl virtualCameraControl = this.f2478a;
                List list2 = list;
                return virtualCameraControl.mStreamSharingControl.jpegSnapshot(virtualCameraControl.getJpegQuality((CaptureConfig) list2.get(0)), virtualCameraControl.getRotationDegrees((CaptureConfig) list2.get(0)));
            }
        }, CameraXExecutors.directExecutor()).transformAsync(new AsyncFunction() { // from class: androidx.camera.core.streamsharing.f
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final p apply(Object obj) {
                return ((CameraCapturePipeline) cameraCapturePipelineAsync.get()).invokePostCapture();
            }
        }, CameraXExecutors.directExecutor())));
    }
}
