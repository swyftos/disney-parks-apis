package com.disney.hkdlreservation.camera;

import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import bp.k;
import com.disney.hkdlreservation.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u000b\u0010\u0003J/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdlreservation/camera/BaseCameraActivity;", "Lcom/disney/wdpro/support/activities/d;", "<init>", "()V", "", "requestCameraPermission", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "hideBottomNavigationBar", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onCameraPermissionGranted", "PERMISSION_REQUEST_CAMERA", "I", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseCameraActivity extends com.disney.wdpro.support.activities.d {
    public static final int $stable = com.disney.wdpro.support.activities.d.$stable;
    private final int PERMISSION_REQUEST_CAMERA;

    /* JADX WARN: Multi-variable type inference failed */
    private final void requestCameraPermission() {
        if (androidx.core.content.a.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            onCameraPermissionGranted();
        } else {
            androidx.core.app.a.f(this, new String[]{"android.permission.CAMERA"}, this.PERMISSION_REQUEST_CAMERA);
        }
    }

    protected final void hideBottomNavigationBar() {
        View viewFindViewById = findViewById(R.id.tabContainer);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public abstract void onCameraPermissionGranted();

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideBottomNavigationBar();
        requestCameraPermission();
        EdgeToEdge.d(this, (y0) null, (y0) null, 3, (Object) null);
        k.e(this, false, 1, null);
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.r*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.PERMISSION_REQUEST_CAMERA && grantResults.length == 1 && grantResults[0] == 0) {
            onCameraPermissionGranted();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        hideBottomNavigationBar();
    }
}
