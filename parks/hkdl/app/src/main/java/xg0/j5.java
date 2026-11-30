package xg0;

import android.content.Context;
import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j5 {
    public final c3 a(Context context, Camera camera, n2 n2Var) {
        c3 p1Var;
        if (context == null) {
            zg0.e.b(this, "Device manager must be set to create CameraStrategy", new Object[0]);
            throw new NullPointerException("Device manager must be set to create CameraStrategy");
        }
        if (camera == null) {
            zg0.e.b(this, "Cannot create strategy for null camera!", new Object[0]);
            throw new NullPointerException("Cannot create strategy for null camera!");
        }
        if (n2Var == null) {
            zg0.e.b(this, "Cannot create strategy with empty settings", new Object[0]);
            throw new NullPointerException("Cannot create strategy with empty settings");
        }
        VideoResolutionPreset videoResolutionPreset = n2Var.a;
        if (videoResolutionPreset == VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT) {
            List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zg0.e.g(this, "Device camera is not HD ready!", new Object[0]);
                        p1Var = new y1(camera);
                        break;
                    }
                    Camera.Size next = it.next();
                    if (Math.min(next.width, next.height) >= 720) {
                        zg0.e.g(this, "Device camera is HD ready!", new Object[0]);
                        p1Var = new d5(camera);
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
        u5 u5VarA = p4.c().a();
        int i = u5VarA == null ? -1 : u5VarA.e;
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
