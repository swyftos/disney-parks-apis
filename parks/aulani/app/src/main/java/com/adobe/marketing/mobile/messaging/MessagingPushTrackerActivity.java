package com.adobe.marketing.mobile.messaging;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MessagingPushTrackerActivity extends Activity implements TraceFieldInterface {
    private static final String SELF_TAG = "MessagingPushTrackerActivity";
    public Trace _nr_trace;

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing(SELF_TAG);
        try {
            TraceMachine.enterMethod(this._nr_trace, "MessagingPushTrackerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MessagingPushTrackerActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Intent is null. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String action = intent.getAction();
        if (StringUtils.isNullOrEmpty(action)) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Intent action is null or empty. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        action.hashCode();
        if (action.equals("Notification Button Clicked")) {
            handlePushButtonClicked(intent);
        } else if (action.equals("Notification Opened")) {
            handlePushOpen(intent);
        }
        finish();
        TraceMachine.exitMethod();
    }

    private void handlePushOpen(Intent intent) {
        Messaging.handleNotificationResponse(intent, true, null);
        executePushAction(intent);
    }

    private void handlePushButtonClicked(Intent intent) {
        Messaging.handleNotificationResponse(intent, true, intent.getStringExtra(PushTemplateConstants.TrackingKeys.ACTION_ID));
        String stringExtra = intent.getStringExtra(MessagingConstants.Push.TrackingKeys.MESSAGE_ID);
        if (!StringUtils.isNullOrEmpty(stringExtra)) {
            ((NotificationManager) getApplicationContext().getSystemService("notification")).cancel(stringExtra.hashCode());
        } else {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Message ID is null or empty. Unable to dismiss the notification.", new Object[0]);
        }
        executePushAction(intent);
    }

    private void executePushAction(Intent intent) {
        String stringExtra = intent.getStringExtra(PushTemplateConstants.TrackingKeys.ACTION_URI);
        if (StringUtils.isNullOrEmpty(stringExtra)) {
            openApplication();
        } else {
            openUri(stringExtra);
        }
    }

    private void openApplication() {
        Intent launchIntentForPackage;
        Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (currentActivity == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "There is no active activity. Starting the launcher Activity.", new Object[0]);
            launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        } else {
            launchIntentForPackage = new Intent(currentActivity, currentActivity.getClass());
        }
        if (launchIntentForPackage == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an intent to open the application from the notification interaction.", new Object[0]);
        } else {
            launchIntentForPackage.setFlags(603979776);
            startActivity(launchIntentForPackage);
        }
    }

    private void openUri(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to open the URI from the notification interaction. URI: %s", str);
        }
    }
}
