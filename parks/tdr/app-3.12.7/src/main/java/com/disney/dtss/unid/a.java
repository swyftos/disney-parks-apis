package com.disney.dtss.unid;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: compiled from: DeviceDetails.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25626a = Build.VERSION.RELEASE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25627b = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25628c = Build.VERSION.CODENAME;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25629d = Build.BOOTLOADER;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25630e = Build.DISPLAY;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25631f = Build.HARDWARE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25632g = Build.HOST;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25633h = Build.ID;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25634i = Build.MANUFACTURER;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f25635j = Build.MODEL;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f25636k = Build.PRODUCT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25637l;

    @SuppressLint({"HardwareIds"})
    a() {
    }

    public String a() {
        return this.f25629d;
    }

    public String b() {
        return this.f25630e;
    }

    public String c() {
        return this.f25631f;
    }

    public String d() {
        return this.f25632g;
    }

    public String e() {
        return this.f25633h;
    }

    public boolean equals(Object obj) {
        boolean zEqualsIgnoreCase;
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        String str = this.f25637l;
        if (str != null) {
            zEqualsIgnoreCase = str.equalsIgnoreCase(aVar.f25637l);
        } else {
            zEqualsIgnoreCase = aVar.f25637l == null;
        }
        return this.f25626a.equalsIgnoreCase(aVar.f25626a) && this.f25627b == aVar.f25627b && this.f25628c.equalsIgnoreCase(aVar.f25628c) && this.f25629d.equalsIgnoreCase(aVar.f25629d) && this.f25630e.equalsIgnoreCase(aVar.f25630e) && this.f25632g.equalsIgnoreCase(aVar.f25632g) && this.f25633h.equalsIgnoreCase(aVar.f25633h) && this.f25634i.equalsIgnoreCase(aVar.f25634i) && this.f25635j.equalsIgnoreCase(aVar.f25635j) && this.f25636k.equalsIgnoreCase(aVar.f25636k) && zEqualsIgnoreCase;
    }

    public String f() {
        return this.f25634i;
    }

    public String g() {
        return this.f25636k;
    }

    public int h() {
        return this.f25627b;
    }

    public int hashCode() {
        String str = this.f25626a;
        int iHashCode = (str == null ? 0 : str.hashCode()) + this.f25627b;
        String str2 = this.f25628c;
        int iHashCode2 = iHashCode + (str2 == null ? 0 : str2.hashCode());
        String str3 = this.f25629d;
        int iHashCode3 = iHashCode2 + (str3 == null ? 0 : str3.hashCode());
        String str4 = this.f25630e;
        int iHashCode4 = iHashCode3 + (str4 == null ? 0 : str4.hashCode());
        String str5 = this.f25632g;
        int iHashCode5 = iHashCode4 + (str5 == null ? 0 : str5.hashCode());
        String str6 = this.f25633h;
        int iHashCode6 = iHashCode5 + (str6 == null ? 0 : str6.hashCode());
        String str7 = this.f25634i;
        int iHashCode7 = iHashCode6 + (str7 == null ? 0 : str7.hashCode());
        String str8 = this.f25635j;
        int iHashCode8 = iHashCode7 + (str8 == null ? 0 : str8.hashCode());
        String str9 = this.f25636k;
        int iHashCode9 = iHashCode8 + (str9 == null ? 0 : str9.hashCode());
        String str10 = this.f25637l;
        return 217 + iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String i() {
        return this.f25637l;
    }

    void j(String str) {
        this.f25629d = str;
    }

    void k(String str) {
        this.f25630e = str;
    }

    void l(String str) {
        this.f25631f = str;
    }

    void m(String str) {
        this.f25632g = str;
    }

    void n(String str) {
        this.f25633h = str;
    }

    void o(String str) {
        this.f25634i = str;
    }

    void p(String str) {
        this.f25636k = str;
    }

    void q(int i10) {
        this.f25627b = i10;
    }

    void r(String str) {
        this.f25637l = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f25626a;
        if (str != null) {
            sb2.append(str);
        }
        int i10 = this.f25627b;
        if (i10 > 0) {
            sb2.append(Integer.toString(i10));
        }
        String str2 = this.f25628c;
        if (str2 != null) {
            sb2.append(str2);
        }
        String str3 = this.f25629d;
        if (str3 != null) {
            sb2.append(str3);
        }
        String str4 = this.f25630e;
        if (str4 != null) {
            sb2.append(str4);
        }
        String str5 = this.f25631f;
        if (str5 != null) {
            sb2.append(str5);
        }
        String str6 = this.f25632g;
        if (str6 != null) {
            sb2.append(str6);
        }
        String str7 = this.f25633h;
        if (str7 != null) {
            sb2.append(str7);
        }
        String str8 = this.f25634i;
        if (str8 != null) {
            sb2.append(str8);
        }
        String str9 = this.f25635j;
        if (str9 != null) {
            sb2.append(str9);
        }
        String str10 = this.f25636k;
        if (str10 != null) {
            sb2.append(str10);
        }
        String str11 = this.f25637l;
        if (str11 != null) {
            sb2.append(str11);
        }
        return sb2.toString();
    }
}
