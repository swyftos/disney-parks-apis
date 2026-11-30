package a70;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class b {
    private Point cameraResolution;
    private Bundle prefs;
    private Point previewContainerResolution;
    private int screenOrientation;

    class a implements Comparator<Camera.Size> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            int i = size.height * size.width;
            int i2 = size2.height * size2.width;
            if (i2 < i) {
                return -1;
            }
            return i2 > i ? 1 : 0;
        }
    }

    b(Bundle bundle) {
        this.prefs = bundle;
    }

    private void b(Camera.Parameters parameters, boolean z, boolean z2) {
        be0.a.i(parameters, z);
        if (z2 || this.prefs.getBoolean("preferences_disable_exposure", true)) {
            return;
        }
        be0.a.d(parameters, z);
    }

    public static Point c(Camera.Parameters parameters, Point point) {
        double d;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            LogInstrumentation.w("CameraConfiguration", "Device returned no supported preview sizes; using default");
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new a());
        if (Log.isLoggable("CameraConfiguration", 4)) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : arrayList) {
                sb.append(size.width);
                sb.append(Constants.X_CHARACTER);
                sb.append(size.height);
                sb.append(' ');
            }
            LogInstrumentation.i("CameraConfiguration", "Supported preview sizes: " + ((Object) sb));
        }
        double d2 = ((double) point.x) / ((double) point.y);
        Iterator it = arrayList.iterator();
        double d3 = Double.MAX_VALUE;
        Camera.Size size2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (size2 != null) {
                    return new Point(size2.width, size2.height);
                }
                if (!arrayList.isEmpty()) {
                    Camera.Size size3 = (Camera.Size) arrayList.get(0);
                    Point point2 = new Point(size3.width, size3.height);
                    LogInstrumentation.i("CameraConfiguration", "Using largest suitable preview size: " + point2);
                    return point2;
                }
                Camera.Size previewSize2 = parameters.getPreviewSize();
                if (previewSize2 == null) {
                    throw new IllegalStateException("Parameters contained no preview size!");
                }
                Point point3 = new Point(previewSize2.width, previewSize2.height);
                LogInstrumentation.i("CameraConfiguration", "No suitable preview sizes, using default: " + point3);
                return point3;
            }
            Camera.Size size4 = (Camera.Size) it.next();
            int i = size4.width;
            int i2 = size4.height;
            if (i * i2 < 153600) {
                it.remove();
                d = d2;
            } else {
                boolean z = i < i2;
                int i3 = z ? i2 : i;
                int i4 = z ? i : i2;
                d = d2;
                double dAbs = Math.abs((((double) i3) / ((double) i4)) - d);
                if (dAbs > 0.15d) {
                    it.remove();
                } else {
                    Iterator it2 = it;
                    if (i3 == point.x && i4 == point.y) {
                        Point point4 = new Point(i, i2);
                        LogInstrumentation.i("CameraConfiguration", "Found preview size exactly matching screen size: " + point4);
                        return point4;
                    }
                    if (d3 > dAbs) {
                        d3 = dAbs;
                        size2 = size4;
                    }
                    d2 = d;
                    it = it2;
                }
            }
            d2 = d;
        }
    }

    private int d(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i2 > i) || ((rotation == 1 || rotation == 3) && i > i2)) {
            if (rotation == 0) {
                return 1;
            }
            if (rotation == 1) {
                return 0;
            }
            if (rotation == 2) {
                return 9;
            }
            if (rotation == 3) {
                return 8;
            }
            LogInstrumentation.e("CameraConfiguration", "Unknown screen orientation. Defaulting to portrait.");
            return 1;
        }
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 1;
        }
        if (rotation == 2) {
            return 8;
        }
        if (rotation == 3) {
            return 9;
        }
        LogInstrumentation.e("CameraConfiguration", "Unknown screen orientation. Defaulting to Landscape.");
        return 0;
    }

    private static int h(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    private void j(Camera.Parameters parameters, Bundle bundle, boolean z) {
        b(parameters, d.readPref(bundle) == d.ON, z);
    }

    public static void k(Context context, Camera camera, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int iH = h(context);
        camera.setDisplayOrientation(cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + iH) % 360)) % 360 : ((cameraInfo.orientation - iH) + 360) % 360);
    }

    private static void l(Context context, Camera camera, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int iH = ((h(context) + 45) / 90) * 90;
        camera.getParameters().setRotation(cameraInfo.facing == 1 ? ((cameraInfo.orientation - iH) + 360) % 360 : (cameraInfo.orientation + iH) % 360);
    }

    void a(Camera camera, int i, int i2) {
        Point point;
        Camera.Parameters parameters = camera.getParameters();
        this.previewContainerResolution = new Point(i, i2);
        int iG = g();
        if (iG == 1 || iG == 9) {
            Point point2 = this.previewContainerResolution;
            point = new Point(point2.y, point2.x);
        } else {
            point = this.previewContainerResolution;
        }
        this.cameraResolution = c(parameters, point);
        LogInstrumentation.i("CameraConfiguration", "Camera resolution on basis of container w/h: " + this.cameraResolution);
        Point point3 = this.cameraResolution;
        parameters.setPreviewSize(point3.x, point3.y);
        camera.setParameters(parameters);
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (previewSize != null) {
            Point point4 = this.cameraResolution;
            if (point4.x == previewSize.width && point4.y == previewSize.height) {
                return;
            }
            LogInstrumentation.w("CameraConfiguration", "Camera said it supported preview size " + this.cameraResolution.x + Constants.X_CHARACTER + this.cameraResolution.y + ", but after setting it, preview size is " + previewSize.width + Constants.X_CHARACTER + previewSize.height);
            Point point5 = this.cameraResolution;
            point5.x = previewSize.width;
            point5.y = previewSize.height;
        }
    }

    Point e() {
        return this.cameraResolution;
    }

    Point f() {
        return this.previewContainerResolution;
    }

    public int g() {
        return this.screenOrientation;
    }

    boolean i(Camera camera) {
        Camera.Parameters parameters;
        String flashMode;
        if (camera == null || (parameters = camera.getParameters()) == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return "on".equals(flashMode) || "torch".equals(flashMode);
    }

    void m(Camera camera, boolean z) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters == null) {
            LogInstrumentation.w("CameraConfiguration", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        LogInstrumentation.i("CameraConfiguration", "Initial camera parameters: " + parameters.flatten());
        if (z) {
            LogInstrumentation.w("CameraConfiguration", "In camera config safe mode -- most settings will not be honored");
        }
        j(parameters, this.prefs, z);
        be0.a.e(parameters, this.prefs.getBoolean("preferences_auto_focus", true), this.prefs.getBoolean("preferences_disable_continuous_focus", true), z);
        if (!z) {
            if (this.prefs.getBoolean("preferences_invert_scan", false)) {
                be0.a.g(parameters);
            }
            if (!this.prefs.getBoolean("preferences_disable_barcode_scene_mode", true)) {
                be0.a.c(parameters);
            }
            if (!this.prefs.getBoolean("preferences_disable_metering", true)) {
                be0.a.j(parameters);
                be0.a.f(parameters);
                be0.a.h(parameters);
            }
        }
        LogInstrumentation.i("CameraConfiguration", "Final camera parameters: " + parameters.flatten());
        camera.setParameters(parameters);
    }

    void n(Camera camera, boolean z) {
        Camera.Parameters parameters = camera.getParameters();
        b(parameters, z, false);
        camera.setParameters(parameters);
    }

    void o(Context context, Camera camera, int i) {
        this.screenOrientation = d(context);
        k(context, camera, i);
        l(context, camera, i);
    }
}
