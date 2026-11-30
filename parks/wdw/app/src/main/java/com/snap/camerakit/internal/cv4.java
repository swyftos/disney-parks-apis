package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes31.dex */
@Instrumented
public abstract /* synthetic */ class cv4 {
    public static void a(String str, String str2, String str3) {
        LogInstrumentation.w(str3, str + str2);
    }
}
