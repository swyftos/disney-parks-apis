package com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public final int a;

    public a(int i) {
        this.a = i;
    }

    public final String a(String str, String str2, String str3, String str4) {
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            return this.a == 11 ? str4 : str3;
        }
        return str2;
    }
}
