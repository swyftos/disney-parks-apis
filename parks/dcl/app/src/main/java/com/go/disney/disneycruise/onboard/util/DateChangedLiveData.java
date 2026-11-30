package com.go.disney.disneycruise.onboard.util;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DateChangedLiveData extends LiveData<Boolean> {
    private final Application application;
    private final BroadcastReceiver timeTickReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.onboard.util.DateChangedLiveData.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.TIME_TICK".equals(intent.getAction())) {
                DateChangedLiveData.this.notifyIfDateChanged(true);
            }
        }
    };
    private Date currentDate = OnBoardDateUtils.getCurrentDate();

    @Inject
    public DateChangedLiveData(Application application) {
        this.application = application;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyIfDateChanged(boolean fromClockTick) {
        Date currentDate = OnBoardDateUtils.getCurrentDate();
        if (DateUtils.isSameDay(this.currentDate, currentDate)) {
            return;
        }
        this.currentDate = currentDate;
        setValue(Boolean.valueOf(fromClockTick));
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        notifyIfDateChanged(false);
        if (Build.VERSION.SDK_INT >= 33) {
            this.application.registerReceiver(this.timeTickReceiver, new IntentFilter("android.intent.action.TIME_TICK"), 4);
        } else {
            this.application.registerReceiver(this.timeTickReceiver, new IntentFilter("android.intent.action.TIME_TICK"));
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        this.application.unregisterReceiver(this.timeTickReceiver);
    }
}
