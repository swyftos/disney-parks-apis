package com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface TimeoutType {
    public static final int PAGE_READY_TIMED_OUT = 5001;
    public static final int WEBVIEW_FINISH_TIMEOUT = 2002;
}
