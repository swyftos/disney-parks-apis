package com.wdpr.ee.ra.rahybrid;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import com.newrelic.agent.android.tracing.ActivityTrace;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
@SuppressLint({"SwitchIntDef"})
public final class WebViewLifecycleInfoProvider {
    private final int cancelType;
    private final String description;
    private final int errorCode;
    private final int errorType;
    private final int lifeCycleState;
    private final int progressValue;
    private final String readyJSONResponse;
    private final int timeoutType;
    private final String url;
    private final WebView webView;

    private boolean transitionedFromCancelled(int i) {
        return i == 2001;
    }

    private boolean transitionedFromError(int i) {
        return i == 2001 || i == 2007;
    }

    private boolean transitionedFromFinish(int i) {
        return i == 2001 || i == 2004 || i == 2006 || i == 2007;
    }

    private boolean transitionedFromLoading(int i) {
        switch (i) {
            case 2002:
            case 2003:
            case 2004:
            case 2005:
            case 2006:
            case 2007:
                return true;
            default:
                return false;
        }
    }

    private boolean transitionedFromReady(int i) {
        return i == 2001 || i == 2003 || i == 2006;
    }

    private boolean transitionedFromStart(int i) {
        if (i == 2002) {
            return true;
        }
        switch (i) {
            case 2005:
            case 2006:
            case 2007:
                return true;
            default:
                return false;
        }
    }

    private boolean transitionedFromTimeout(int i) {
        switch (i) {
            case 2001:
            case 2002:
            case 2003:
            case 2004:
            case 2006:
            case 2007:
                return true;
            case 2005:
            default:
                return false;
        }
    }

    private boolean transitionedFromUninitalized(int i) {
        return i == 2001 || i == 2006;
    }

    private WebViewLifecycleInfoProvider(Builder builder) {
        this.webView = builder.webView;
        this.url = builder.url;
        this.lifeCycleState = builder.lifeCycleState;
        this.description = builder.description;
        this.progressValue = builder.progressValue;
        this.readyJSONResponse = builder.readyJSONResponse;
        this.errorCode = builder.errorCode;
        this.cancelType = builder.cancelType;
        this.errorType = builder.errorType;
        this.timeoutType = builder.timeoutType;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public String getUrl() {
        return this.url;
    }

    public int getLifeCycleState() {
        return this.lifeCycleState;
    }

    public String getDescription() {
        return this.description;
    }

    public int getProgressValue() {
        return this.progressValue;
    }

    public String getReadyJSONResponse() {
        return this.readyJSONResponse;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getCancelType() {
        return this.cancelType;
    }

    public int getErrorType() {
        return this.errorType;
    }

    public int getTimeoutType() {
        return this.timeoutType;
    }

    public boolean shouldTransitionedAllow(int i, int i2) {
        switch (i) {
            case ActivityTrace.MAX_TRACES /* 2000 */:
                return transitionedFromUninitalized(i2);
            case 2001:
                return transitionedFromStart(i2);
            case 2002:
                return transitionedFromLoading(i2);
            case 2003:
                return transitionedFromFinish(i2);
            case 2004:
                return transitionedFromReady(i2);
            case 2005:
                return transitionedFromCancelled(i2);
            case 2006:
                return transitionedFromError(i2);
            case 2007:
                return transitionedFromTimeout(i2);
            default:
                return false;
        }
    }

    public static class Builder {
        private int cancelType;
        private String description;
        private int errorCode;
        private int errorType;
        private int lifeCycleState;
        private int progressValue;
        private String readyJSONResponse;
        private int timeoutType;
        private final String url;
        private final WebView webView;

        public Builder(WebView webView, String str) {
            this.webView = webView;
            this.url = str;
        }

        public Builder setLifeCycleState(int i) {
            this.lifeCycleState = i;
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setProgressValue(int i) {
            this.progressValue = i;
            return this;
        }

        public Builder setReadyJSONResponse(String str) {
            this.readyJSONResponse = str;
            return this;
        }

        public Builder setErrorCode(int i) {
            this.errorCode = i;
            return this;
        }

        public Builder setErrorType(int i) {
            this.errorType = i;
            return this;
        }

        public Builder setTimeoutType(int i) {
            this.timeoutType = i;
            return this;
        }

        public WebViewLifecycleInfoProvider build() {
            return new WebViewLifecycleInfoProvider(this);
        }
    }
}
