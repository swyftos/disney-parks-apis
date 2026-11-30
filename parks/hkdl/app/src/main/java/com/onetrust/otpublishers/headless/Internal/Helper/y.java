package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class y {
    public static void a(StringBuilder sb, String str, Context context, int i, SharedPreferences sharedPreferences) {
        sb.append(str);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(sb.toString(), i);
        sharedPreferences.edit();
        sharedPreferences2.edit();
    }
}
