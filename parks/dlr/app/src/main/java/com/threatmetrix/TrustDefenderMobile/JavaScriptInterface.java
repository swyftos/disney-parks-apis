package com.threatmetrix.TrustDefenderMobile;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class JavaScriptInterface implements ValueCallback<String> {
    public String returnedValue;
    CountDownLatch latch = null;
    public final ArrayList<String> returnedValues = new ArrayList<>();
    private final String TAG = JavaScriptInterface.class.getName();

    JavaScriptInterface(CountDownLatch countDownLatch) {
        setLatch(countDownLatch);
    }

    private void callback(String str, String str2) {
        try {
            CountDownLatch countDownLatch = this.latch;
            if (countDownLatch != null) {
                countDownLatch.getCount();
            }
            this.returnedValue = str;
            if (str == null) {
                this.returnedValues.add(Utils.Str.EMPTY_STRING);
            } else {
                this.returnedValues.add(str);
            }
            if (countDownLatch != null) {
                countDownLatch.hashCode();
                countDownLatch.getCount();
                countDownLatch.countDown();
                countDownLatch.getCount();
                return;
            }
            LogInstrumentation.e(this.TAG, "in " + str2 + "() latch == null");
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public final void getString(String str) {
        callback(str, "getString");
    }

    @Override // android.webkit.ValueCallback
    public /* bridge */ /* synthetic */ void onReceiveValue(String str) {
        String strSubstring = str;
        if (strSubstring != null) {
            if (strSubstring.length() == 2 && strSubstring.equals("\"\"")) {
                strSubstring = Utils.Str.EMPTY_STRING;
            } else if (strSubstring.length() > 1) {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
            }
        }
        callback(strSubstring, "onReceiveValue");
    }

    public final void setLatch(CountDownLatch countDownLatch) {
        if (this.latch != null) {
            this.latch.hashCode();
            this.latch.getCount();
        }
        this.latch = countDownLatch;
        if (countDownLatch != null) {
            countDownLatch.hashCode();
            countDownLatch.getCount();
        }
    }

    /* JADX INFO: renamed from: onReceiveValue, reason: avoid collision after fix types in other method */
    private void onReceiveValue2(String str) {
        if (str != null) {
            if (str.length() == 2 && str.equals("\"\"")) {
                str = Utils.Str.EMPTY_STRING;
            } else if (str.length() > 1) {
                str = str.substring(1, str.length() - 1);
            }
        }
        callback(str, "onReceiveValue");
    }
}
