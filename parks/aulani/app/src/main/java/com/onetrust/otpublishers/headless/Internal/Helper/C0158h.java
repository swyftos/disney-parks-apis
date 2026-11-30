package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class C0158h {
    public static boolean a(Boolean bool, SharedPreferences sharedPreferences, String str) {
        return com.onetrust.otpublishers.headless.Internal.b.b(sharedPreferences.getString(str, bool.toString()));
    }
}
