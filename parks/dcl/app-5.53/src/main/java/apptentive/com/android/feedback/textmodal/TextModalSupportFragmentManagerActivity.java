package apptentive.com.android.feedback.textmodal;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextModalSupportFragmentManagerActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0014¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalSupportFragmentManagerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "getApptentiveActivityInfo", "Landroid/app/Activity;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class TextModalSupportFragmentManagerActivity extends AppCompatActivity implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("TextModalSupportFragmentManagerActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "TextModalSupportFragmentManagerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "TextModalSupportFragmentManagerActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        Apptentive.registerApptentiveActivityInfoCallback(this);
        TraceMachine.exitMethod();
    }

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        LogTags logTags = LogTags.INSTANCE;
        Log.v(logTags.getINTERACTIONS(), "TextModalSupportFragmentHostActivity launched");
        Apptentive.registerApptentiveActivityInfoCallback(this);
        TextModalDialogFragment textModalDialogFragment = new TextModalDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_SDK_HOST_ACTIVITY", true);
        textModalDialogFragment.setArguments(bundle);
        textModalDialogFragment.show(getSupportFragmentManager(), TextModalInteraction.TAG);
        Log.d(logTags.getINTERACTIONS(), "Note dialog shown");
    }

    protected void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        Apptentive.unregisterApptentiveActivityInfoCallback();
    }
}
