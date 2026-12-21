package com.onetrust.otpublishers.headless.cmp.ui.tv.datautils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public static a b;
    public int a;

    public static synchronized a a() {
        try {
            if (b == null) {
                b = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
