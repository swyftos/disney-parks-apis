package com.adobe.marketing.mobile.messaging;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.Messaging;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class MessagingPushTrackerActivity extends Activity implements TraceFieldInterface {
    public Trace a;

    private void a(Intent intent) {
        String stringExtra = intent.getStringExtra("actionUri");
        if (td.m.a(stringExtra)) {
            e();
        } else {
            f(stringExtra);
        }
    }

    private void b(Intent intent) {
        Messaging.j(intent, true, intent.getStringExtra("actionId"));
        String stringExtra = intent.getStringExtra("messageId");
        if (td.m.a(stringExtra)) {
            ed.t.f("Messaging", "MessagingPushTrackerActivity", "Message ID is null or empty. Unable to dismiss the notification.", new Object[0]);
        } else {
            ((NotificationManager) getApplicationContext().getSystemService("notification")).cancel(stringExtra.hashCode());
        }
        a(intent);
    }

    private void c(Intent intent) {
        Messaging.j(intent, false, "Dismiss");
    }

    private void d(Intent intent) {
        Messaging.j(intent, true, null);
        a(intent);
    }

    private void e() {
        Intent launchIntentForPackage;
        Activity activityC = ed.k0.f().a().c();
        if (activityC != null) {
            launchIntentForPackage = new Intent(activityC, activityC.getClass());
        } else {
            ed.t.a("Messaging", "MessagingPushTrackerActivity", "There is no active activity. Starting the launcher Activity.", new Object[0]);
            launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        }
        if (launchIntentForPackage == null) {
            ed.t.f("Messaging", "MessagingPushTrackerActivity", "Unable to create an intent to open the application from the notification interaction.", new Object[0]);
        } else {
            launchIntentForPackage.setFlags(603979776);
            startActivity(launchIntentForPackage);
        }
    }

    private void f(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
            ed.t.f("Messaging", "MessagingPushTrackerActivity", "Unable to open the URI from the notification interaction. URI: %s", str);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("MessagingPushTrackerActivity");
        try {
            TraceMachine.enterMethod(this.a, "MessagingPushTrackerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MessagingPushTrackerActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            ed.t.f("Messaging", "MessagingPushTrackerActivity", "Intent is null. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String action = intent.getAction();
        if (td.m.a(action)) {
            ed.t.f("Messaging", "MessagingPushTrackerActivity", "Intent action is null or empty. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        action.getClass();
        switch (action) {
            case "Notification Dismissed":
                c(intent);
                break;
            case "Notification Button Clicked":
                b(intent);
                break;
            case "Notification Opened":
                d(intent);
                break;
        }
        finish();
        TraceMachine.exitMethod();
    }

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
}
