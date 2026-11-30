package co.ujet.android.libs.materialcamera;

import androidx.fragment.app.Fragment;
import co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity;
import co.ujet.android.libs.materialcamera.internal.CameraFragment;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureActivity extends BaseCaptureActivity {
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity
    public final Fragment k2() {
        CameraFragment cameraFragment = new CameraFragment();
        cameraFragment.setRetainInstance(true);
        return cameraFragment;
    }
}
