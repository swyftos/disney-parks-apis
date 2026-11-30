package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class C0156f {
    public static void a(StringBuilder sb, String str, Context context, int i, SharedPreferences sharedPreferences) {
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(sb.append(str).toString(), i);
        sharedPreferences.edit();
        sharedPreferences2.edit();
    }
}
