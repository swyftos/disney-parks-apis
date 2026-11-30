package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final /* synthetic */ class h0 {
    public static void a(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str, str2).apply();
    }
}
