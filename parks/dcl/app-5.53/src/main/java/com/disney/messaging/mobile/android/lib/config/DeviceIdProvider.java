package com.disney.messaging.mobile.android.lib.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeviceIdProvider {
    private long BACKOFF_MILLI_SECONDS = 100;
    private int MAX_ATTEMPTS = 5;
    private Context context;

    public DeviceIdProvider(Context context) {
        this.context = context;
    }

    private void getRegistrationID() {
        FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() { // from class: com.disney.messaging.mobile.android.lib.config.DeviceIdProvider.1
            public void onComplete(Task<InstanceIdResult> task) {
                try {
                    if (task.getResult() != null && task.isSuccessful()) {
                        DeviceIdProvider.this.setFirebaseToken(((InstanceIdResult) task.getResult()).getToken());
                        return;
                    }
                    UmLog.error("Getting Firebase Instance Id failed", task.getException());
                } catch (Exception e) {
                    UmLog.error("Error getting Firebase token", e);
                }
            }
        });
    }

    public String getDeviceToken() {
        String firebaseToken = getFirebaseToken();
        if (!TextUtils.isEmpty(firebaseToken)) {
            return firebaseToken;
        }
        String firebaseInstance = getFirebaseInstance(this.MAX_ATTEMPTS, this.BACKOFF_MILLI_SECONDS);
        if (firebaseInstance == null) {
            return null;
        }
        return firebaseInstance;
    }

    private String getFirebaseInstance(int i, long j) {
        String firebaseToken = getFirebaseToken();
        if (!TextUtils.isEmpty(firebaseToken)) {
            return firebaseToken;
        }
        if (i > 0) {
            UmLog.warning("retrying to get device token on FCM", new Object[0]);
            getRegistrationID();
            sleepThread(j);
            return getFirebaseInstance(i - 1, j * 2);
        }
        UmLog.warning("Could not get a device token on FCM", new Object[0]);
        return null;
    }

    private void sleepThread(long j) {
        try {
            UmLog.status("Sleeping for " + j + " ms before retry", new Object[0]);
            Thread.sleep(j);
        } catch (InterruptedException unused) {
            UmLog.status("Thread interrupted: abort remaining retries!", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    public String getFirebaseToken() {
        String string = this.context.getSharedPreferences("DEVICE_TOKEN_PREFERENCES", 0).getString("DEVICE_TOKEN", "");
        UmLog.status("Loading device id: " + string, new Object[0]);
        return string;
    }

    public void setFirebaseToken(String str) {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("DEVICE_TOKEN_PREFERENCES", 0);
        UmLog.status("Saving deviceId: " + str, new Object[0]);
        sharedPreferences.edit().putString("DEVICE_TOKEN", str).apply();
    }
}
