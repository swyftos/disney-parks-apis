package gd0;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.hardware.Camera;
import com.google.protobuf.p;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@TargetApi(p.j.d.TYPE_SFIXED32_VALUE)
@Instrumented
public final class a {
    private static final Pattern a = Pattern.compile(";");

    private static List<Camera.Area> a(int i) {
        int i2 = -i;
        return Collections.singletonList(new Camera.Area(new Rect(i2, i2, i, i), 1));
    }

    private static String b(String str, Collection<String> collection, String... strArr) {
        LogInstrumentation.i("CameraConfiguration", "Requesting " + str + " value from among: " + Arrays.toString(strArr));
        LogInstrumentation.i("CameraConfiguration", "Supported " + str + " values: " + collection);
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    LogInstrumentation.i("CameraConfiguration", "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        LogInstrumentation.i("CameraConfiguration", "No supported values match");
        return null;
    }

    public static void c(Camera.Parameters parameters) {
        if ("barcode".equals(parameters.getSceneMode())) {
            LogInstrumentation.i("CameraConfiguration", "Barcode scene mode already set");
            return;
        }
        String strB = b("scene mode", parameters.getSupportedSceneModes(), "barcode");
        if (strB != null) {
            parameters.setSceneMode(strB);
        }
    }

    public static void d(Camera.Parameters parameters, boolean z) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            if (exposureCompensationStep > 0.0f) {
                int iRound = Math.round((z ? 0.0f : 1.5f) / exposureCompensationStep);
                float f = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    LogInstrumentation.i("CameraConfiguration", "Exposure compensation already set to " + iMax + " / " + f);
                    return;
                }
                LogInstrumentation.i("CameraConfiguration", "Setting exposure compensation to " + iMax + " / " + f);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        LogInstrumentation.i("CameraConfiguration", "Camera does not support exposure compensation");
    }

    public static void e(Camera.Parameters parameters, boolean z, boolean z2, boolean z3) {
        String strB;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z) {
            strB = (z3 || z2) ? b("focus mode", supportedFocusModes, ComposeSessionReplayConstants.CSS.AUTO) : b("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", ComposeSessionReplayConstants.CSS.AUTO);
        } else {
            strB = null;
        }
        if (!z3 && strB == null) {
            strB = b("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strB != null) {
            if (!strB.equals(parameters.getFocusMode())) {
                parameters.setFocusMode(strB);
                return;
            }
            LogInstrumentation.i("CameraConfiguration", "Focus mode already set to " + strB);
        }
    }

    public static void f(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() <= 0) {
            LogInstrumentation.i("CameraConfiguration", "Device does not support focus areas");
            return;
        }
        LogInstrumentation.i("CameraConfiguration", "Old focus areas: " + k(parameters.getFocusAreas()));
        List<Camera.Area> listA = a(400);
        LogInstrumentation.i("CameraConfiguration", "Setting focus area to : " + k(listA));
        parameters.setFocusAreas(listA);
    }

    public static void g(Camera.Parameters parameters) {
        if ("negative".equals(parameters.getColorEffect())) {
            LogInstrumentation.i("CameraConfiguration", "Negative effect already set");
            return;
        }
        String strB = b("color effect", parameters.getSupportedColorEffects(), "negative");
        if (strB != null) {
            parameters.setColorEffect(strB);
        }
    }

    public static void h(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() <= 0) {
            LogInstrumentation.i("CameraConfiguration", "Device does not support metering areas");
            return;
        }
        LogInstrumentation.i("CameraConfiguration", "Old metering areas: " + parameters.getMeteringAreas());
        List<Camera.Area> listA = a(400);
        LogInstrumentation.i("CameraConfiguration", "Setting metering area to : " + k(listA));
        parameters.setMeteringAreas(listA);
    }

    public static void i(Camera.Parameters parameters, boolean z) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strB = z ? b("flash mode", supportedFlashModes, "torch", "on") : b("flash mode", supportedFlashModes, "off");
        if (strB != null) {
            if (strB.equals(parameters.getFlashMode())) {
                LogInstrumentation.i("CameraConfiguration", "Flash mode already set to " + strB);
                return;
            }
            LogInstrumentation.i("CameraConfiguration", "Setting flash mode to " + strB);
            parameters.setFlashMode(strB);
        }
    }

    public static void j(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported()) {
            LogInstrumentation.i("CameraConfiguration", "This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            LogInstrumentation.i("CameraConfiguration", "Video stabilization already enabled");
        } else {
            LogInstrumentation.i("CameraConfiguration", "Enabling video stabilization...");
            parameters.setVideoStabilization(true);
        }
    }

    private static String k(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        return sb.toString();
    }
}
