package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class x {
    public String a;
    public String b;
    public String c;
    public final C d = new C();
    public final C e = new C();
    public final C0150c f = new C0150c();
    public ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> g = new ArrayList<>();

    public final C a() {
        return this.e;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c() {
        this.a = "true";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTConsentPreferencesUIProperty{show='");
        sb.append(this.a);
        sb.append("', backgroundColor='null', titleTextProperty=");
        StringBuilder sbA = k.a(this.e, k.a(this.d, sb, ", descriptionTextProperty="), ", showOTLogo=false, saveChoicesButtonProperty=");
        sbA.append(this.f.toString());
        sbA.append(", otConsentPreferencesPurposeModelHashSet=");
        sbA.append(this.g);
        sbA.append('}');
        return sbA.toString();
    }

    public final void a(ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList) {
        this.g = arrayList;
    }

    public final C b() {
        return this.d;
    }

    public final void a(String str) {
        this.b = str;
    }
}
