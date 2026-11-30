package yf0;

import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.view.CameraAspectMode;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.microblink.blinkcard.view.surface.CameraSurface;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a {
    public final CameraType a;
    public final boolean b;
    public final CameraAspectMode c;
    public final float d;
    public final CameraSurface e;
    public final boolean f;
    public final boolean g;
    public final VideoResolutionPreset h;

    /* JADX INFO: renamed from: yf0.a$a, reason: collision with other inner class name */
    public static class C0076a {
        private CameraType a = CameraType.CAMERA_DEFAULT;
        private boolean b = false;
        private CameraAspectMode c = CameraAspectMode.ASPECT_FILL;
        private float d = 1.0f;
        private CameraSurface e = CameraSurface.SURFACE_DEFAULT;
        private boolean f = false;
        private boolean g = false;
        private VideoResolutionPreset h = VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT;

        public a a() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public C0076a b(CameraAspectMode cameraAspectMode) {
            this.c = cameraAspectMode;
            return this;
        }

        public C0076a c(boolean z) {
            this.f = z;
            return this;
        }

        public C0076a d(boolean z) {
            this.b = z;
            return this;
        }

        public C0076a e(boolean z) {
            this.g = z;
            return this;
        }

        public C0076a f(float f) {
            this.d = f;
            return this;
        }

        public C0076a g(CameraSurface cameraSurface) {
            this.e = cameraSurface;
            return this;
        }

        public C0076a h(CameraType cameraType) {
            this.a = cameraType;
            return this;
        }

        public C0076a i(VideoResolutionPreset videoResolutionPreset) {
            this.h = videoResolutionPreset;
            return this;
        }
    }

    a(CameraType cameraType, boolean z, CameraAspectMode cameraAspectMode, float f, CameraSurface cameraSurface, boolean z2, boolean z3, VideoResolutionPreset videoResolutionPreset) {
        this.a = cameraType;
        this.b = z;
        this.c = cameraAspectMode;
        this.d = f;
        this.e = cameraSurface;
        this.f = z2;
        this.g = z3;
        this.h = videoResolutionPreset;
    }

    public void a(RecognizerRunnerView recognizerRunnerView) {
        recognizerRunnerView.setOptimizeCameraForNearScan(this.b);
        recognizerRunnerView.setCameraType(this.a);
        recognizerRunnerView.setAspectMode(this.c);
        recognizerRunnerView.setPreviewZoomScale(this.d);
        recognizerRunnerView.setRequestedSurfaceViewForCameraDisplay(this.e);
        recognizerRunnerView.setVideoResolutionPreset(this.h);
        recognizerRunnerView.setForceUseLegacyCamera(this.f);
        recognizerRunnerView.setPinchToZoomAllowed(this.g);
    }
}
