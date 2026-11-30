package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class n0 {
    public static SharedPreferences a(StringBuilder sb, String str, Context context, int i) {
        sb.append(str);
        return context.getSharedPreferences(sb.toString(), i);
    }
}
