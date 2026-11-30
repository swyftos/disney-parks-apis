package com.onetrust.otpublishers.headless.UI.extensions;

import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static final boolean a(C0203d c0203d) {
        String strD;
        Intrinsics.checkNotNullParameter(c0203d, "<this>");
        return (!Boolean.parseBoolean(c0203d.c) || (strD = c0203d.i.d()) == null || strD.length() == 0) ? false : true;
    }
}
