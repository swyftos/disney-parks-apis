package com.onetrust.otpublishers.headless.cmp.ui.datamodels;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class c {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public final ArrayList<e> g = new ArrayList<>();
    public ArrayList<b> h = new ArrayList<>();
    public String i;

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final void d(String str) {
        this.f = str;
    }

    public final void e(String str) {
        this.e = str;
    }

    public final void f(String str) {
        this.d = str;
    }

    public final void g(String str) {
        this.i = str;
    }

    public final String toString() {
        return "OTUCPurposesModel{Id='" + this.a + "', Label='" + this.b + "', Description='" + this.c + "', Status='" + this.d + "', NewVersionAvailable='" + this.e + "', Type='null', LifeSpan='" + this.f + "', Version='null', otUcPurposesTopicsModels=" + this.g + ", otUcPurposesCustomPreferencesModels=" + this.h + ", DefaultConsentStatus='null', UserConsentStatus='" + this.i + "'}";
    }

    public final void a(String str) {
        this.c = str;
    }

    public final void b(String str) {
        this.a = str;
    }

    public final void c(String str) {
        this.b = str;
    }

    public final ArrayList<b> d() {
        return this.h;
    }

    public final ArrayList<e> e() {
        return this.g;
    }

    public final void a(ArrayList<b> arrayList) {
        this.h = arrayList;
    }
}
