package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class C0165o {
    public static void a(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str, str2).apply();
    }
}
