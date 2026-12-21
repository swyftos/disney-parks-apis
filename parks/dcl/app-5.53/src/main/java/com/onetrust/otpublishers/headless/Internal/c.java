package com.onetrust.otpublishers.headless.Internal;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final /* synthetic */ class c {
    public static String a(SharedPreferences sharedPreferences, String str, String str2, SharedPreferences sharedPreferences2) {
        Intrinsics.checkNotNull(sharedPreferences);
        String string = sharedPreferences.getString(str, str2);
        Intrinsics.checkNotNull(sharedPreferences2);
        return string;
    }
}
