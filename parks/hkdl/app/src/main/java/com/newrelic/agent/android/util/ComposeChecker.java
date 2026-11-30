package com.newrelic.agent.android.util;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class ComposeChecker {
    public static boolean isComposeUsed(Context context) {
        try {
            int i = ComposeView.c;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
