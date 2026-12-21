package com.unity3d.player;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: renamed from: com.unity3d.player.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
abstract class AbstractC0270z {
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
        if (i == 4) {
            LogInstrumentation.i("Unity", str);
        }
        if (i == 3) {
            LogInstrumentation.d("Unity", str);
        }
    }
}
