package io.flutter.plugins.camera.features.jpegquality;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import io.flutter.plugins.camera.CameraProperties;
import io.flutter.plugins.camera.features.CameraFeature;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class JpegQualityFeature extends CameraFeature<Integer> {
    private int currentSetting;

    public JpegQualityFeature(CameraProperties cameraProperties) {
        super(cameraProperties);
        this.currentSetting = 100;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public boolean checkIsSupported() {
        return true;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public String getDebugName() {
        return "JpegQualityFeature";
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void updateBuilder(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf((byte) this.currentSetting));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.flutter.plugins.camera.features.CameraFeature
    @SuppressLint({"KotlinPropertyAccess"})
    public Integer getValue() {
        return Integer.valueOf(this.currentSetting);
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void setValue(Integer num) {
        this.currentSetting = num.intValue();
    }
}
