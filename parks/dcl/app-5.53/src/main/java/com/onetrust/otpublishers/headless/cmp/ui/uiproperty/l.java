package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class l {
    public C a = new C();
    public String b;
    public String c;
    public String d;

    public final String a() {
        String str = this.d;
        return str != null ? str : "activate";
    }

    public final C b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbA = k.a(this.a, new StringBuilder("LinkProperty{linkTextProperty="), "url=");
        sbA.append(this.b);
        sbA.append("actionDescription=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
