package xg0;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class v {
    public final Activity a;
    public final Fragment b;
    public final androidx.fragment.app.Fragment c;
    public final Context d;

    public v(androidx.fragment.app.Fragment fragment) {
        this.c = fragment;
        this.d = fragment.getContext();
    }

    public final Context a() {
        return this.d;
    }

    public final SharedPreferences b() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getActivity().getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        Activity activity = this.a;
        if (activity != null) {
            return activity.getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        androidx.fragment.app.Fragment fragment2 = this.c;
        if (fragment2 != null) {
            return fragment2.getActivity().getSharedPreferences("CameraPermissionManager.prefs", 0);
        }
        return null;
    }

    public final boolean c() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.shouldShowRequestPermissionRationale("android.permission.CAMERA");
        }
        Activity activity = this.a;
        if (activity != null) {
            return activity.shouldShowRequestPermissionRationale("android.permission.CAMERA");
        }
        androidx.fragment.app.Fragment fragment2 = this.c;
        return fragment2 != null && fragment2.shouldShowRequestPermissionRationale("android.permission.CAMERA");
    }

    public final int d() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getActivity().checkSelfPermission("android.permission.CAMERA");
        }
        Activity activity = this.a;
        if (activity != null) {
            return activity.checkSelfPermission("android.permission.CAMERA");
        }
        androidx.fragment.app.Fragment fragment2 = this.c;
        if (fragment2 != null) {
            return fragment2.getActivity().checkSelfPermission("android.permission.CAMERA");
        }
        return -1;
    }

    public final void e(String[] strArr) {
        Fragment fragment = this.b;
        if (fragment != null) {
            fragment.requestPermissions(strArr, 69);
        }
        Activity activity = this.a;
        if (activity != null) {
            activity.requestPermissions(strArr, 69);
        }
        androidx.fragment.app.Fragment fragment2 = this.c;
        if (fragment2 != null) {
            fragment2.requestPermissions(strArr, 69);
        }
    }
}
