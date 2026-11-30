package com.wdpr.ee.ra.rahybrid;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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

        public WebViewLifecycleInfoProvider build() {
            return new WebViewLifecycleInfoProvider(this);
        }

        public Builder setCancelType(int i) {
            this.cancelType = i;
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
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

        public Builder setLifeCycleState(int i) {
            this.lifeCycleState = i;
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

        public Builder setTimeoutType(int i) {
            this.timeoutType = i;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LifecycleState {
        public static final int CANCEL = 2005;
        public static final int ERROR = 2006;
        public static final int FINISH = 2003;
        public static final int LOADING = 2002;
        public static final int READY = 2004;
        public static final int START = 2001;
        public static final int TIMEOUT = 2007;
        public static final int UNINITIALIZED = 2000;
    }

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
            case LifecycleState.FINISH /* 2003 */:
            case LifecycleState.READY /* 2004 */:
            case LifecycleState.CANCEL /* 2005 */:
            case LifecycleState.ERROR /* 2006 */:
            case LifecycleState.TIMEOUT /* 2007 */:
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
            case LifecycleState.CANCEL /* 2005 */:
            case LifecycleState.ERROR /* 2006 */:
            case LifecycleState.TIMEOUT /* 2007 */:
                return true;
            default:
                return false;
        }
    }

    private boolean transitionedFromTimeout(int i) {
        switch (i) {
            case LifecycleState.START /* 2001 */:
            case 2002:
            case LifecycleState.FINISH /* 2003 */:
            case LifecycleState.READY /* 2004 */:
            case LifecycleState.ERROR /* 2006 */:
            case LifecycleState.TIMEOUT /* 2007 */:
                return true;
            case LifecycleState.CANCEL /* 2005 */:
            default:
                return false;
        }
    }

    private boolean transitionedFromUninitalized(int i) {
        return i == 2001 || i == 2006;
    }

    public int getCancelType() {
        return this.cancelType;
    }

    public String getDescription() {
        return this.description;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getErrorType() {
        return this.errorType;
    }

    public int getLifeCycleState() {
        return this.lifeCycleState;
    }

    public int getProgressValue() {
        return this.progressValue;
    }

    public String getReadyJSONResponse() {
        return this.readyJSONResponse;
    }

    public int getTimeoutType() {
        return this.timeoutType;
    }

    public String getUrl() {
        return this.url;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public boolean shouldTransitionedAllow(int i, int i2) {
        switch (i) {
            case LifecycleState.UNINITIALIZED /* 2000 */:
                return transitionedFromUninitalized(i2);
            case LifecycleState.START /* 2001 */:
                return transitionedFromStart(i2);
            case 2002:
                return transitionedFromLoading(i2);
            case LifecycleState.FINISH /* 2003 */:
                return transitionedFromFinish(i2);
            case LifecycleState.READY /* 2004 */:
                return transitionedFromReady(i2);
            case LifecycleState.CANCEL /* 2005 */:
                return transitionedFromCancelled(i2);
            case LifecycleState.ERROR /* 2006 */:
                return transitionedFromError(i2);
            case LifecycleState.TIMEOUT /* 2007 */:
                return transitionedFromTimeout(i2);
            default:
                return false;
        }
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
}
