package com.disney.cruise.disneycruise.notifications;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.cruise.disneycruise.model.ActivityReminder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class RemindersLocalData {
    private final Context context;

    public RemindersLocalData(Context context) {
        this.context = context;
    }

    public List<ActivityReminder> getUpcomingReminders() {
        List<ActivityReminder> list = (List) GsonInstrumentation.fromJson(new Gson(), PreferenceManager.getDefaultSharedPreferences(this.context).getString("upcomingReminders", ""), new TypeToken<List<ActivityReminder>>() { // from class: com.disney.cruise.disneycruise.notifications.RemindersLocalData.1
        }.getType());
        return list != null ? list : new ArrayList();
    }

    @SuppressLint({"ApplySharedPref"})
    public void storeUpcomingReminders(String upcomingRemindersAsJson) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.context).edit();
        editorEdit.putString("upcomingReminders", upcomingRemindersAsJson);
        editorEdit.commit();
    }

    @SuppressLint({"ApplySharedPref"})
    public void deleteLocalReminders() {
        PreferenceManager.getDefaultSharedPreferences(this.context).edit().clear().commit();
    }
}
