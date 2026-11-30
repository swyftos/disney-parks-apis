package com.yasirkula.unity;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import io.flutter.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@TargetApi(Build.API_LEVELS.API_23)
@Instrumented
public class NativeGalleryPermissionFragment extends Fragment implements TraceFieldInterface {
    public static final String MEDIA_TYPE_ID = "NG_MediaType";
    private static final int PERMISSIONS_REQUEST_CODE = 123655;
    public static final String READ_PERMISSION_ONLY = "NG_ReadOnly";
    public Trace _nr_trace;
    private final NativeGalleryPermissionReceiver permissionReceiver;

    public NativeGalleryPermissionFragment() {
        this.permissionReceiver = null;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("NativeGalleryPermissionFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NativeGalleryPermissionFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NativeGalleryPermissionFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (this.permissionReceiver == null) {
            onRequestPermissionsResult(PERMISSIONS_REQUEST_CODE, new String[0], new int[0]);
        } else if (!getArguments().getBoolean(READ_PERMISSION_ONLY) && android.os.Build.VERSION.SDK_INT < 30) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, PERMISSIONS_REQUEST_CODE);
        } else if (android.os.Build.VERSION.SDK_INT < 33 || getActivity().getApplicationInfo().targetSdkVersion < 33) {
            requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, PERMISSIONS_REQUEST_CODE);
        } else {
            ArrayList arrayList = new ArrayList(3);
            int i = getArguments().getInt(MEDIA_TYPE_ID);
            if ((i & 1) == 1) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if ((i & 2) == 2) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if ((i & 4) == 4) {
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            requestPermissions(strArr, PERMISSIONS_REQUEST_CODE);
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != PERMISSIONS_REQUEST_CODE) {
            return;
        }
        if (this.permissionReceiver == null) {
            LogInstrumentation.e("Unity", "Fragment data got reset while asking permissions!");
            getFragmentManager().beginTransaction().remove(this).commit();
            return;
        }
        int i2 = 2;
        if (strArr.length != 0 && iArr.length != 0) {
            int i3 = 1;
            int i4 = 0;
            while (true) {
                if (i4 >= strArr.length || i4 >= iArr.length) {
                    i2 = i3;
                    break;
                }
                if (iArr[i4] == -1) {
                    if (!shouldShowRequestPermissionRationale(strArr[i4])) {
                        i2 = 0;
                        break;
                    }
                    i3 = 2;
                }
                i4++;
            }
        }
        this.permissionReceiver.OnPermissionResult(i2);
        getFragmentManager().beginTransaction().remove(this).commit();
        try {
            Intent intent = new Intent(getActivity(), getActivity().getClass());
            intent.setFlags(131072);
            getActivity().startActivityIfNeeded(intent, 0);
        } catch (Exception e) {
            LogInstrumentation.e("Unity", "Exception (resume):", e);
        }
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

    public NativeGalleryPermissionFragment(NativeGalleryPermissionReceiver nativeGalleryPermissionReceiver) {
        this.permissionReceiver = nativeGalleryPermissionReceiver;
    }
}
