package com.unity3d.plugin;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
public class UnityAndroidPermissions {

    interface IPermissionRequestResult {
        void OnPermissionDenied(String str);

        void OnPermissionGranted(String str);
    }

    public boolean IsPermissionGranted(Activity activity, String str) {
        return activity != null && activity.checkSelfPermission(str) == 0;
    }

    public void RequestPermissionAsync(Activity activity, String[] strArr, IPermissionRequestResult iPermissionRequestResult) {
        if (activity == null || strArr == null || iPermissionRequestResult == null) {
            return;
        }
        PermissionFragment permissionFragment = new PermissionFragment(iPermissionRequestResult);
        Bundle bundle = new Bundle();
        bundle.putStringArray("PermissionNames", strArr);
        permissionFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(0, permissionFragment);
        fragmentTransactionBeginTransaction.commit();
    }
}
