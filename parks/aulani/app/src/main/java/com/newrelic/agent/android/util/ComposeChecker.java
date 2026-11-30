package com.newrelic.agent.android.util;

import android.content.Context;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ComposeChecker {
    public static boolean isComposeUsed(Context context) {
        try {
            Class.forName("androidx.compose.ui.platform.ComposeView");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
