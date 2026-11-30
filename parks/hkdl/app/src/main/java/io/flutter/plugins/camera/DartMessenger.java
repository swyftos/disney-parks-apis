package io.flutter.plugins.camera;

import android.os.Handler;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugins.camera.features.autofocus.FocusMode;
import io.flutter.plugins.camera.features.exposurelock.ExposureMode;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class DartMessenger {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    Messages.CameraEventApi eventApi;
    Messages.CameraGlobalEventApi globalEventApi;
    private final Handler handler;

    DartMessenger(Handler handler, Messages.CameraGlobalEventApi cameraGlobalEventApi, Messages.CameraEventApi cameraEventApi) {
        this.handler = handler;
        this.globalEventApi = cameraGlobalEventApi;
        this.eventApi = cameraEventApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCameraClosingEvent$2() {
        this.eventApi.closed(new NoOpVoidResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCameraErrorEvent$3(String str) {
        this.eventApi.error(str, new NoOpVoidResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendCameraInitializedEvent$1(Integer num, Integer num2, Boolean bool, Boolean bool2, ExposureMode exposureMode, FocusMode focusMode) {
        this.eventApi.initialized(new Messages.PlatformCameraState.Builder().setPreviewSize(new Messages.PlatformSize.Builder().setWidth(Double.valueOf(num.doubleValue())).setHeight(Double.valueOf(num2.doubleValue())).build()).setExposurePointSupported(bool).setFocusPointSupported(bool2).setExposureMode(CameraUtils.exposureModeToPigeon(exposureMode)).setFocusMode(CameraUtils.focusModeToPigeon(focusMode)).build(), new NoOpVoidResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendDeviceOrientationChangeEvent$0(PlatformChannel.DeviceOrientation deviceOrientation) {
        this.globalEventApi.deviceOrientationChanged(CameraUtils.orientationToPigeon(deviceOrientation), new NoOpVoidResult());
    }

    public <T> void error(final Messages.Result<T> result, final String str, final String str2, final Object obj) {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.w
            @Override // java.lang.Runnable
            public final void run() {
                result.error(new Messages.FlutterError(str, str2, obj));
            }
        });
    }

    public <T> void finish(final Messages.Result<T> result, final T t) {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.x
            @Override // java.lang.Runnable
            public final void run() {
                result.success(t);
            }
        });
    }

    void sendCameraClosingEvent() {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.z
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendCameraClosingEvent$2();
            }
        });
    }

    void sendCameraErrorEvent(final String str) {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendCameraErrorEvent$3(str);
            }
        });
    }

    void sendCameraInitializedEvent(final Integer num, final Integer num2, final ExposureMode exposureMode, final FocusMode focusMode, final Boolean bool, final Boolean bool2) {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.v
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendCameraInitializedEvent$1(num, num2, bool, bool2, exposureMode, focusMode);
            }
        });
    }

    public void sendDeviceOrientationChangeEvent(final PlatformChannel.DeviceOrientation deviceOrientation) {
        this.handler.post(new Runnable() { // from class: io.flutter.plugins.camera.u
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendDeviceOrientationChangeEvent$0(deviceOrientation);
            }
        });
    }
}
