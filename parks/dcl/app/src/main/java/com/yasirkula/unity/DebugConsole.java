package com.yasirkula.unity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;

/* JADX INFO: loaded from: classes6.dex */
public class DebugConsole {
    public static void CopyText(Context context, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AssuranceConstants.AssuranceEventType.LOG, str));
    }
}
