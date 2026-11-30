package com.unity3d.player;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: renamed from: com.unity3d.player.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
abstract class AbstractC1564z {
    protected static boolean a = false;

    protected static void Log(int i, String str) {
        if (a) {
            return;
        }
        if (i == 6) {
            LogInstrumentation.e(CoreConstants.Wrapper.Name.UNITY, str);
        }
        if (i == 5) {
            LogInstrumentation.w(CoreConstants.Wrapper.Name.UNITY, str);
        }
        if (i == 4) {
            LogInstrumentation.i(CoreConstants.Wrapper.Name.UNITY, str);
        }
        if (i == 3) {
            LogInstrumentation.d(CoreConstants.Wrapper.Name.UNITY, str);
        }
    }
}
