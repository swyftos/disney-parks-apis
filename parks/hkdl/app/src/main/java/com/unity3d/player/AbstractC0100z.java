package com.unity3d.player;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: renamed from: com.unity3d.player.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
abstract class AbstractC0100z {
    protected static boolean a = false;

    protected static void Log(int i, String str) {
        if (a) {
            return;
        }
        if (i == 6) {
            LogInstrumentation.e("Unity", str);
        }
        if (i == 5) {
            LogInstrumentation.w("Unity", str);
        }
    }
}
