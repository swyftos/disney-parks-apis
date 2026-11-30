package com.onetrust.otpublishers.headless.UI.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b {
    public static final boolean a(@NotNull com.onetrust.otpublishers.headless.UI.UIProperty.i iVar) {
        String strE;
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return (!Boolean.parseBoolean(iVar.c) || (strE = iVar.i.e()) == null || strE.length() == 0) ? false : true;
    }
}
