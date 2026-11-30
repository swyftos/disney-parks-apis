package com.disney.wdpro.sag.scanner.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.Display;
import android.view.WindowManager;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.CameraExtKt;
import com.disney.wdpro.sag.common.ext.CameraParametersWrapper;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.scanner.camera.CameraConfigurationManager;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import gn.e;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0014\u001a\u00020\u00102\n\u0010\u0015\u001a\u00060\u0016R\u00020\u0012H\u0002J\u001c\u0010\u0017\u001a\u00020\u00102\n\u0010\u0015\u001a\u00060\u0016R\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010\u001a\u001a\u00020\u00072\n\u0010\u0015\u001a\u00060\u0016R\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J3\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001e2\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0 \"\u00020\u001cH\u0002¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/scanner/camera/CameraConfigurationManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "screenResolution", "Landroid/graphics/Point;", "getScreenResolution", "()Landroid/graphics/Point;", "setScreenResolution", "(Landroid/graphics/Point;)V", "cameraResolution", "getCameraResolution", "setCameraResolution", "initFromCameraParameters", "", "camera", "Landroid/hardware/Camera;", "setDesiredCameraParameters", "initializeTorch", ServicesConstants.PARAMETERS, "Landroid/hardware/Camera$Parameters;", "doSetTorch", "newSetting", "", "findBestPreviewSizeValue", "findSettableValue", "", "supportedValues", "", "desiredValues", "", "(Ljava/util/Collection;[Ljava/lang/String;)Ljava/lang/String;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CameraConfigurationManager {
    private static final double MAX_ASPECT_DISTORTION = 0.15d;
    private static final int MIN_PREVIEW_PIXELS = 153600;

    @Nullable
    private Point cameraResolution;

    @NotNull
    private final Context context;

    @Nullable
    private Point screenResolution;
    public static final int $stable = 8;

    public CameraConfigurationManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final void doSetTorch(Camera.Parameters parameters, boolean newSetting) {
        String strFindSettableValue = newSetting ? findSettableValue(parameters.getSupportedFlashModes(), "torch", "on") : findSettableValue(parameters.getSupportedFlashModes(), "off");
        if (strFindSettableValue != null) {
            parameters.setFlashMode(strFindSettableValue);
        }
    }

    private final Point findBestPreviewSizeValue(Camera.Parameters parameters, Point screenResolution) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        Collections.sort(supportedPreviewSizes, new Comparator() { // from class: w60.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CameraConfigurationManager.findBestPreviewSizeValue$lambda$0((Camera.Size) obj, (Camera.Size) obj2);
            }
        });
        if (e.f()) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : supportedPreviewSizes) {
                if (size != null) {
                    sb.append(size.width);
                    sb.append('x');
                    sb.append(size.height);
                    sb.append(' ');
                }
            }
        }
        double d = ((double) screenResolution.x) / ((double) screenResolution.y);
        Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!supportedPreviewSizes.isEmpty()) {
                    Camera.Size size2 = supportedPreviewSizes.get(0);
                    Point point = new Point(size2 != null ? size2.width : 0, size2 != null ? size2.height : 0);
                    point.toString();
                    return point;
                }
                Camera.Size previewSize2 = parameters.getPreviewSize();
                if (previewSize2 == null) {
                    throw new IllegalStateException("Parameters contained no preview size!");
                }
                Point point2 = new Point(previewSize2.width, previewSize2.height);
                point2.toString();
                return point2;
            }
            Camera.Size next = it.next();
            int i = next != null ? next.width : 0;
            int i2 = next != null ? next.height : 0;
            if (i * i2 < MIN_PREVIEW_PIXELS) {
                it.remove();
            } else {
                int i3 = i < i2 ? 1 : 0;
                int i4 = i3 != 0 ? i2 : i;
                int i5 = i3 != 0 ? i : i2;
                if (Math.abs((((double) i4) / ((double) i5)) - d) > MAX_ASPECT_DISTORTION) {
                    it.remove();
                } else if (i4 == screenResolution.x && i5 == screenResolution.y) {
                    Point point3 = new Point(i, i2);
                    point3.toString();
                    return point3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findBestPreviewSizeValue$lambda$0(Camera.Size size, Camera.Size size2) {
        int i = (size != null ? size.height : 0) * (size != null ? size.width : 0);
        int i2 = (size2 != null ? size2.height : 0) * (size2 != null ? size2.width : 0);
        if (i2 < i) {
            return -1;
        }
        return i2 > i ? 1 : 0;
    }

    private final String findSettableValue(Collection<String> supportedValues, String... desiredValues) {
        Objects.toString(supportedValues);
        if (supportedValues != null) {
            for (String str : desiredValues) {
                if (supportedValues.contains(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    private final void initializeTorch(Camera.Parameters parameters) {
        doSetTorch(parameters, false);
    }

    @Nullable
    public final Point getCameraResolution() {
        return this.cameraResolution;
    }

    @Nullable
    public final Point getScreenResolution() {
        return this.screenResolution;
    }

    public final void initFromCameraParameters(@NotNull Camera camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        CameraParametersWrapper parametersSafely = CameraExtKt.getParametersSafely(camera);
        Object systemService = this.context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        this.screenResolution = point;
        defaultDisplay.getSize(point);
        Objects.toString(this.screenResolution);
        Point point2 = this.screenResolution;
        if (point2 != null && parametersSafely.getParameters() != null) {
            this.cameraResolution = findBestPreviewSizeValue(parametersSafely.getParameters(), point2);
        }
        Objects.toString(this.cameraResolution);
    }

    public final void setCameraResolution(@Nullable Point point) {
        this.cameraResolution = point;
    }

    public final void setDesiredCameraParameters(@NotNull Camera camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Camera.Parameters parameters = CameraExtKt.getParametersSafely(camera).getParameters();
        if (parameters == null) {
            return;
        }
        initializeTorch(parameters);
        String strFindSettableValue = findSettableValue(parameters.getSupportedFocusModes(), "auto", "macro");
        if (strFindSettableValue != null) {
            parameters.setFocusMode(strFindSettableValue);
        }
        Point point = this.cameraResolution;
        parameters.setPreviewSize(point != null ? point.x : 0, point != null ? point.y : 0);
        camera.setParameters(parameters);
        camera.setDisplayOrientation(90);
    }

    public final void setScreenResolution(@Nullable Point point) {
        this.screenResolution = point;
    }
}
