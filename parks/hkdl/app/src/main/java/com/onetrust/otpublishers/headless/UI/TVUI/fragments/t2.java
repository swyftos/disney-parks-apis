package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class t2 {
    public static Object a(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, str);
        Object systemService = context.getSystemService(str2);
        Intrinsics.checkNotNull(systemService, str3);
        return systemService;
    }
}
