package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class a0 {
    public static boolean a(Boolean bool, SharedPreferences sharedPreferences, String str) {
        return com.onetrust.otpublishers.headless.Internal.b.b(sharedPreferences.getString(str, bool.toString()));
    }
}
