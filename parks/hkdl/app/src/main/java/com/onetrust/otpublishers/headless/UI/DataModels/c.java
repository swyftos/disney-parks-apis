package com.onetrust.otpublishers.headless.UI.DataModels;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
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

    public final void b(String str) {
        this.c = str;
    }

    public final void c(ArrayList<b> arrayList) {
        this.j = arrayList;
    }

    public final String d() {
        return this.a;
    }

    public final void e(String str) {
        this.a = str;
    }

    public final String f() {
        return this.b;
    }

    public final void g(String str) {
        this.b = str;
    }

    public final ArrayList<b> h() {
        return this.j;
    }

    public final void i(String str) {
        this.g = str;
    }

    public final ArrayList<e> j() {
        return this.i;
    }

    public final void k(String str) {
        this.e = str;
    }

    public final void l(String str) {
        this.d = str;
    }

    public final void m(String str) {
        this.k = str;
    }

    public final String toString() {
        return "OTUCPurposesModel{Id='" + this.a + "', Label='" + this.b + "', Description='" + this.c + "', Status='" + this.d + "', NewVersionAvailable='" + this.e + "', Type='" + this.f + "', LifeSpan='" + this.g + "', Version='" + this.h + "', otUcPurposesTopicsModels=" + this.i + ", otUcPurposesCustomPreferencesModels=" + this.j + ", DefaultConsentStatus='null', UserConsentStatus='" + this.k + "'}";
    }
}
