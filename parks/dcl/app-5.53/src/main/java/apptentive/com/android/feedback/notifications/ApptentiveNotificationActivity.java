package apptentive.com.android.feedback.notifications;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.EngagementCallback;
import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveNotificationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\tB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0014¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/notifications/ApptentiveNotificationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "getApptentiveActivityInfo", "Landroid/app/Activity;", "handleEventIntent", "", "onResume", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class ApptentiveNotificationActivity extends AppCompatActivity implements ApptentiveActivityInfo, TraceFieldInterface {
    private static final String APPTENTIVE_NOTIFICATION = "notification";
    public static final String APPTENTIVE_NOTIFICATION_EVENT = "notification_event";
    public static final String APPTENTIVE_NOTIFICATION_MESSAGE_CENTER = "notification_message_center";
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

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
        handleEventIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleEventIntent() {
        String stringExtra = getIntent().getStringExtra(APPTENTIVE_NOTIFICATION_EVENT);
        LogTags logTags = LogTags.INSTANCE;
        Log.d(logTags.getPUSH_NOTIFICATION(), "Event extra from push intent: " + stringExtra);
        if (Intrinsics.areEqual(stringExtra, APPTENTIVE_NOTIFICATION_MESSAGE_CENTER)) {
            Apptentive.showMessageCenter$default(null, new EngagementCallback() { // from class: apptentive.com.android.feedback.notifications.ApptentiveNotificationActivity$$ExternalSyntheticLambda0
                @Override // apptentive.com.android.feedback.EngagementCallback
                public final void onComplete(EngagementResult engagementResult) {
                    ApptentiveNotificationActivity.handleEventIntent$lambda$0(this.f$0, engagementResult);
                }
            }, 1, null);
            return;
        }
        Log.e(logTags.getPUSH_NOTIFICATION(), "Unknown event type: " + stringExtra);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void handleEventIntent$lambda$0(ApptentiveNotificationActivity apptentiveNotificationActivity, EngagementResult engagementResult) {
        Intrinsics.checkNotNullParameter(apptentiveNotificationActivity, "this$0");
        if (engagementResult instanceof EngagementResult.InteractionShown) {
            Log.i(LogTags.INSTANCE.getMESSAGE_CENTER(), "Message Center shown from Notification");
            apptentiveNotificationActivity.finish();
        } else {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Error showing Message Center");
            apptentiveNotificationActivity.finish();
        }
    }
}
