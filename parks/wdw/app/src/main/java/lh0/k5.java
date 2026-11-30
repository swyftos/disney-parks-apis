package lh0;

import android.content.Context;
import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k5 {
    public final d3 a(Context context, Camera camera, o2 o2Var) {
        d3 p1Var;
        if (context == null) {
            com.microblink.blinkcard.util.b.b(this, "Device manager must be set to create CameraStrategy", new Object[0]);
            throw new NullPointerException("Device manager must be set to create CameraStrategy");
        }
        if (camera == null) {
            com.microblink.blinkcard.util.b.b(this, "Cannot create strategy for null camera!", new Object[0]);
            throw new NullPointerException("Cannot create strategy for null camera!");
        }
        if (o2Var == null) {
            com.microblink.blinkcard.util.b.b(this, "Cannot create strategy with empty settings", new Object[0]);
            throw new NullPointerException("Cannot create strategy with empty settings");
        }
        VideoResolutionPreset videoResolutionPreset = o2Var.a;
        if (videoResolutionPreset == VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT) {
            List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        com.microblink.blinkcard.util.b.g(this, "Device camera is not HD ready!", new Object[0]);
                        p1Var = new y1(camera);
                        break;
                    }
                    Camera.Size next = it.next();
                    if (Math.min(next.width, next.height) >= 720) {
                        com.microblink.blinkcard.util.b.g(this, "Device camera is HD ready!", new Object[0]);
                        p1Var = new e5(camera);
                        break;
                    }
                }
            } else {
                p1Var = new y1(camera);
                break;
            }
        } else {
            p1Var = new p1(camera, videoResolutionPreset);
        }
        v5 v5VarA = q4.c().a();
        int i = v5VarA == null ? -1 : v5VarA.e;
        if (i != -1) {
            p1Var.c = i;
        } else {
            List<String> supportedFocusModes = camera.getParameters().getSupportedFocusModes();
            if (supportedFocusModes == null || !supportedFocusModes.contains("continuous-picture")) {
                p1Var.c = 300;
            } else {
                p1Var.c = 0;
            }
        }
        p1Var.e();
        return p1Var;
    }
}
