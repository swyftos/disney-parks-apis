package com.onetrust.otpublishers.headless.UI.UIProperty;

import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class x {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public C e = new C();
    public C f = new C();
    public C0202c g = new C0202c();
    public ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> h = new ArrayList<>();

    public final C a() {
        return this.f;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c() {
        this.a = "true";
    }

    public final String toString() {
        return k.a(this.f, k.a(this.e, new StringBuilder("OTConsentPreferencesUIProperty{show='").append(this.a).append("', backgroundColor='null', titleTextProperty="), ", descriptionTextProperty="), ", showOTLogo=").append(this.d).append(", saveChoicesButtonProperty=").append(this.g.toString()).append(", otConsentPreferencesPurposeModelHashSet=").append(this.h).append('}').toString();
    }

    public final void a(ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList) {
        this.h = arrayList;
    }

    public final C b() {
        return this.e;
    }

    public final void a(String str) {
        this.b = str;
    }
}
