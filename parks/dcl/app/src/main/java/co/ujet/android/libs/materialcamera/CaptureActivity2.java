package co.ujet.android.libs.materialcamera;

import androidx.fragment.app.Fragment;
import co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity;
import co.ujet.android.libs.materialcamera.internal.Camera2Fragment;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureActivity2 extends BaseCaptureActivity {
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity
    public final Fragment k2() {
        Camera2Fragment camera2Fragment = new Camera2Fragment();
        camera2Fragment.setRetainInstance(true);
        return camera2Fragment;
    }
}
