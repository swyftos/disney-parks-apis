package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final /* synthetic */ class C0180h {
    public static Object a(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, str);
        Object systemService = context.getSystemService(str2);
        Intrinsics.checkNotNull(systemService, str3);
        return systemService;
    }
}
