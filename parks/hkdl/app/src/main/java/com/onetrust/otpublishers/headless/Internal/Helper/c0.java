package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class c0 {
    public static void a(Exception exc, StringBuilder sb, int i, String str) {
        sb.append(exc.getMessage());
        OTLogger.a(str, i, sb.toString());
    }
}
