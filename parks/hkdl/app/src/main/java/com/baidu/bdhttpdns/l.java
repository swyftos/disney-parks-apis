package com.baidu.bdhttpdns;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class l {
    private static boolean a = false;

    static void a(String str, Object... objArr) {
        if (a) {
            LogInstrumentation.v("BDHttpDns", String.format(str, objArr));
        }
    }

    static void a(boolean z) {
        a = z;
    }
}
