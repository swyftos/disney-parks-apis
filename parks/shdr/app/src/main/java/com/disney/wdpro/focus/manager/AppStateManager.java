package com.disney.wdpro.focus.manager;

import android.app.Activity;
import com.sensorsdata.sf.core.SFContextManger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AppStateManager {
    public static final AppStateManager INSTANCE = new AppStateManager();

    private AppStateManager() {
    }

    public Activity getTopActivity() {
        WeakReference<Activity> weakCurrentActivity;
        com.sensorsdata.sf.core.AppStateManager appStateManager = SFContextManger.getInstance().getAppStateManager();
        if (appStateManager == null || (weakCurrentActivity = appStateManager.getWeakCurrentActivity()) == null) {
            return null;
        }
        return weakCurrentActivity.get();
    }

    public boolean isAppInForeground() {
        com.sensorsdata.sf.core.AppStateManager appStateManager = SFContextManger.getInstance().getAppStateManager();
        return appStateManager != null && appStateManager.isAppInForeground();
    }
}
