package com.braintreepayments.browserswitch;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
class BrowserSwitchPersistentStore {
    private static final BrowserSwitchPersistentStore INSTANCE = new BrowserSwitchPersistentStore();
    static final String REQUEST_KEY = "browserSwitch.request";
    private static final String TAG = "BrowserSwitch";

    private BrowserSwitchPersistentStore() {
    }

    static BrowserSwitchPersistentStore getInstance() {
        return INSTANCE;
    }

    void clearActiveRequest(Context context) {
        PersistentStore.remove(REQUEST_KEY, context);
    }

    BrowserSwitchRequest getActiveRequest(Context context) {
        String str = PersistentStore.get(REQUEST_KEY, context);
        if (str == null) {
            return null;
        }
        try {
            return BrowserSwitchRequest.fromJson(str);
        } catch (JSONException e) {
            LogInstrumentation.d(TAG, e.getMessage());
            LogInstrumentation.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    void putActiveRequest(BrowserSwitchRequest browserSwitchRequest, Context context) {
        try {
            PersistentStore.put(REQUEST_KEY, browserSwitchRequest.toJson(), context);
        } catch (JSONException e) {
            LogInstrumentation.d(TAG, e.getMessage());
            LogInstrumentation.d(TAG, Arrays.toString(e.getStackTrace()));
        }
    }
}
