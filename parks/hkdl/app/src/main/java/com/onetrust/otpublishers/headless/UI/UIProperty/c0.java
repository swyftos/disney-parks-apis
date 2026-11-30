package com.onetrust.otpublishers.headless.UI.UIProperty;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c0 {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public c e = new c();
    public c f = new c();
    public h g = new h();
    public ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> h = new ArrayList<>();

    public final c a() {
        return this.f;
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void c(ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList) {
        this.h = arrayList;
    }

    public final c d() {
        return this.e;
    }

    public final void e(String str) {
        this.c = str;
    }

    public final void f() {
        this.a = "true";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTConsentPreferencesUIProperty{show='");
        sb.append(this.a);
        sb.append("', backgroundColor='null', titleTextProperty=");
        StringBuilder sbA = p.a(this.f, p.a(this.e, sb, ", descriptionTextProperty="), ", showOTLogo=");
        sbA.append(this.d);
        sbA.append(", saveChoicesButtonProperty=");
        sbA.append(this.g.toString());
        sbA.append(", otConsentPreferencesPurposeModelHashSet=");
        sbA.append(this.h);
        sbA.append('}');
        return sbA.toString();
    }
}
