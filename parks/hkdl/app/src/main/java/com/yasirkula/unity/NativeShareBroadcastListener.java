package com.yasirkula.unity;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.Build;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@TargetApi(Build.API_LEVELS.API_22)
@Instrumented
public class NativeShareBroadcastListener extends BroadcastReceiver {
    public static IntentSender Initialize(Context context) {
        return PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) NativeShareBroadcastListener.class), android.os.Build.VERSION.SDK_INT >= 31 ? 201326592 : 134217728).getIntentSender();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (NativeShare.shareResultReceiver == null) {
            LogInstrumentation.e("Unity", "NativeShareResultReceiver was null!");
            return;
        }
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
        if (componentName == null) {
            LogInstrumentation.d("Unity", "Shared on app: Unknown");
            NativeShare.shareResultReceiver.OnShareCompleted(1, "");
            return;
        }
        String strFlattenToString = componentName.flattenToString();
        LogInstrumentation.d("Unity", "Shared on app: " + strFlattenToString);
        NativeShare.shareResultReceiver.OnShareCompleted(1, strFlattenToString);
    }
}
