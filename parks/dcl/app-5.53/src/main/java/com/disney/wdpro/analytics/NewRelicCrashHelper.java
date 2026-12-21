package com.disney.wdpro.analytics;

import android.content.Context;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.newrelic.agent.android.NewRelic;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NewRelicCrashHelper implements CrashHelper {
    private final Context appContext;
    private final String appVersion;
    private final String buildInfo;
    private final String newRelicToken;
    private Table<String, String, Object> timedEventData = HashBasedTable.create();
    private List<String> visitedScreens = new ArrayList();

    public NewRelicCrashHelper(Context context, String str, String str2, String str3) {
        this.newRelicToken = (String) Preconditions.checkNotNull(str);
        this.appVersion = (String) Preconditions.checkNotNull(str2);
        this.appContext = (Context) Preconditions.checkNotNull(context);
        this.buildInfo = (String) Preconditions.checkNotNull(str3);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidCrashHelper
    public void recordHandledException(Exception exc) {
        if (!NewRelic.isStarted() || exc == null) {
            return;
        }
        NewRelic.recordHandledException(exc);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void logHandledException(Throwable th) {
        if (th instanceof Exception) {
            recordHandledException((Exception) th);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String str) {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(str), "crumb parameter cannot be null or empty.");
        if (NewRelic.isStarted()) {
            NewRelic.startInteraction(str);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String str, boolean z) {
        if (z) {
            this.visitedScreens.add(str);
        }
        sendBreadcrumb(str);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidRecordEventHelper
    public boolean recordCustomEvent(String str, String str2, Map<String, Object> map) {
        Preconditions.checkNotNull(str);
        addVisitedScreensAttribute(str, str2, map);
        return NewRelic.isStarted() && NewRelic.recordCustomEvent(str, str2, map);
    }

    private void addVisitedScreensAttribute(String str, String str2, Map<String, Object> map) {
        if ("MobilePerformance".equals(str) && "EnergyState".equals(str2)) {
            if (map.containsKey("visitedScreens")) {
                map.remove("visitedScreens");
                this.visitedScreens.clear();
            } else {
                if (this.visitedScreens.isEmpty()) {
                    return;
                }
                map.put("visitedScreens", Joiner.on(",").join(this.visitedScreens));
                this.visitedScreens.clear();
            }
        }
    }
}
