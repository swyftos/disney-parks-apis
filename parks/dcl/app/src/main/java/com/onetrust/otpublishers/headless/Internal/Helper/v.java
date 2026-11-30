package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;

/* JADX INFO: loaded from: classes6.dex */
public class v {
    public boolean a(Context context, OTUXParams oTUXParams) {
        boolean z;
        if (oTUXParams.getUxParam() != null) {
            com.onetrust.otpublishers.headless.Internal.b.a(context, oTUXParams.getUxParam());
            z = true;
        } else {
            z = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            com.onetrust.otpublishers.headless.Internal.b.c(context, oTUXParams.getOTSDKTheme());
        }
        return z;
    }
}
