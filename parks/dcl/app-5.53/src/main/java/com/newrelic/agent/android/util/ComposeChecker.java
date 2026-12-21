package com.newrelic.agent.android.util;

import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ComposeChecker {
    public static boolean isComposeUsed(Context context) {
        try {
            Iterator it = Arrays.asList("androidx.compose.ui.platform.ComposeView", "androidx.compose.runtime.Composable").iterator();
            while (it.hasNext()) {
                context.getClassLoader().loadClass((String) it.next());
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
