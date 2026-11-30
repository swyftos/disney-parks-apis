package io.flutter.plugins.camera.features.exposureoffset;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import io.flutter.plugins.camera.CameraProperties;
import io.flutter.plugins.camera.features.CameraFeature;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ExposureOffsetFeature extends CameraFeature<Double> {
    private double currentSetting;

    public ExposureOffsetFeature(CameraProperties cameraProperties) {
        super(cameraProperties);
        this.currentSetting = 0.0d;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public boolean checkIsSupported() {
        return true;
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public String getDebugName() {
        return "ExposureOffsetFeature";
    }

    public double getExposureOffsetStepSize() {
        return this.cameraProperties.getControlAutoExposureCompensationStep();
    }

    public double getMaxExposureOffset() {
        Range<Integer> controlAutoExposureCompensationRange = this.cameraProperties.getControlAutoExposureCompensationRange();
        return (controlAutoExposureCompensationRange == null ? 0.0d : ((Integer) controlAutoExposureCompensationRange.getUpper()).intValue()) * getExposureOffsetStepSize();
    }

    public double getMinExposureOffset() {
        Range<Integer> controlAutoExposureCompensationRange = this.cameraProperties.getControlAutoExposureCompensationRange();
        return (controlAutoExposureCompensationRange == null ? 0.0d : ((Integer) controlAutoExposureCompensationRange.getLower()).intValue()) * getExposureOffsetStepSize();
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void updateBuilder(CaptureRequest.Builder builder) {
        if (checkIsSupported()) {
            builder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf((int) this.currentSetting));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.flutter.plugins.camera.features.CameraFeature
    @SuppressLint({"KotlinPropertyAccess"})
    public Double getValue() {
        return Double.valueOf(this.currentSetting);
    }

    @Override // io.flutter.plugins.camera.features.CameraFeature
    public void setValue(Double d) {
        this.currentSetting = d.doubleValue() / getExposureOffsetStepSize();
    }
}
