package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final /* synthetic */ class d0 {
    public static void a(JSONException jSONException, StringBuilder sb, int i, String str) {
        sb.append(jSONException.toString());
        OTLogger.a(str, i, sb.toString());
    }
}
