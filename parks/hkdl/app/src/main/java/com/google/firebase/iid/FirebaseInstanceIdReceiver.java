package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.l0;
import com.google.firebase.messaging.m;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    private static Intent a(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    protected int onMessageReceive(Context context, CloudMessage cloudMessage) {
        try {
            return ((Integer) Tasks.await(new m(context).g(cloudMessage.getIntent()))).intValue();
        } catch (InterruptedException | ExecutionException e) {
            LogInstrumentation.e("FirebaseMessaging", "Failed to send message to service.", e);
            return 500;
        }
    }

    protected void onNotificationDismissed(Context context, Bundle bundle) {
        Intent intentA = a(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (l0.E(intentA)) {
            l0.v(intentA);
        }
    }
}
