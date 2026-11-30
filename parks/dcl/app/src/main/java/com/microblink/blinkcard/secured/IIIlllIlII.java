package com.microblink.blinkcard.secured;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IIIlllIlII {
    public final Fragment IlIllIlIIl;
    public final androidx.fragment.app.Fragment IllIIIllII;
    public final Context llIIIlllll;
    public final Activity llIIlIlIIl;

    public IIIlllIlII(Activity activity) {
        this.llIIlIlIIl = activity;
        this.llIIIlllll = activity;
    }

    public final Context IlIllIlIIl() {
        return this.llIIIlllll;
    }

    public final SharedPreferences IllIIIllII() {
        Fragment fragment = this.IlIllIlIIl;
        if (fragment != null) {
            return fragment.getActivity().getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        Activity activity = this.llIIlIlIIl;
        if (activity != null) {
            return activity.getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        androidx.fragment.app.Fragment fragment2 = this.IllIIIllII;
        if (fragment2 != null) {
            return fragment2.getActivity().getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        return null;
    }

    public final boolean llIIIlllll() {
        Fragment fragment = this.IlIllIlIIl;
        if (fragment != null) {
            return fragment.shouldShowRequestPermissionRationale("android.permission.CAMERA");
        }
        Activity activity = this.llIIlIlIIl;
        if (activity != null) {
            return activity.shouldShowRequestPermissionRationale("android.permission.CAMERA");
        }
        androidx.fragment.app.Fragment fragment2 = this.IllIIIllII;
        return fragment2 != null && fragment2.shouldShowRequestPermissionRationale("android.permission.CAMERA");
    }

    public final int llIIlIlIIl() {
        Fragment fragment = this.IlIllIlIIl;
        if (fragment != null) {
            return fragment.getActivity().checkSelfPermission("android.permission.CAMERA");
        }
        Activity activity = this.llIIlIlIIl;
        if (activity != null) {
            return activity.checkSelfPermission("android.permission.CAMERA");
        }
        androidx.fragment.app.Fragment fragment2 = this.IllIIIllII;
        if (fragment2 != null) {
            return fragment2.getActivity().checkSelfPermission("android.permission.CAMERA");
        }
        return -1;
    }

    public IIIlllIlII(Fragment fragment) {
        this.IlIllIlIIl = fragment;
        this.llIIIlllll = fragment.getActivity();
    }

    public IIIlllIlII(androidx.fragment.app.Fragment fragment) {
        this.IllIIIllII = fragment;
        this.llIIIlllll = fragment.getContext();
    }

    public final void llIIlIlIIl(String[] strArr) {
        Fragment fragment = this.IlIllIlIIl;
        if (fragment != null) {
            fragment.requestPermissions(strArr, 69);
        }
        Activity activity = this.llIIlIlIIl;
        if (activity != null) {
            activity.requestPermissions(strArr, 69);
        }
        androidx.fragment.app.Fragment fragment2 = this.IllIIIllII;
        if (fragment2 != null) {
            fragment2.requestPermissions(strArr, 69);
        }
    }
}
