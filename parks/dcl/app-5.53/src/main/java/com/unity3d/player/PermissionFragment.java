package com.unity3d.player;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class PermissionFragment extends Fragment implements TraceFieldInterface {
    public static final String PERMISSION_NAMES = "PermissionNames";
    public static final int UNITY_PERMISSION_REQUEST_CODE = 96489;
    public Trace _nr_trace;
    private final Activity m_Activity;
    private final Looper m_Looper;
    private final IPermissionRequestCallbacks m_ResultCallbacks;

    public PermissionFragment() {
        this.m_ResultCallbacks = null;
        this.m_Activity = null;
        this.m_Looper = null;
    }

    public PermissionFragment(Activity activity, IPermissionRequestCallbacks iPermissionRequestCallbacks) {
        this.m_ResultCallbacks = iPermissionRequestCallbacks;
        this.m_Activity = activity;
        this.m_Looper = Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportAllDenied(String[] strArr) {
        for (String str : strArr) {
            this.m_ResultCallbacks.onPermissionDenied(str);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("PermissionFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "PermissionFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PermissionFragment#onCreate", null);
        }
        super.onCreate(bundle);
        requestPermissions(getArguments().getStringArray("PermissionNames"), UNITY_PERMISSION_REQUEST_CODE);
        TraceMachine.exitMethod();
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        StringBuilder sb;
        String str;
        if (i != 96489) {
            return;
        }
        if (strArr.length == 0) {
            AbstractC0270z.Log(4, "Permission request dismissed, considering all as denied");
            if (this.m_ResultCallbacks != null && this.m_Activity != null && this.m_Looper != null) {
                String[] stringArray = getArguments().getStringArray("PermissionNames");
                if (this.m_ResultCallbacks instanceof UnityPermissions.ModalWaitForPermissionResponse) {
                    reportAllDenied(stringArray);
                } else {
                    new Handler(this.m_Looper).post(new H(this, stringArray));
                }
            }
        } else {
            for (int i2 = 0; i2 < strArr.length && i2 < iArr.length; i2++) {
                if (iArr[i2] == -1) {
                    sb = new StringBuilder();
                    sb.append(strArr[i2]);
                    str = " denied.\n";
                } else {
                    sb = new StringBuilder();
                    sb.append(strArr[i2]);
                    str = " granted";
                }
                sb.append(str);
                AbstractC0270z.Log(4, sb.toString());
                IPermissionRequestCallbacks iPermissionRequestCallbacks = this.m_ResultCallbacks;
                if (iPermissionRequestCallbacks != null && this.m_Activity != null && this.m_Looper != null) {
                    if (iPermissionRequestCallbacks instanceof UnityPermissions.ModalWaitForPermissionResponse) {
                        iPermissionRequestCallbacks.onPermissionGranted(strArr[i2]);
                    } else {
                        String str2 = strArr[i2];
                        if (str2 == null) {
                            str2 = "<null>";
                        }
                        new Handler(this.m_Looper).post(new I(this.m_ResultCallbacks, str2, iArr[i2], this.m_Activity.shouldShowRequestPermissionRationale(str2)));
                    }
                }
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commit();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
