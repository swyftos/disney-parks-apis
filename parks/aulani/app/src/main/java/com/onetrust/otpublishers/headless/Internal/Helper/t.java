package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class t {
    public static SharedPreferences a(StringBuilder sb, String str, Context context, int i) {
        return context.getSharedPreferences(sb.append(str).toString(), i);
    }
}
