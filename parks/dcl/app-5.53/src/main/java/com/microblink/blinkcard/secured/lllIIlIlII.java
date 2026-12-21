package com.microblink.blinkcard.secured;

import android.content.Context;
import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllIIlIlII {
    public final lIIlllIIlI llIIlIlIIl(Context context, Camera camera, lIIIIIllIl liiiiillil) {
        lIIlllIIlI ilIllIIIIl;
        if (context == null) {
            Log.e(this, "Device manager must be set to create CameraStrategy", new Object[0]);
            throw new NullPointerException("Device manager must be set to create CameraStrategy");
        }
        if (camera == null) {
            Log.e(this, "Cannot create strategy for null camera!", new Object[0]);
            throw new NullPointerException("Cannot create strategy for null camera!");
        }
        if (liiiiillil == null) {
            Log.e(this, "Cannot create strategy with empty settings", new Object[0]);
            throw new NullPointerException("Cannot create strategy with empty settings");
        }
        VideoResolutionPreset videoResolutionPreset = liiiiillil.llIIlIlIIl;
        if (videoResolutionPreset == VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT) {
            List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Log.i(this, "Device camera is not HD ready!", new Object[0]);
                        ilIllIIIIl = new IllIIlIIIl(camera);
                        break;
                    }
                    Camera.Size next = it.next();
                    if (Math.min(next.width, next.height) >= 720) {
                        Log.i(this, "Device camera is HD ready!", new Object[0]);
                        ilIllIIIIl = new llIlllIIIl(camera);
                        break;
                    }
                }
            } else {
                ilIllIIIIl = new IllIIlIIIl(camera);
                break;
            }
        } else {
            ilIllIIIIl = new IlIllIIIIl(camera, videoResolutionPreset);
        }
        lllllIIIlI llllliiiliIlIllIlIIl = llIIllllIl.IllIIIllII().IlIllIlIIl();
        int i = llllliiiliIlIllIlIIl == null ? -1 : llllliiiliIlIllIlIIl.IllIIIIllI;
        if (i != -1) {
            ilIllIIIIl.IllIIIllII = i;
        } else {
            List<String> supportedFocusModes = camera.getParameters().getSupportedFocusModes();
            if (supportedFocusModes == null || !supportedFocusModes.contains("continuous-picture")) {
                ilIllIIIIl.IllIIIllII = 300;
            } else {
                ilIllIIIIl.IllIIIllII = 0;
            }
        }
        ilIllIIIIl.llIIlIlIIl();
        return ilIllIIIIl;
    }
}
