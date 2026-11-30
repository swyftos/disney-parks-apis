package com.onetrust.otpublishers.headless.UI.DataModels;

import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public ArrayList<e> i = new ArrayList<>();
    public ArrayList<b> j = new ArrayList<>();
    public String k;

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
        this.g = str;
    }

    public final void e(String str) {
        this.e = str;
    }

    public final void f(String str) {
        this.d = str;
    }

    public final void g(String str) {
        this.k = str;
    }

    public final String toString() {
        return "OTUCPurposesModel{Id='" + this.a + "', Label='" + this.b + "', Description='" + this.c + "', Status='" + this.d + "', NewVersionAvailable='" + this.e + "', Type='" + this.f + "', LifeSpan='" + this.g + "', Version='" + this.h + "', otUcPurposesTopicsModels=" + this.i + ", otUcPurposesCustomPreferencesModels=" + this.j + ", DefaultConsentStatus='null', UserConsentStatus='" + this.k + "'}";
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
        return this.j;
    }

    public final ArrayList<e> e() {
        return this.i;
    }

    public final void a(ArrayList<b> arrayList) {
        this.j = arrayList;
    }
}
