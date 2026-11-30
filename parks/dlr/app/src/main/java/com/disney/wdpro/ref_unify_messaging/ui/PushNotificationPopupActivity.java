package com.disney.wdpro.ref_unify_messaging.ui;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.c;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import z50.f;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Instrumented
public class PushNotificationPopupActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;
    private com.disney.wdpro.ref_unify_messaging.model.b pushNotificationData;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PushNotificationPopupActivity.this.finish();
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            PushNotificationPopupActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("PushNotificationPopupActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "PushNotificationPopupActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PushNotificationPopupActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setContentView(f.activity_push_notification_popup);
        if (bundle != null) {
            this.pushNotificationData = (com.disney.wdpro.ref_unify_messaging.model.b) bundle.getSerializable("com.disney.wdpro.ref_unify_messaging.util.PushNotificationConstants.keyNotificationData");
        } else {
            this.pushNotificationData = (com.disney.wdpro.ref_unify_messaging.model.b) getIntent().getSerializableExtra("com.disney.wdpro.ref_unify_messaging.util.PushNotificationConstants.keyNotificationData");
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.pushNotificationData = (com.disney.wdpro.ref_unify_messaging.model.b) intent.getSerializableExtra("com.disney.wdpro.ref_unify_messaging.util.PushNotificationConstants.keyNotificationData");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        new c.a(this).setTitle(this.pushNotificationData.b()).h(this.pushNotificationData.a()).l(new b()).setPositiveButton(R.string.ok, new a()).r();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("com.disney.wdpro.ref_unify_messaging.util.PushNotificationConstants.keyNotificationData", this.pushNotificationData);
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
