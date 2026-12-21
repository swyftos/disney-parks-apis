package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class m {
    public String a;
    public String b;
    public String c;
    public int d;

    public final String a() {
        String str = this.c;
        return str != null ? str : "";
    }

    public final String b() {
        String str = this.b;
        if (str == null) {
            return str;
        }
        if ("".equalsIgnoreCase(str.trim())) {
            return null;
        }
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        return !com.onetrust.otpublishers.headless.Internal.d.a(this.a) && Boolean.parseBoolean(this.a);
    }

    public final String toString() {
        return "LogoProperty{show='" + this.a + "', url='" + this.b + "', height='null', width='null', visibility='" + this.d + "', contentDescription='" + this.c + "'}";
    }
}
