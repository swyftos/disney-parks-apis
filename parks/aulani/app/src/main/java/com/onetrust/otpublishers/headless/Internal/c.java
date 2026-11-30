package com.onetrust.otpublishers.headless.Internal;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class c {
    public static String a(SharedPreferences sharedPreferences, String str, String str2, SharedPreferences sharedPreferences2) {
        Intrinsics.checkNotNull(sharedPreferences);
        String string = sharedPreferences.getString(str, str2);
        Intrinsics.checkNotNull(sharedPreferences2);
        return string;
    }
}
