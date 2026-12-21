package co.ujet.android.libs.materialcamera;

import androidx.fragment.app.Fragment;
import co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity;
import co.ujet.android.libs.materialcamera.internal.CameraFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CaptureActivity extends BaseCaptureActivity {
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureActivity
    public final Fragment k2() {
        CameraFragment cameraFragment = new CameraFragment();
        cameraFragment.setRetainInstance(true);
        return cameraFragment;
    }
}
