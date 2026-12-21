package com.microblink.blinkcard.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.secured.IIIlllIlII;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CameraPermissionManager {
    private final View IlIllIlIIl;
    private final IIIlllIlII llIIlIlIIl;
    private boolean IllIIIllII = false;
    private final llIIlIlIIl llIIIlllll = new llIIlIlIIl(this);
    private final IllIIIllII IllIIIIllI = new IllIIIllII(this);

    public CameraPermissionManager(Activity activity) {
        this.IlIllIlIIl = null;
        this.llIIlIlIIl = new IIIlllIlII(activity);
        View viewInflate = activity.getLayoutInflater().inflate(Layouts.IlIllIlIIl, (ViewGroup) null);
        this.IlIllIlIIl = viewInflate;
        viewInflate.setVisibility(8);
    }

    static boolean llIIlIlIIl(CameraPermissionManager cameraPermissionManager, Context context) {
        cameraPermissionManager.getClass();
        return context.getApplicationContext().getPackageManager().isInstantApp();
    }

    public void askForCameraPermission() {
        if (!hasCameraPermission()) {
            llIIlIlIIl();
            return;
        }
        View view = this.IlIllIlIIl;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public View getAskPermissionOverlay() {
        return this.IlIllIlIIl;
    }

    @TargetApi(23)
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.IllIIIllII = false;
        if (i != 69) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].equals("android.permission.CAMERA")) {
                if (iArr[i2] != 0) {
                    break;
                }
                SharedPreferences.Editor editorEdit = this.llIIlIlIIl.IllIIIllII().edit();
                editorEdit.putBoolean("DeniedPermission", false);
                editorEdit.apply();
                this.IlIllIlIIl.setVisibility(8);
                return;
            }
        }
        SharedPreferences.Editor editorEdit2 = this.llIIlIlIIl.IllIIIllII().edit();
        editorEdit2.putBoolean("DeniedPermission", true);
        editorEdit2.apply();
        this.IlIllIlIIl.setVisibility(0);
        View viewFindViewById = this.IlIllIlIIl.findViewById(R.id.camera_ask_permission_button);
        if (this.llIIlIlIIl.llIIIlllll()) {
            viewFindViewById.setOnClickListener(this.llIIIlllll);
        } else {
            viewFindViewById.setOnClickListener(this.IllIIIIllI);
        }
    }

    public void onResume() {
        if (hasCameraPermission()) {
            SharedPreferences.Editor editorEdit = this.llIIlIlIIl.IllIIIllII().edit();
            editorEdit.putBoolean("DeniedPermission", false);
            editorEdit.apply();
        }
    }

    public boolean hasCameraPermission() {
        return this.llIIlIlIIl.llIIlIlIIl() == 0;
    }

    static void llIIlIlIIl(CameraPermissionManager cameraPermissionManager) {
        if (cameraPermissionManager.IllIIIllII) {
            return;
        }
        cameraPermissionManager.llIIlIlIIl.llIIlIlIIl(new String[]{"android.permission.CAMERA"});
        cameraPermissionManager.IllIIIllII = true;
    }

    private void llIIlIlIIl() {
        View viewFindViewById = this.IlIllIlIIl.findViewById(R.id.camera_ask_permission_button);
        if (this.llIIlIlIIl.llIIIlllll()) {
            this.IlIllIlIIl.setVisibility(0);
            viewFindViewById.setOnClickListener(this.llIIIlllll);
        } else {
            if (this.llIIlIlIIl.IllIIIllII().getBoolean("DeniedPermission", false)) {
                this.IlIllIlIIl.setVisibility(0);
                viewFindViewById.setOnClickListener(this.IllIIIIllI);
                return;
            }
            this.IlIllIlIIl.setVisibility(8);
            if (this.IllIIIllII) {
                return;
            }
            this.llIIlIlIIl.llIIlIlIIl(new String[]{"android.permission.CAMERA"});
            this.IllIIIllII = true;
        }
    }

    public CameraPermissionManager(Fragment fragment) {
        this.IlIllIlIIl = null;
        this.llIIlIlIIl = new IIIlllIlII(fragment);
        View viewInflate = fragment.getActivity().getLayoutInflater().inflate(Layouts.IlIllIlIIl, (ViewGroup) null);
        this.IlIllIlIIl = viewInflate;
        viewInflate.setVisibility(8);
    }

    public CameraPermissionManager(androidx.fragment.app.Fragment fragment) {
        this.IlIllIlIIl = null;
        this.llIIlIlIIl = new IIIlllIlII(fragment);
        View viewInflate = fragment.getLayoutInflater().inflate(Layouts.IlIllIlIIl, (ViewGroup) null);
        this.IlIllIlIIl = viewInflate;
        viewInflate.setVisibility(8);
    }
}
