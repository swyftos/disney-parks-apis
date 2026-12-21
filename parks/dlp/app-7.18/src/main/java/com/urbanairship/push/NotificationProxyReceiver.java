package com.urbanairship.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.Autopilot;
import com.urbanairship.PendingResult;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NotificationProxyReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        Autopilot.automaticTakeOff(context);
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("NotificationProxyReceiver - unable to receive intent, takeOff not called.", new Object[0]);
            return;
        }
        if (intent == null || intent.getAction() == null) {
            return;
        }
        UALog.v("Received intent: %s", new Object[]{intent.getAction()});
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        final PendingResult pendingResultProcess = new NotificationIntentProcessor(context, intent).process();
        AirshipExecutors.threadPoolExecutor().execute(new Runnable() { // from class: com.urbanairship.push.NotificationProxyReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UALog.v("Finished processing notification intent with result %s.", new Object[]{(Boolean) pendingResultProcess.get(9L, TimeUnit.SECONDS)});
                } catch (InterruptedException | ExecutionException e) {
                    UALog.e(e, "NotificationProxyReceiver - Exception when processing notification intent.", new Object[0]);
                    Thread.currentThread().interrupt();
                } catch (TimeoutException unused) {
                    UALog.e("NotificationProxyReceiver - Application took too long to process notification intent.", new Object[0]);
                }
                pendingResultGoAsync.finish();
            }
        });
    }
}
