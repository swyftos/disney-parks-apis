package apptentive.com.android.feedback.textmodal;

import android.app.Activity;
import android.os.Bundle;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import fb.g;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalSupportFragmentManagerActivity;", "Landroidx/appcompat/app/d;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "onPause", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class TextModalSupportFragmentManagerActivity extends androidx.appcompat.app.d implements ApptentiveActivityInfo, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("TextModalSupportFragmentManagerActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "TextModalSupportFragmentManagerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "TextModalSupportFragmentManagerActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        Apptentive.registerApptentiveActivityInfoCallback(this);
        TraceMachine.exitMethod();
    }

    protected void onPause() {
        super/*androidx.fragment.app.r*/.onPause();
        Apptentive.unregisterApptentiveActivityInfoCallback();
    }

    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        g gVar = g.a;
        fb.d.l(gVar.m(), "TextModalSupportFragmentHostActivity launched");
        Apptentive.registerApptentiveActivityInfoCallback(this);
        TextModalDialogFragment textModalDialogFragment = new TextModalDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_SDK_HOST_ACTIVITY", true);
        textModalDialogFragment.setArguments(bundle);
        textModalDialogFragment.show(getSupportFragmentManager(), TextModalInteraction.TAG);
        fb.d.b(gVar.m(), "Note dialog shown");
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
