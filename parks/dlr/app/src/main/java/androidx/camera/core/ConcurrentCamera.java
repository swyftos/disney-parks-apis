package androidx.camera.core;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ConcurrentCamera {
    private List<Camera> mCameras;

    public static final class SingleCameraConfig {
        private CameraSelector mCameraSelector;
        private LayoutSettings mLayoutSettings;
        private androidx.lifecycle.e0 mLifecycleOwner;
        private UseCaseGroup mUseCaseGroup;

        public SingleCameraConfig(CameraSelector cameraSelector, UseCaseGroup useCaseGroup, androidx.lifecycle.e0 e0Var) {
            this(cameraSelector, useCaseGroup, LayoutSettings.DEFAULT, e0Var);
        }

        public CameraSelector getCameraSelector() {
            return this.mCameraSelector;
        }

        public LayoutSettings getLayoutSettings() {
            return this.mLayoutSettings;
        }

        public androidx.lifecycle.e0 getLifecycleOwner() {
            return this.mLifecycleOwner;
        }

        public UseCaseGroup getUseCaseGroup() {
            return this.mUseCaseGroup;
        }

        public SingleCameraConfig(CameraSelector cameraSelector, UseCaseGroup useCaseGroup, LayoutSettings layoutSettings, androidx.lifecycle.e0 e0Var) {
            this.mCameraSelector = cameraSelector;
            this.mUseCaseGroup = useCaseGroup;
            this.mLayoutSettings = layoutSettings;
            this.mLifecycleOwner = e0Var;
        }
    }

    public ConcurrentCamera(List<Camera> list) {
        this.mCameras = list;
    }

    public List<Camera> getCameras() {
        return this.mCameras;
    }
}
