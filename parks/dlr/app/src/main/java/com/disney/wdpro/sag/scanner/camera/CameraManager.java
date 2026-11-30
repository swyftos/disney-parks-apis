package com.disney.wdpro.sag.scanner.camera;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.CameraExtKt;
import com.disney.wdpro.sag.common.ext.CameraParametersWrapper;
import com.disney.wdpro.sag.scanner.decoder.PlanarYUVLuminanceSource;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u0015J\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u000eJ\u0006\u0010\u001f\u001a\u00020\u0015J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0002J\n\u0010#\u001a\u0004\u0018\u00010\"H\u0002J\u0006\u0010$\u001a\u00020\u000eJ\u0018\u0010%\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)J\u0018\u0010*\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)J\n\u0010+\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010,\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010-\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0002J \u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "configManager", "Lcom/disney/wdpro/sag/scanner/camera/CameraConfigurationManager;", "camera", "Landroid/hardware/Camera;", "framingRect", "Landroid/graphics/Rect;", "framingRectInPreview", "initialized", "", "previewing", "previewCallback", "Lcom/disney/wdpro/sag/scanner/camera/PreviewCallback;", "autoFocusCallback", "Lcom/disney/wdpro/sag/scanner/camera/AutoFocusCallback;", "openDriver", "", "holder", "Landroid/view/SurfaceHolder;", "rect", "closeDriver", "startPreview", "enableFlash", "Lkotlin/Pair;", "", "enable", "stopPreview", "isFlashModeSupported", "flashMode", "", "getFlashModeOn", "isFlashSupported", "requestPreviewFrame", "handler", "Landroid/os/Handler;", "message", "", "requestAutoFocus", "getFramingRect", "getFramingRectInPreview", "setManualFramingRect", "buildLuminanceSource", "Lcom/disney/wdpro/sag/scanner/decoder/PlanarYUVLuminanceSource;", "data", "", "width", "height", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CameraManager {
    public static final int $stable = 8;

    @NotNull
    private final AutoFocusCallback autoFocusCallback;

    @Nullable
    private Camera camera;

    @NotNull
    private final CameraConfigurationManager configManager;

    @NotNull
    private final Context context;

    @Nullable
    private Rect framingRect;

    @Nullable
    private Rect framingRectInPreview;
    private boolean initialized;

    @NotNull
    private final PreviewCallback previewCallback;
    private boolean previewing;

    public CameraManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        CameraConfigurationManager cameraConfigurationManager = new CameraConfigurationManager(context);
        this.configManager = cameraConfigurationManager;
        this.previewCallback = new PreviewCallback(cameraConfigurationManager);
        this.autoFocusCallback = new AutoFocusCallback();
    }

    private final String getFlashModeOn() {
        if (isFlashModeSupported("torch")) {
            return "torch";
        }
        if (isFlashModeSupported("on")) {
            return "on";
        }
        return null;
    }

    private final Rect getFramingRect() {
        if (this.framingRect == null) {
            if (this.camera == null) {
                return null;
            }
            Point screenResolution = this.configManager.getScreenResolution();
            int dimensionPixelSize = screenResolution != null ? screenResolution.x : 0 - (this.context.getResources().getDimensionPixelSize(R.dimen.scanner_horizontal_margin) * 2);
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.scanner_height);
            int i = (screenResolution != null ? screenResolution.x : 0 - dimensionPixelSize) / 2;
            int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.scanner_top_margin);
            Rect rect = new Rect(i, dimensionPixelSize3, dimensionPixelSize + i, dimensionPixelSize2 + dimensionPixelSize3);
            this.framingRect = rect;
            Objects.toString(rect);
        }
        return this.framingRect;
    }

    private final Rect getFramingRectInPreview() {
        if (this.framingRectInPreview == null) {
            Rect framingRect = getFramingRect();
            if (framingRect == null) {
                return null;
            }
            Rect rect = new Rect(framingRect);
            Point cameraResolution = this.configManager.getCameraResolution();
            Point screenResolution = this.configManager.getScreenResolution();
            if (cameraResolution != null && screenResolution != null) {
                int i = rect.left;
                int i2 = cameraResolution.y;
                int i3 = screenResolution.x;
                rect.left = (i * i2) / i3;
                rect.right = (rect.right * i2) / i3;
                int i4 = rect.top;
                int i5 = cameraResolution.x;
                int i6 = screenResolution.y;
                rect.top = (i4 * i5) / i6;
                rect.bottom = (rect.bottom * i5) / i6;
                this.framingRectInPreview = rect;
            }
        }
        return this.framingRectInPreview;
    }

    private final boolean isFlashModeSupported(String flashMode) {
        CameraParametersWrapper parametersSafely;
        Camera.Parameters parameters;
        Camera camera = this.camera;
        List<String> supportedFlashModes = (camera == null || (parametersSafely = CameraExtKt.getParametersSafely(camera)) == null || (parameters = parametersSafely.getParameters()) == null) ? null : parameters.getSupportedFlashModes();
        return supportedFlashModes != null && supportedFlashModes.contains(flashMode);
    }

    private final void setManualFramingRect(Rect rect) {
        if (this.initialized) {
            this.framingRect = rect;
            Objects.toString(rect);
            this.framingRectInPreview = null;
        }
    }

    @Nullable
    public final PlanarYUVLuminanceSource buildLuminanceSource(@NotNull byte[] data, int width, int height) {
        Intrinsics.checkNotNullParameter(data, "data");
        Rect framingRectInPreview = getFramingRectInPreview();
        if (framingRectInPreview == null) {
            return null;
        }
        return new PlanarYUVLuminanceSource(data, width, height, framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height(), false);
    }

    public final void closeDriver() {
        Camera camera = this.camera;
        if (camera != null) {
            if (camera != null) {
                camera.release();
            }
            this.camera = null;
            this.framingRect = null;
            this.framingRectInPreview = null;
        }
    }

    @NotNull
    public final Pair<Boolean, Throwable> enableFlash(boolean enable) {
        Camera.Parameters parameters;
        Camera camera = this.camera;
        CameraParametersWrapper parametersSafely = camera != null ? CameraExtKt.getParametersSafely(camera) : null;
        String flashModeOn = enable ? getFlashModeOn() : "off";
        if (flashModeOn != null) {
            if (parametersSafely != null && (parameters = parametersSafely.getParameters()) != null) {
                parameters.setFlashMode(flashModeOn);
            }
            if (camera != null) {
                camera.setParameters(parametersSafely != null ? parametersSafely.getParameters() : null);
            }
        }
        return new Pair<>(Boolean.valueOf(parametersSafely != null), parametersSafely != null ? parametersSafely.getThrowable() : null);
    }

    public final boolean isFlashSupported() {
        return getFlashModeOn() != null;
    }

    public final void openDriver(@Nullable SurfaceHolder holder, @Nullable Rect rect) throws IOException {
        Camera cameraOpen = this.camera;
        if (cameraOpen == null) {
            cameraOpen = Camera.open();
            if (cameraOpen == null) {
                throw new IOException();
            }
            this.camera = cameraOpen;
        }
        cameraOpen.setPreviewDisplay(holder);
        if (!this.initialized) {
            this.initialized = true;
            this.configManager.initFromCameraParameters(cameraOpen);
            setManualFramingRect(rect);
        }
        this.configManager.setDesiredCameraParameters(cameraOpen);
    }

    public final void requestAutoFocus(@Nullable Handler handler, int message) {
        if (this.camera == null || !this.previewing) {
            return;
        }
        this.autoFocusCallback.setHandler(handler, message);
        Camera camera = this.camera;
        if (camera != null) {
            camera.autoFocus(this.autoFocusCallback);
        }
    }

    public final void requestPreviewFrame(@Nullable Handler handler, int message) {
        Camera camera = this.camera;
        if (camera == null || !this.previewing) {
            return;
        }
        this.previewCallback.setHandler(handler, message);
        camera.setOneShotPreviewCallback(this.previewCallback);
    }

    public final void startPreview() {
        Camera camera = this.camera;
        if (camera == null || this.previewing) {
            return;
        }
        camera.startPreview();
        this.previewing = true;
    }

    public final void stopPreview() {
        Camera camera = this.camera;
        if (camera == null || !this.previewing) {
            return;
        }
        camera.stopPreview();
        this.previewCallback.setHandler(null, 0);
        this.autoFocusCallback.setHandler(null, 0);
        this.previewing = false;
    }
}
