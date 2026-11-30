package com.yasirkula.unity;

import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeShareFragment extends Fragment implements TraceFieldInterface {
    public static final String EMAIL_RECIPIENTS_ID = "NS_EMAIL_RECIPIENTS";
    public static final String FILES_ID = "NS_FILES";
    public static final String MIMES_ID = "NS_MIMES";
    private static final int SHARE_RESULT_CODE = 774457;
    public static final String SUBJECT_ID = "NS_SUBJECT";
    public static final String TARGET_CLASS_ID = "NS_TARGET_CLASS";
    public static final String TARGET_PACKAGE_ID = "NS_TARGET_PACKAGE";
    public static final String TEXT_ID = "NS_TEXT";
    public static final String TITLE_ID = "NS_TITLE";
    public Trace _nr_trace;

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != SHARE_RESULT_CODE) {
            return;
        }
        if (NativeShare.shareResultReceiver != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Reported share result (may not be correct): ");
            sb.append(i2 == -1);
            LogInstrumentation.d("Unity", sb.toString());
            if (i2 == -1) {
                NativeShare.shareResultReceiver.OnShareCompleted(1, "");
            } else {
                NativeShare.shareResultReceiver.OnShareCompleted(2, "");
            }
        } else {
            LogInstrumentation.e("Unity", "NativeShareResultReceiver was null!");
        }
        getFragmentManager().beginTransaction().remove(this).commit();
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("NativeShareFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NativeShareFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NativeShareFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (NativeShare.shareResultReceiver == null) {
            getFragmentManager().beginTransaction().remove(this).commit();
        } else {
            ArrayList arrayList = new ArrayList();
            Intent intentCreateIntentFromBundle = NativeShare.CreateIntentFromBundle(getActivity(), getArguments(), arrayList);
            String string = getArguments().getString(TITLE_ID);
            intentCreateIntentFromBundle.setFlags(268435456);
            try {
                Intent intentCreateChooser = Intent.createChooser(intentCreateIntentFromBundle, string, NativeShareBroadcastListener.Initialize(getActivity()));
                if (arrayList.size() > 0) {
                    NativeShare.GrantURIPermissionsToShareIntentTargets(getActivity(), getActivity().getPackageManager().queryIntentActivities(intentCreateChooser, 65536), arrayList);
                }
                startActivityForResult(intentCreateChooser, SHARE_RESULT_CODE);
            } catch (ActivityNotFoundException unused2) {
                Toast.makeText(getActivity(), "No apps can perform this action.", 1).show();
                onActivityResult(SHARE_RESULT_CODE, 0, null);
            }
        }
        TraceMachine.exitMethod();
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
