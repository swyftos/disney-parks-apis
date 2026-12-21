package com.disney.cruise.disneycruise.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.AlarmManagerCompat;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.manager.RemindersProvider;
import com.disney.cruise.disneycruise.model.ActivityReminder;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.receivers.RemindersAlarmReceiver;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class RemindersManager {
    private static RemindersManager instance;
    private AppMetricsHelper appMetricsHelper;
    private final Context context;
    private long defaultInterval;
    private final RemindersLocalData remindersLocalData;
    private final RemindersProvider remindersProvider;
    private List<ActivityReminder> storedReminders;
    private List<ActivityReminder> triggeredReminders;
    private List<ActivityReminder> upcomingReminders;

    public static RemindersManager getInstance() {
        if (instance == null) {
            instance = new RemindersManager();
        }
        return instance;
    }

    private RemindersManager() {
        Context applicationContext = DclApplication.getInstance().getApplicationContext();
        this.context = applicationContext;
        applicationContext.registerReceiver(new RemindersAlarmReceiver(), new IntentFilter(RemindersAlarmReceiver.TAG), 4);
        this.remindersProvider = new RemindersProvider();
        this.remindersLocalData = new RemindersLocalData(applicationContext);
        this.upcomingReminders = new ArrayList();
        this.storedReminders = new ArrayList();
        this.triggeredReminders = new ArrayList();
        this.appMetricsHelper = DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper();
        this.defaultInterval = RemoteConfig.newInstance(applicationContext).getNotificationReminderTime();
    }

    public void scheduleTodayReminders() {
        if (GuestData.getInstance().isAuthenticated()) {
            VoyageStateManager voyageStateManagerProvideVoyageStateManager = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideVoyageStateManager();
            if (voyageStateManagerProvideVoyageStateManager.isStatePostVoyage() || voyageStateManagerProvideVoyageStateManager.isStatePreVoyage()) {
                return;
            }
            this.remindersProvider.executeTransaction(new DatabaseCallback<List<Plan>>() { // from class: com.disney.cruise.disneycruise.notifications.RemindersManager.1
                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onSuccess(List<Plan> plans) {
                    RemindersManager.this.upcomingReminders = new ArrayList();
                    if (plans.isEmpty()) {
                        return;
                    }
                    for (Plan plan : plans) {
                        if (plan.getReminderTimes().length > 0) {
                            for (long j : plan.getReminderTimes()) {
                                if (j == plan.getLowestReminder() || OnBoardDateUtils.getCurrentDate().before(new Date(plan.getStartDate().getTime() - j))) {
                                    ActivityReminder activityReminder = new ActivityReminder(plan);
                                    activityReminder.setReminderTime(j);
                                    RemindersManager.this.upcomingReminders.add(activityReminder);
                                }
                            }
                        } else {
                            ActivityReminder activityReminder2 = new ActivityReminder(plan);
                            activityReminder2.setReminderTime(RemindersManager.this.defaultInterval);
                            RemindersManager.this.upcomingReminders.add(activityReminder2);
                        }
                    }
                    RemindersManager remindersManager = RemindersManager.this;
                    remindersManager.storedReminders = remindersManager.remindersLocalData.getUpcomingReminders();
                    RemindersManager.this.setAlarms();
                    Collections.sort(RemindersManager.this.upcomingReminders);
                    RemindersManager.this.remindersLocalData.storeUpcomingReminders(GsonInstrumentation.toJson(new Gson(), RemindersManager.this.upcomingReminders));
                }

                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onFailure(Exception e) {
                    e.printStackTrace();
                }
            });
        }
    }

    public void addReminder(Plan plan) {
        if (plan != null) {
            ArrayList arrayList = new ArrayList();
            if (plan.getReminderTimes().length > 0) {
                for (long j : plan.getReminderTimes()) {
                    if (j == plan.getLowestReminder() || OnBoardDateUtils.getCurrentDate().before(new Date(plan.getStartDate().getTime() - j))) {
                        ActivityReminder activityReminder = new ActivityReminder(plan);
                        activityReminder.setReminderTime(j);
                        setAlarm(activityReminder);
                        arrayList.add(activityReminder);
                    }
                }
            } else {
                ActivityReminder activityReminder2 = new ActivityReminder(plan);
                activityReminder2.setReminderTime(this.defaultInterval);
                setAlarm(activityReminder2);
                arrayList.add(activityReminder2);
            }
            List<ActivityReminder> upcomingReminders = this.remindersLocalData.getUpcomingReminders();
            this.storedReminders = upcomingReminders;
            upcomingReminders.addAll(arrayList);
            Collections.sort(this.storedReminders);
            this.remindersLocalData.storeUpcomingReminders(GsonInstrumentation.toJson(new Gson(), this.storedReminders));
        }
    }

    public void removeReminder(Plan plan) {
        if (plan != null) {
            ArrayList arrayList = new ArrayList();
            if (plan.getReminderTimes().length > 0) {
                for (long j : plan.getReminderTimes()) {
                    ActivityReminder activityReminder = new ActivityReminder(plan);
                    activityReminder.setReminderTime(j);
                    cancelAlarm(activityReminder);
                    arrayList.add(activityReminder);
                }
            } else {
                ActivityReminder activityReminder2 = new ActivityReminder(plan);
                activityReminder2.setReminderTime(this.defaultInterval);
                cancelAlarm(activityReminder2);
                arrayList.add(activityReminder2);
            }
            List<ActivityReminder> upcomingReminders = this.remindersLocalData.getUpcomingReminders();
            this.storedReminders = upcomingReminders;
            upcomingReminders.removeAll(arrayList);
            Collections.sort(this.storedReminders);
            this.remindersLocalData.storeUpcomingReminders(GsonInstrumentation.toJson(new Gson(), this.storedReminders));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarms() {
        try {
            AlarmManager alarmManager = (AlarmManager) this.context.getSystemService("alarm");
            this.triggeredReminders.removeIf(new Predicate() { // from class: com.disney.cruise.disneycruise.notifications.RemindersManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return RemindersManager.$r8$lambda$IsLWPo2REEZWFCOCRZ8CAkpQqT0((ActivityReminder) obj);
                }
            });
            for (ActivityReminder activityReminder : this.storedReminders) {
                Intent intent = new Intent(this.context, (Class<?>) RemindersAlarmReceiver.class);
                intent.setAction(RemindersAlarmReceiver.TAG);
                alarmManager.cancel(PendingIntent.getBroadcast(this.context, activityReminder.getId(), intent, 201326592));
            }
            for (ActivityReminder activityReminder2 : this.upcomingReminders) {
                if (!this.triggeredReminders.contains(activityReminder2)) {
                    Intent intent2 = new Intent(this.context, (Class<?>) RemindersAlarmReceiver.class);
                    intent2.setAction(RemindersAlarmReceiver.TAG);
                    intent2.putExtra("reminder", activityReminder2.getAsJson());
                    AlarmManagerCompat.setExact(alarmManager, 0, System.currentTimeMillis() + ((activityReminder2.getFullStartDate().getTime() - activityReminder2.getReminderTime()) - OnBoardDateUtils.getCurrentDate().getTime()), PendingIntent.getBroadcast(this.context, activityReminder2.getId(), intent2, 201326592));
                }
            }
        } catch (SecurityException e) {
            this.appMetricsHelper.recordHandledException(e);
        }
    }

    public static /* synthetic */ boolean $r8$lambda$IsLWPo2REEZWFCOCRZ8CAkpQqT0(ActivityReminder activityReminder) {
        return activityReminder.getPlan().getEndDateTime().getTime() < OnBoardDateUtils.getCurrentDate().getTime();
    }

    private void setAlarm(ActivityReminder activityReminder) {
        try {
            long notificationReminderTime = RemoteConfig.newInstance(this.context).getNotificationReminderTime();
            AlarmManager alarmManager = (AlarmManager) this.context.getSystemService("alarm");
            Intent intent = new Intent(this.context, (Class<?>) RemindersAlarmReceiver.class);
            intent.setAction(RemindersAlarmReceiver.TAG);
            intent.putExtra("reminder", activityReminder.getAsJson());
            AlarmManagerCompat.setExact(alarmManager, 0, (activityReminder.getFullStartDate().getTime() - notificationReminderTime) + (System.currentTimeMillis() - OnBoardDateUtils.getCurrentDate().getTime()), PendingIntent.getBroadcast(this.context, activityReminder.getId(), intent, 201326592));
        } catch (SecurityException e) {
            this.appMetricsHelper.recordHandledException(e);
        }
    }

    private void cancelAlarm(ActivityReminder activityReminder) {
        AlarmManager alarmManager = (AlarmManager) this.context.getSystemService("alarm");
        Intent intent = new Intent(this.context, (Class<?>) RemindersAlarmReceiver.class);
        intent.setAction(RemindersAlarmReceiver.TAG);
        alarmManager.cancel(PendingIntent.getBroadcast(this.context, activityReminder.getId(), intent, 201326592));
    }

    public void cancelAllAlarms() {
        AlarmManager alarmManager = (AlarmManager) this.context.getSystemService("alarm");
        List<ActivityReminder> upcomingReminders = this.remindersLocalData.getUpcomingReminders();
        this.storedReminders = upcomingReminders;
        for (ActivityReminder activityReminder : upcomingReminders) {
            if (activityReminder != null && activityReminder.getPlan() != null) {
                Intent intent = new Intent(this.context, (Class<?>) RemindersAlarmReceiver.class);
                intent.setAction(RemindersAlarmReceiver.TAG);
                alarmManager.cancel(PendingIntent.getBroadcast(this.context, activityReminder.getId(), intent, 201326592));
            }
        }
    }

    public void deleteLocalReminders() {
        this.remindersLocalData.deleteLocalReminders();
    }

    public void markTriggeredReminder(ActivityReminder activityReminder) {
        this.triggeredReminders.add(activityReminder);
    }
}
