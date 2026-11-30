package com.go.disney.disneycruise.chat.utils;

import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ChatConnectionStatus {
    private static final String DEBUG_TAG = "smack-" + ChatConnectionStatus.class.getSimpleName();
    private final AtomicBoolean appInForeground = new AtomicBoolean(false);
    private AtomicInteger status = new AtomicInteger();

    @Inject
    public ChatConnectionStatus() {
    }

    public Integer getConnectionStatus() {
        return Integer.valueOf(this.status.intValue());
    }

    public void setConnectionStatus(Integer value) {
        this.status.set(value.intValue());
        LogInstrumentation.d(DEBUG_TAG, "chat connection status: " + getNameForValue(value));
    }

    public void setAppInForeground(boolean foreground) {
        this.appInForeground.set(foreground);
        LogInstrumentation.d(DEBUG_TAG, "app in foreground: " + foreground);
    }

    public boolean isAppInForeground() {
        return this.appInForeground.get();
    }

    public String getNameForValue(Integer value) {
        int iIntValue = value.intValue();
        if (iIntValue == 0) {
            return "CONNECTED";
        }
        if (iIntValue == 1) {
            return "AUTHENTICATED";
        }
        if (iIntValue == 2) {
            return "NOT_CONNECTED";
        }
        if (iIntValue == 4) {
            return "IN_PROGRESS";
        }
        return MMEConstants.ERROR;
    }
}
