package com.onetrust.otpublishers.headless.UI.extensions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b {
    public static final boolean a(com.onetrust.otpublishers.headless.UI.UIProperty.i iVar) {
        String strE;
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return (!Boolean.parseBoolean(iVar.c) || (strE = iVar.i.e()) == null || strE.length() == 0) ? false : true;
    }
}
