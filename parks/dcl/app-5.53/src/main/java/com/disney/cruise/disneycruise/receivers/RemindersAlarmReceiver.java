package com.disney.cruise.disneycruise.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.model.ActivityReminder;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.disney.cruise.disneycruise.notifications.RemindersNotificationHelper;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RemindersAlarmReceiver extends BroadcastReceiver {
    public static final String TAG = "RemindersAlarmReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str = TAG;
        if (!str.equals(intent.getAction()) || ((DclApplication) context.getApplicationContext()).getDclCommonsComponent().provideGtmConfig().isAvoidShowOnboardNotification()) {
            return;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, str);
        wakeLockNewWakeLock.acquire();
        ActivityReminder fromJson = ActivityReminder.getFromJson(intent.getStringExtra("reminder"));
        if (fromJson != null) {
            if ((fromJson.getFullStartDate().getTime() - fromJson.getReminderTime()) - OnBoardDateUtils.getCurrentDate().getTime() > 0) {
                return;
            }
            if (fromJson.hasMealPeriodType()) {
                String lowerCase = fromJson.getPlan().mealPeriodType.toLowerCase();
                lowerCase.getClass();
                if (lowerCase.equals("breakfast")) {
                    fromJson.getPlan().setType(4);
                } else if (lowerCase.equals("dinner")) {
                    fromJson.getPlan().setType(2);
                }
            }
            RemindersNotificationHelper.notify(context, fromJson);
            RemindersManager.getInstance().markTriggeredReminder(fromJson);
        }
        wakeLockNewWakeLock.release();
    }
}
