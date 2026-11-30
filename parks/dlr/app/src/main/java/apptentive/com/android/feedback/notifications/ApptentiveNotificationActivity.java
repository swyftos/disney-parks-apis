package apptentive.com.android.feedback.notifications;

import android.app.Activity;
import androidx.appcompat.app.d;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.EngagementCallback;
import apptentive.com.android.feedback.EngagementResult;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u00012\u00020\u0002:\u0001\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/notifications/ApptentiveNotificationActivity;", "Landroidx/appcompat/app/d;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "", "handleEventIntent", "onResume", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class ApptentiveNotificationActivity extends d implements ApptentiveActivityInfo, TraceFieldInterface {

    @NotNull
    private static final String APPTENTIVE_NOTIFICATION = "notification";

    @NotNull
    public static final String APPTENTIVE_NOTIFICATION_EVENT = "notification_event";

    @NotNull
    public static final String APPTENTIVE_NOTIFICATION_MESSAGE_CENTER = "notification_message_center";
    public Trace _nr_trace;

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleEventIntent() {
        String stringExtra = getIntent().getStringExtra(APPTENTIVE_NOTIFICATION_EVENT);
        g gVar = g.a;
        fb.d.b(gVar.x(), "Event extra from push intent: " + stringExtra);
        if (Intrinsics.areEqual(stringExtra, APPTENTIVE_NOTIFICATION_MESSAGE_CENTER)) {
            Apptentive.showMessageCenter$default(null, new EngagementCallback() { // from class: apptentive.com.android.feedback.notifications.a
                @Override // apptentive.com.android.feedback.EngagementCallback
                public final void onComplete(EngagementResult engagementResult) {
                    ApptentiveNotificationActivity.handleEventIntent$lambda$0(this.a, engagementResult);
                }
            }, 1, null);
            return;
        }
        fb.d.d(gVar.x(), "Unknown event type: " + stringExtra);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void handleEventIntent$lambda$0(ApptentiveNotificationActivity apptentiveNotificationActivity, EngagementResult engagementResult) {
        Intrinsics.checkNotNullParameter(apptentiveNotificationActivity, "this$0");
        if (engagementResult instanceof EngagementResult.InteractionShown) {
            fb.d.h(g.a.p(), "Message Center shown from Notification");
            apptentiveNotificationActivity.finish();
        } else {
            fb.d.d(g.a.p(), "Error showing Message Center");
            apptentiveNotificationActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
        handleEventIntent();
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
